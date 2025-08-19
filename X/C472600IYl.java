package X;

import X.C472600IYl;
import X.C482270Iow;
import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S2300100_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472600IYl {
    public static Boolean LIZ;

    public static boolean LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        if (SettingsDAO.getInt(context, 1, Settings.BDP_INTERACT_CONFIG, Settings.BdpInteractConfig.ENABLE_EVENT_OPTIMIZE) == 1) {
            z = true;
        }
        LIZ = Boolean.valueOf(z);
        return z;
    }

    public static JSONObject LJII(Map map) {
        JSONObject jSONObject;
        String str;
        int i;
        JSONObject jSONObject2 = new JSONObject();
        if (map.containsKey("key_ext_config_json")) {
            try {
                jSONObject2.put("interact_scene", "LIVE_ROOM");
                String str2 = (String) map.get("key_ext_config_json");
                if (str2 != null) {
                    jSONObject = new JSONObject(str2);
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    int iOptInt = jSONObject.optInt("live_start_mode");
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            if (iOptInt != 3) {
                                str = "unknown";
                            } else {
                                str = "audience_launch";
                            }
                        } else {
                            str = "audience_auto";
                        }
                    } else {
                        str = "anchor_launch";
                    }
                    jSONObject2.put("live_room_start_mode", str);
                    if (jSONObject.optBoolean("anchor")) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject2.put("is_anchor", i);
                    return jSONObject2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.ev.int68", "par14preexj", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("InteractCoreEvent", "KEY_LIVE_ROOM_START_MODE toInt error:", th);
            }
        }
        return jSONObject2;
    }

    public static JSONObject LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        String str;
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("interact_scene", "INDEPENDENT_LAUNCH");
            return jSONObject2;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("interact_scene", "LIVE_ROOM");
        if (jSONObject.has("anchor")) {
            jSONObject3.put("is_anchor", jSONObject.optBoolean("anchor") ? 1 : 0);
        }
        if (jSONObject.has("live_start_mode")) {
            int iOptInt = jSONObject.optInt("live_start_mode");
            if (iOptInt != 1) {
                if (iOptInt != 2) {
                    if (iOptInt != 3) {
                        str = "unknown";
                    } else {
                        str = "audience_launch";
                    }
                } else {
                    str = "audience_auto";
                }
            } else {
                str = "anchor_launch";
            }
            jSONObject3.put("live_room_start_mode", str);
        }
        return jSONObject3;
    }

    public static void LIZLLL(SchemaInfo schemaInfo, Map map) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            BdpLogger.e("InteractCoreEvent", "interact event context is null");
        } else if (!LJFF(hostApplication)) {
            BdpLogger.e("InteractCoreEvent", "interact event switch is closed");
        } else {
            BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS285S0300000_11((BdpAppContext) null, (BdpAppContext) schemaInfo, (SchemaInfo) map, (Map<String, String>) 1));
        }
    }

    public static void LJ(final JSONObject jSONObject, final BdpAppContext appContext, final SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_schema_assess", appContext, schemaInfo, null, C482270Iow.LIZ);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0Itt
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                String schema;
                SchemaChecker schemaChecker = SchemaChecker.INSTANCE;
                kv("launch_from_check", schemaChecker.checkLaunchFrom(schemaInfo).getValue());
                kv("ttid_check", schemaChecker.checkTTid(schemaInfo).getValue());
                kv("scene_check", schemaChecker.checkScene(schemaInfo).getValue());
                SchemaInfo schemaInfo2 = schemaInfo;
                if (schemaInfo2 == null || (schema = schemaInfo2.toSchema()) == null) {
                    schema = "";
                }
                kv("schema_string", schema);
                addKVJsonObject(((OriginHelper) appContext.getService(OriginHelper.class)).getOriginJson());
                addKVJsonObject(C472600IYl.LJIIIIZZ(jSONObject));
            }
        });
        builder.flush();
    }

    public static void LIZIZ(BdpAppContext appContext, SchemaInfo schemaInfo, final boolean z, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_open", appContext, schemaInfo, null, C482270Iow.LIZ);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IYm
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                String str;
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                kv("is_cold_start", str);
                addKVJsonObject(C472600IYl.LJIIIIZZ(jSONObject));
            }
        });
        builder.flush();
    }

    public static void LJI(BdpAppContext appContext, final String str, final long j, final String str2) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_cpjs_load_result", appContext, null, null, C482270Iow.LIZ);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IYn
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("duration", Long.valueOf(j));
                kv("result_type", str);
                kv("error_msg", str2);
            }
        });
        builder.flush();
    }

    public static void LIZJ(SchemaInfo schemaInfo, String resultType, String errMsg, long j, Map map) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            BdpLogger.e("InteractCoreEvent", "interact event context is null");
        } else if (!LJFF(hostApplication)) {
            BdpLogger.e("InteractCoreEvent", "interact event switch is closed");
        } else {
            BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS0S2300100_11((BdpAppContext) null, (BdpAppContext) schemaInfo, (SchemaInfo) resultType, errMsg, (String) j, (long) map, (Map<String, String>) 0));
        }
    }

    public static void LIZ(final BdpAppContext appContext, final String resultType, final boolean z, final String errMsg, final long j, final JSONObject jSONObject) {
        final boolean z2 = false;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        BdpPool.execute(BdpTask.TaskType.CPU, new Function0<Unit>() { // from class: com.bytedance.bdp.app.interactgame.event.InteractLaunchCoreEvent$eventLoadResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_load_result", appContext, null, null, C482270Iow.LIZ);
                try {
                    builder.kv("launch_type", appContext.getAppInfo().getLaunchType());
                    builder.kv("result_type", resultType);
                    builder.kv("ever_stopped", Boolean.valueOf(z));
                    builder.kv("activity_recreate", Boolean.valueOf(z2));
                    builder.kv("error_msg", errMsg);
                    builder.kv("open_duration", Long.valueOf(j));
                    builder.addKVJsonObject(C472600IYl.LJIIIIZZ(jSONObject));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.ev.InteractLaunchCoreEvent$eventLoadResult$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("InteractCoreEvent", "buildMpLoadResult params error", th);
                    builder.kv("result_type", resultType);
                    builder.kv("ever_stopped", Boolean.valueOf(z));
                    builder = builder;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ResultParamsError ");
                    sb.append(th.getMessage());
                    sb.append(" | ");
                    sb.append(errMsg);
                    builder.kv("error_msg", StringBuilderCache.release(sb));
                    builder.kv("open_duration", Long.valueOf(j));
                    BdpExceptionMonitor.reportCustomException(null, "buildMpLoadResultParamsError", th, null, null, null);
                }
                builder.flush();
                return Unit.INSTANCE;
            }
        });
    }
}
