package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAP {
    public static final /* synthetic */ int LIZ = 0;

    public static PopupToast LIZ(Context context, CharSequence charSequence, DuxToast.onLoadingCancelListener onloadingcancellistener) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0bf6, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text)).setText(String.valueOf(charSequence));
        PopupToast popupToast = new PopupToast(context, viewInflate);
        popupToast.showToast();
        try {
            if (!popupToast.LJIIIZ && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fnp)) != null && doubleColorBallAnimationView.LIZJ()) {
                doubleColorBallAnimationView.setVisibility(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.ut.FormatToastUtils", "sdou1balloatoa", "java/lang/Exception", ProfileManager.VERSION);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        popupToast.allowClickable();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ViewExtensionsKt.LIZJ(DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(onloadingcancellistener, popupToast, 15));
        DuxToast.lastShownPopup = new WeakReference<>(popupToast);
        return popupToast;
    }
}
