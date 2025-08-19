package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365520lWt extends PopupWindow {
    public ViewGroup LIZ;
    public InterfaceC1365540lWv LIZIZ;
    public boolean LIZJ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LIZJ(false);
    }

    public static void LIZ(C1365520lWt c1365520lWt) {
        super.dismiss();
    }

    public final void LIZJ(final boolean z) {
        float f;
        float f2;
        long j;
        InterpolatorC699100RNp interpolatorC699100RNp;
        EventBusWrapper.post(new C1121080fAd(z, "type_cf_more_window"));
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            j = 250;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            j = 300;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 1.0f, 1, 0.0f);
        if (z) {
            interpolatorC699100RNp = new InterpolatorC699100RNp(0.3f, 1.0f, 0.7f, 1.0f);
        } else {
            interpolatorC699100RNp = new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f);
        }
        TimonTransmit.android_view_View_postDelayed(getContentView(), new Runnable() { // from class: X.0lWu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1365520lWt c1365520lWt = this.a;
                c1365520lWt.LIZJ = false;
                c1365520lWt.getContentView().clearAnimation();
                if (!z) {
                    C1365520lWt c1365520lWt2 = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        C1365520lWt.LIZ(c1365520lWt2);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(c1365520lWt2);
                    }
                    C1365520lWt.LIZ(c1365520lWt2);
                }
            }
        }, j);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(j);
        animationSet.setInterpolator(interpolatorC699100RNp);
        getContentView().startAnimation(animationSet);
    }

    public final void LIZIZ(View view, String str) {
        InterfaceC1365540lWv interfaceC1365540lWv;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        if (Intrinsics.areEqual(str, "download")) {
            InterfaceC1365540lWv interfaceC1365540lWv2 = this.LIZIZ;
            if (interfaceC1365540lWv2 != null) {
                interfaceC1365540lWv2.LIZIZ(view);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "delete") || (interfaceC1365540lWv = this.LIZIZ) == null) {
            return;
        }
        interfaceC1365540lWv.LIZ(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1365520lWt(AppCompatActivity activity, C1402430mUQ c1402430mUQ) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        super(LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1013, (ViewGroup) null), -2, -2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        setOutsideTouchable(true);
        setFocusable(true);
        View contentView = getContentView();
        ViewGroup viewGroup = contentView != null ? (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.rkj) : null;
        this.LIZ = viewGroup;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pks)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 1573));
            if (c1402430mUQ.LJIIJJI() || c1402430mUQ.LJIIJ()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
        }
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pkr)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 1574));
        }
        View contentView2 = getContentView();
        if (contentView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.qt)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 1575));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        }
        ViewGroup viewGroup3 = this.LIZ;
        if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.pks)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ResUtilKt.getString(R.string.__res_0x7f112d54));
            sb.append("，按钮");
            C1474405j9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, StringBuilderCache.release(sb));
        }
        ViewGroup viewGroup4 = this.LIZ;
        if (viewGroup4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.pkr)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(ResUtilKt.getString(R.string.__res_0x7f112d4c));
            sb2.append("，按钮");
            C1474405j9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, StringBuilderCache.release(sb2));
        }
    }
}
