package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02KJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02KJ {
    public static final Map<Integer, C02KI> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, new C02KI() { // from class: X.02KR
        @Override // X.C02KI
        public final void LIZ(JSONObject jSONObject) {
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "task_id");
            long j = JSONObjectProtectorUtils.getLong(jSONObject, "time_stamp");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "task_data");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pull type: ");
            sb.append(string);
            StringBuilderCache.release(sb);
            ConfigSyncRequestManager.INSTANCE.enqueueRequest(i, string, j);
        }
    }), TuplesKt.to(2, new C02KI() { // from class: X.02KO
        @Override // X.C02KI
        public final void LIZ(JSONObject jSONObject) {
            JsonObject configs;
            try {
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "task_id");
                long j = JSONObjectProtectorUtils.getLong(jSONObject, "time_stamp");
                String data = JSONObjectProtectorUtils.getString(jSONObject, "task_data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cover type: ");
                sb.append(data);
                StringBuilderCache.release(sb);
                try {
                    JsonElement jsonElement = ConfigSyncRequestManager.INSTANCE.getJsonParser().parse(data);
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement, "ConfigSyncRequestManager.jsonParser.parse(data)");
                    configs = jsonElement.getAsJsonObject();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.abm.sy.CoverSyncHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                    System.out.print(e);
                    configs = new JsonObject();
                }
                for (InterfaceC612102Ke interfaceC612102Ke : ConfigSyncRequestManager.INSTANCE.getCoverTypeMessageReceivedCallbacks()) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    interfaceC612102Ke.LIZIZ(data);
                }
                ConfigSyncRequestManager configSyncRequestManager = ConfigSyncRequestManager.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(configs, "configs");
                configSyncRequestManager.saveCoverConfig(i, configs, j);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.abm.sy.CoverSyncHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }), TuplesKt.to(3, new C02KI() { // from class: X.02KP
        @Override // X.C02KI
        public final void LIZ(JSONObject jSONObject) {
            JsonObject configs;
            try {
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "task_id");
                long j = JSONObjectProtectorUtils.getLong(jSONObject, "time_stamp");
                String string = JSONObjectProtectorUtils.getString(jSONObject, "task_data");
                String callerName = JSONObjectProtectorUtils.getString(jSONObject, "caller_name");
                String paramsMd5 = JSONObjectProtectorUtils.getString(jSONObject, "params_md5");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dynamic cover type: ");
                sb.append(string);
                StringBuilderCache.release(sb);
                try {
                    JsonElement jsonElement = ConfigSyncRequestManager.INSTANCE.getJsonParser().parse(string);
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement, "ConfigSyncRequestManager.jsonParser.parse(data)");
                    configs = jsonElement.getAsJsonObject();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.abm.sy.DynamicCoverSyncHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                    System.out.print(e);
                    configs = new JsonObject();
                }
                String strValueOf = String.valueOf(i);
                Intrinsics.checkExpressionValueIsNotNull(configs, "configs");
                Intrinsics.checkExpressionValueIsNotNull(callerName, "callerName");
                Intrinsics.checkExpressionValueIsNotNull(paramsMd5, "paramsMd5");
                ConfigSyncRequestManager.INSTANCE.saveDynamicCoverConfig(new C02KW(strValueOf, configs, j, callerName, paramsMd5));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.abm.sy.DynamicCoverSyncHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }));
}
