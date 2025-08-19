package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16aN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20842016aN {
    @JvmStatic
    public static final C20842116aO LIZ(String infoString) {
        Intrinsics.checkNotNullParameter(infoString, "infoString");
        try {
            JSONObject jSONObject = new JSONObject(infoString);
            String strOptString = jSONObject.optString("micro_app_id");
            if (strOptString == null || strOptString.length() == 0) {
                return null;
            }
            return new C20842116aO(strOptString, jSONObject.optString("article_start_page_url"), jSONObject.optString("enterFrom"), jSONObject.optString(Scene.SCENE_SERVICE), jSONObject.optString("article_web_url"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.art1.art2", "gepre4i", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final void LIZIZ(Context context, C20842116aO c20842116aO) {
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        if (service != null && c20842116aO != null) {
            String strBuildSchema = BdpApiUtils.buildSchema(c20842116aO.LIZIZ, c20842116aO.LIZ, false, c20842116aO.LJ);
            ExtraParams extraParams = new ExtraParams();
            extraParams.setEnterFrom(c20842116aO.LIZJ);
            extraParams.setScene(c20842116aO.LIZLLL);
            service.openMiniApp(context, strBuildSchema, extraParams);
        }
    }

    @JvmStatic
    public static final void LIZJ(Context context, String str) {
        if (str != null && context != null) {
            Intent intent = new Intent();
            intent.putExtra("hide_nav_bar", true);
            intent.putExtra("hide_status_bar", false);
            intent.putExtra("status_bar_color", "FFFFFF");
            intent.putExtra("status_font_dark", true);
            intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.ConstTextInverse));
            intent.putExtra("need_bottom_out", true);
            intent.setData(Uri.parse(str));
            AppBaseUtils.LIZJ(context, intent);
        }
    }
}
