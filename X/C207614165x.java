package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiDetailViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.165x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207614165x {
    public static final C207614165x LIZ = new C207614165x();

    @JvmStatic
    public static final void LIZ(Context context, Bundle bundle, String str) {
        if (context != null) {
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview");
            smartRouteBuildRoute.withParam("url", str);
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
    }

    @JvmStatic
    public static final void LIZIZ(Context context, Integer num, String str, String str2, String str3) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (str != null && str.length() > 0 && 1 != 0) {
            if (iIntValue == 2) {
                if (context != null) {
                    C207614165x c207614165x = LIZ;
                    if ((context instanceof Activity) && c207614165x != null) {
                        C0XUD.LIZ(context, PoiDetailViewModel.class);
                    }
                    ExtraParams.Builder builder = new ExtraParams.Builder();
                    builder.enterFrom(str2);
                    builder.scene(MicroConstants.Scene.MY_MINIAPP);
                    C0YT7.LIZ(context, str, null, builder.build(), null);
                    return;
                }
                return;
            }
            C207613165w.LJFF(context, str, str2, str3);
        }
    }
}
