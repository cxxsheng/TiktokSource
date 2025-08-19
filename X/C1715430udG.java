package X;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1715430udG {
    public final PopupWindow LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;

    public C1715430udG(PopupWindow popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.LIZ = popupWindow;
        this.LIZIZ = popupWindow.getContentView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popupWindow.getContentView(), R.id.mva);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.LIZ, v, 17, 0, 0);
        ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 0.0f, 1.0f).setDuration(300L).start();
    }

    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            if (context instanceof ActivityC1738430vEM) {
                ActivityC1738430vEM activityC1738430vEM = (ActivityC1738430vEM) context;
                if (activityC1738430vEM.isFinishing() || activityC1738430vEM.d) {
                    return;
                }
            }
            View view = this.LIZIZ;
            ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f).setDuration(300L).start();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LIZ);
        }
    }
}
