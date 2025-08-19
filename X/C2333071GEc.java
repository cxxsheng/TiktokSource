package X;

import android.content.Context;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.locallife.cube.api.CubeTimingVersion;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.CubeLynxError;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.cube.mob.PoiLynxKitMonitor;
import com.bytedance.locallife.cube.mob.PoiLynxKitReportInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333071GEc {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final CubeContext LIZ;
    public final CubeTimingVersion LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;

    public final JSONObject LIZ() throws JSONException {
        String name;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cube_key", this.LIZ.LJIILJJIL);
        jSONObject.put("is_preload", C1504030p8I.LIZLLL(Boolean.valueOf(this.LIZ.LJIIIIZZ)));
        jSONObject.put("is_precreate", C1504030p8I.LIZLLL(Boolean.valueOf(this.LIZ.LJII)));
        Context context = this.LIZ.LIZ.getContext();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = null;
        if (context != null) {
            name = context.getClass().getName();
        } else {
            name = null;
        }
        jSONObject.put("activity_class", name);
        jSONObject.put("current_thread", C1504030p8I.LIZ());
        jSONObject.put("session_id", this.LIZ.LJIILL);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        InterfaceC1916430zrS interfaceC1916430zrS = (InterfaceC1916430zrS) LifeServiceManager.LIZ(InterfaceC1916430zrS.class);
        WeakReference<IPoiLynxKitDelegate> weakReference = this.LIZ.LIZIZ;
        if (weakReference != null) {
            iPoiLynxKitDelegate = weakReference.get();
        }
        interfaceC1916430zrS.LIZ(iPoiLynxKitDelegate, linkedHashMap);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public C2333071GEc(CubeContext cubeContext) {
        CubeTimingVersion cubeTimingVersion = CubeTimingVersion.V1;
        Intrinsics.checkNotNullParameter(cubeContext, "cubeContext");
        Intrinsics.checkNotNullParameter(cubeTimingVersion, "cubeTimingVersion");
        this.LIZ = cubeContext;
        this.LIZIZ = cubeTimingVersion;
    }

    public final void LIZJ(boolean z, CubeLynxError cubeLynxError) {
        String schema;
        CubeContext cubeContext = this.LIZ;
        String str = cubeContext.LJIIJJI;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = cubeContext.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
        if (cubeLynxError != null) {
            jSONObjectLIZ.put("error_code", cubeLynxError.getErrorCode());
            jSONObjectLIZ.put("error_obj", cubeLynxError.getErrorObj());
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, cubeLynxError.getErrorMsg());
        }
        jSONObjectLIZ.put("res_memory", C1504030p8I.LIZLLL(Boolean.valueOf(this.LIZ.LIZ.getResourceContext().LIZLLL)));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", this.LJ - this.LIZJ);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject, jSONObjectLIZ, str);
        poiLynxKitReportInfo.setEventName("cube_instance_load_url");
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
    }

    public final void LIZLLL(Throwable th, boolean z) throws JSONException {
        String schema;
        String lowerCase;
        String str;
        String extension;
        String filePath;
        CubeContext cubeContext = this.LIZ;
        ResourceInfo resourceInfo = cubeContext.LJIILLIIL;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = cubeContext.LIZJ();
        File file = null;
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        if (resourceInfo != null && (filePath = resourceInfo.getFilePath()) != null && (!StringsKt__StringsKt.isBlank(filePath))) {
            file = new File(filePath);
        }
        String str2 = this.LIZ.LJIIJJI;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", this.LJFF);
        if (file != null) {
            LoaderUtil.INSTANCE.getClass();
            jSONObject.put("res_size", LoaderUtil.LIZJ(file));
        }
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
        if (resourceInfo != null) {
            jSONObjectLIZ.put("res_url", resourceInfo.getFilePath());
            jSONObjectLIZ.put("res_version", String.valueOf(resourceInfo.getVersion()));
            if (file != null && (extension = FilesKt__UtilsKt.getExtension(file)) != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = extension.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = "unknown";
            }
            jSONObjectLIZ.put("res_type", lowerCase);
            if (resourceInfo.isFromMemory()) {
                str = "memory";
            } else if (resourceInfo.isCache()) {
                str = "disk";
            } else {
                str = "remote";
            }
            jSONObjectLIZ.put("type", str);
            String statisticFrom = resourceInfo.getStatisticFrom();
            if (Intrinsics.areEqual(statisticFrom, "gecko") || Intrinsics.areEqual(statisticFrom, "geckoUpdate")) {
                jSONObjectLIZ.put("gecko_sdk_version", resourceInfo.getSdkVersion());
            }
        }
        if (th != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, th.getMessage());
        }
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject, jSONObjectLIZ, str2);
        poiLynxKitReportInfo.setEventName("cube_instance_resource_fetch");
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
    }

    public final void LIZIZ(boolean z, DelegateStatus currStatus, String str) {
        String schema;
        Intrinsics.checkNotNullParameter(currStatus, "currStatus");
        CubeContext cubeContext = this.LIZ;
        String str2 = cubeContext.LJIIJJI;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = cubeContext.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
        jSONObjectLIZ.put("pre_status", currStatus.name());
        jSONObjectLIZ.put("is_used", C1504030p8I.LIZLLL(Boolean.valueOf(this.LIZ.LJIIJ)));
        if (str != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stay_duration", System.currentTimeMillis() - this.LIZJ);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject, jSONObjectLIZ, str2);
        poiLynxKitReportInfo.setEventName("cube_instance_exit");
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
    }

    public final void LJ(long j, String str, Map map, boolean z) {
        String schema;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZ.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        String str2 = this.LIZ.LJIIJJI;
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
        if (str != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, str);
        }
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            jSONObject.put("data_size", map.size());
        }
        jSONObject.put("duration", j);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject, jSONObjectLIZ, str2);
        poiLynxKitReportInfo.setEventName("cube_instance_update_data");
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
    }

    public final void LJFF(long j, String str, Map map, boolean z) {
        String schema;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZ.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        String str2 = this.LIZ.LJIIJJI;
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
        if (str != null) {
            jSONObjectLIZ.put(PushMessageHelper.ERROR_MESSAGE, str);
        }
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            jSONObject.put("data_size", map.size());
        }
        jSONObject.put("duration", j);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject, jSONObjectLIZ, str2);
        poiLynxKitReportInfo.setEventName("cube_instance_update_global_props");
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
    }
}
