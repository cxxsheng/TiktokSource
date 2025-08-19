package X;

import android.net.Uri;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.minigame.lynx.service.BulletContextService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1ByC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226371ByC {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public static C2226471ByM LIZ(String containerId) {
        BulletContextService bulletContextService;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(LIZ.get(containerId));
        if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
            return bulletContextService.getMiniGameBulletContext(containerId);
        }
        return null;
    }

    public static C2226381ByD LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaService companion = SchemaService.Companion.getInstance();
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
        ISchemaData schemaData = companion.generateSchemaData(null, uri);
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        C2226381ByD c2226381ByD = new C2226381ByD();
        String str = schemaData.getQueryItems().get("spiderman_append_params");
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("width", -1);
                if (iOptInt >= 0) {
                    c2226381ByD.LIZ = Integer.valueOf(iOptInt);
                }
                int iOptInt2 = jSONObject.optInt("height", -1);
                if (iOptInt2 >= 0) {
                    c2226381ByD.LIZIZ = Integer.valueOf(iOptInt2);
                }
                int iOptInt3 = jSONObject.optInt("left", -1);
                if (iOptInt3 >= 0) {
                    c2226381ByD.LIZJ = Integer.valueOf(iOptInt3);
                }
                int iOptInt4 = jSONObject.optInt("right", -1);
                if (iOptInt4 >= 0) {
                    c2226381ByD.LIZLLL = Integer.valueOf(iOptInt4);
                }
                int iOptInt5 = jSONObject.optInt("top", -1);
                if (iOptInt5 >= 0) {
                    c2226381ByD.LJ = Integer.valueOf(iOptInt5);
                }
                int iOptInt6 = jSONObject.optInt("bottom", -1);
                if (iOptInt6 >= 0) {
                    c2226381ByD.LJFF = Integer.valueOf(iOptInt6);
                }
                int iOptInt7 = jSONObject.optInt("show_on_success", -1);
                if (iOptInt7 >= 0) {
                    c2226381ByD.LJI = iOptInt7;
                }
                int iOptInt8 = jSONObject.optInt("width_percent", -1);
                if (iOptInt8 >= 0 && iOptInt8 < 101) {
                    c2226381ByD.LJII = Integer.valueOf(iOptInt8);
                }
                int iOptInt9 = jSONObject.optInt("height_percent", -1);
                if (iOptInt9 >= 0 && iOptInt9 < 101) {
                    c2226381ByD.LJIIIIZZ = Integer.valueOf(iOptInt9);
                }
                int iOptInt10 = jSONObject.optInt("left_percent", -1);
                if (iOptInt10 >= 0 && iOptInt10 < 101) {
                    c2226381ByD.LJIIIZ = Integer.valueOf(iOptInt10);
                }
                int iOptInt11 = jSONObject.optInt("right_percent", -1);
                if (iOptInt11 >= 0 && iOptInt11 < 101) {
                    c2226381ByD.LJIIJ = Integer.valueOf(iOptInt11);
                }
                int iOptInt12 = jSONObject.optInt("top_percent", -1);
                if (iOptInt12 >= 0 && iOptInt12 < 101) {
                    c2226381ByD.LJIIJJI = Integer.valueOf(iOptInt12);
                }
                int iOptInt13 = jSONObject.optInt("bottom_percent", -1);
                if (iOptInt13 >= 0 && iOptInt13 < 101) {
                    c2226381ByD.LJIIL = Integer.valueOf(iOptInt13);
                    return c2226381ByD;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.mi.ly.mo.bul27", "pa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return c2226381ByD;
    }

    public static void LIZJ(String str, String str2, String from, int i) {
        BulletContextService bulletContextService;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            from = "";
        }
        Intrinsics.checkNotNullParameter(from, "from");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
            bulletContextService.publishContainersInfo(str2, false, from);
        }
    }
}
