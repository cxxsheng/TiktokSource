package X;

import android.net.Uri;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import java.net.URLEncoder;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1By9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226341By9 {
    public static final C2226341By9 LIZ = new C2226341By9();
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();

    public static C2226501ByP LIZJ(String containerId) {
        BulletContextService bulletContextService;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(LIZIZ.get(containerId));
        if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
            return bulletContextService.getBdpBulletContext(containerId);
        }
        return null;
    }

    public static void LJFF(BdpAppContext bdpAppContext) throws JSONException {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        MiniAppViewService.PageSizeInfo currentPageSizeInfo = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getCurrentPageSizeInfo();
        if (currentPageSizeInfo != null) {
            BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mpId", bdpAppContext.getAppInfo().getAppId()).put("timestamp", System.currentTimeMillis()).put("windowWidth", NativeDimenUtil.convertPxToRx(currentPageSizeInfo.getWidth())).put("windowHeight", NativeDimenUtil.convertPxToRx(currentPageSizeInfo.getHeight())).put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, PageUtil.getCleanPath(currentPageSizeInfo.getUrl())).put("interactive", currentPageSizeInfo.isInteractive()).put("screenRatio", Float.valueOf(currentPageSizeInfo.getScreenRatio()));
            bdpBulletService.publishBulletEvent(false, "ma_on_page_resize", jSONObject);
        }
    }

    public final void LJI(String containerId) {
        C2226501ByP c2226501ByPRemoveBdpBulletContext;
        String str;
        BulletContextService bulletContextService;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeBdpBulletContext containerId=");
        sb.append(containerId);
        sb.append(" from=");
        sb.append("onClose");
        BdpLogger.d("OneBullet_BulletHelper", StringBuilderCache.release(sb));
        String strRemove = LIZIZ.remove(containerId);
        if (strRemove == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeBdpBulletContext containerId=");
            sb2.append(containerId);
            sb2.append(" not exist");
            BdpLogger.e("OneBullet_BulletHelper", StringBuilderCache.release(sb2));
            return;
        }
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(strRemove);
        if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
            c2226501ByPRemoveBdpBulletContext = bulletContextService.removeBdpBulletContext(containerId, "onClose");
        } else {
            c2226501ByPRemoveBdpBulletContext = null;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("removeBdpBulletContext containerId=");
        sb3.append(containerId);
        sb3.append(' ');
        if (c2226501ByPRemoveBdpBulletContext != null) {
            str = "success";
        } else {
            str = "fail";
        }
        sb3.append(str);
        objArr[0] = StringBuilderCache.release(sb3);
        BdpLogger.i("OneBullet_BulletHelper", objArr);
        LJ(this, strRemove, containerId, "onClose", 4);
    }

    public static C2226351ByA LIZLLL(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaService companion = SchemaService.Companion.getInstance();
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
        ISchemaData schemaData = companion.generateSchemaData(null, uri);
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        C2226351ByA c2226351ByA = new C2226351ByA();
        String str = schemaData.getQueryItems().get("ironman_append_params");
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("width", -1);
                if (iOptInt >= 0) {
                    c2226351ByA.LIZ = Integer.valueOf(iOptInt);
                }
                int iOptInt2 = jSONObject.optInt("height", -1);
                if (iOptInt2 >= 0) {
                    c2226351ByA.LIZIZ = Integer.valueOf(iOptInt2);
                }
                int iOptInt3 = jSONObject.optInt("left", -1);
                if (iOptInt3 >= 0) {
                    c2226351ByA.LIZJ = Integer.valueOf(iOptInt3);
                }
                int iOptInt4 = jSONObject.optInt("right", -1);
                if (iOptInt4 >= 0) {
                    c2226351ByA.LIZLLL = Integer.valueOf(iOptInt4);
                }
                int iOptInt5 = jSONObject.optInt("top", -1);
                if (iOptInt5 >= 0) {
                    c2226351ByA.LJ = Integer.valueOf(iOptInt5);
                }
                int iOptInt6 = jSONObject.optInt("bottom", -1);
                if (iOptInt6 >= 0) {
                    c2226351ByA.LJFF = Integer.valueOf(iOptInt6);
                }
                int iOptInt7 = jSONObject.optInt("show_on_success", -1);
                if (iOptInt7 >= 0) {
                    c2226351ByA.LJI = iOptInt7;
                }
                int iOptInt8 = jSONObject.optInt("width_percent", -1);
                if (iOptInt8 >= 0 && iOptInt8 < 101) {
                    c2226351ByA.LJII = Integer.valueOf(iOptInt8);
                }
                int iOptInt9 = jSONObject.optInt("height_percent", -1);
                if (iOptInt9 >= 0 && iOptInt9 < 101) {
                    c2226351ByA.LJIIIIZZ = Integer.valueOf(iOptInt9);
                }
                int iOptInt10 = jSONObject.optInt("left_percent", -1);
                if (iOptInt10 >= 0 && iOptInt10 < 101) {
                    c2226351ByA.LJIIIZ = Integer.valueOf(iOptInt10);
                }
                int iOptInt11 = jSONObject.optInt("right_percent", -1);
                if (iOptInt11 >= 0 && iOptInt11 < 101) {
                    c2226351ByA.LJIIJ = Integer.valueOf(iOptInt11);
                }
                int iOptInt12 = jSONObject.optInt("top_percent", -1);
                if (iOptInt12 >= 0 && iOptInt12 < 101) {
                    c2226351ByA.LJIIJJI = Integer.valueOf(iOptInt12);
                }
                int iOptInt13 = jSONObject.optInt("bottom_percent", -1);
                if (iOptInt13 >= 0 && iOptInt13 < 101) {
                    c2226351ByA.LJIIL = Integer.valueOf(iOptInt13);
                    return c2226351ByA;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ly.mo.bul27", "pa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return c2226351ByA;
    }

    public static void LIZ(BdpAppContext bdpAppContext, String str) {
        if (str == null || LIZJ(str) == null) {
            Event.Builder builder = Event.builder("mp_dynamic_container_error", bdpAppContext, null, null);
            builder.kv("type", "native");
            builder.kv("method", "publish");
            builder.kv("msg", "invalid container_id");
            builder.flush();
        }
    }

    public static String LIZIZ(String schema, String key, String value) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String strEncode = URLEncoder.encode(key, "UTF-8");
        String strEncode2 = URLEncoder.encode(value, "UTF-8");
        if (StringsKt__StringsKt.indexOf$default((CharSequence) schema, '?', 0, false, 6, (Object) null) >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append('&');
            sb.append(strEncode);
            sb.append('=');
            sb.append(strEncode2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(schema);
        sb2.append('?');
        sb2.append(strEncode);
        sb2.append('=');
        sb2.append(strEncode2);
        return StringBuilderCache.release(sb2);
    }

    public static void LJ(C2226341By9 c2226341By9, String str, String str2, String from, int i) {
        BulletContextService bulletContextService;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            from = "";
        }
        c2226341By9.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
            bulletContextService.publishContainersInfo(str2, false, from);
        }
    }
}
