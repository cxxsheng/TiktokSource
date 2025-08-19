package X;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.business.download.custommade.bean.InInstallGuide;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.11eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19595711eq extends AbstractC19591711eC {

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f3981m;
    public RunnableC19724911zg n;

    @Override // X.AbstractC19591711eC
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1425;
    }

    @Override // X.AbstractC19591711eC, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/gamecp/business/download/custommade/fragment/CustomInstallingFragment";
    }

    @Override // X.AbstractC19591711eC, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CustomInstallingFragment";
    }

    @Override // X.AbstractC19591711eC
    public final String zV() {
        return "installing";
    }

    @Override // X.AbstractC19591711eC, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.f3981m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        RunnableC19724911zg runnableC19724911zg = this.n;
        if (runnableC19724911zg != null) {
            TimonTransmit.android_view_View_removeCallbacks(runnableC19724911zg.c, runnableC19724911zg);
            AnimatorSet animatorSet = runnableC19724911zg.i;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        }
    }

    @Override // X.AbstractC19591711eC, androidx.fragment.app.Fragment
    public final void onPause() {
        ValueAnimator valueAnimator;
        super.onPause();
        ValueAnimator valueAnimator2 = this.f3981m;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.f3981m) != null) {
            valueAnimator.pause();
        }
    }

    @Override // X.AbstractC19591711eC, androidx.fragment.app.Fragment
    public final void onResume() {
        ValueAnimator valueAnimator;
        super.onResume();
        RunnableC19724911zg runnableC19724911zg = this.n;
        if (runnableC19724911zg != null) {
            runnableC19724911zg.LIZIZ();
        }
        ValueAnimator valueAnimator2 = this.f3981m;
        if (valueAnimator2 != null && !valueAnimator2.isStarted()) {
            ValueAnimator valueAnimator3 = this.f3981m;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator4 = this.f3981m;
        if (valueAnimator4 != null && valueAnimator4.isPaused() && (valueAnimator = this.f3981m) != null) {
            valueAnimator.resume();
        }
    }

    @Override // X.AbstractC19591711eC
    public final void initView(View contentView) {
        int iIntValue;
        String str;
        InInstallGuide inInstallGuide;
        InInstallGuide inInstallGuide2;
        InInstallGuide inInstallGuide3;
        Integer num;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2hl_res_0x7f0ab93a)).setText("正在安装...");
        final ProgressBar progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.u2a);
        Intrinsics.checkNotNull(progressBar);
        int iLJIIIIZZ = C826900WPd.LJIIIIZZ();
        int iLJII = C826900WPd.LJII();
        if (iLJIIIIZZ > iLJII) {
            iLJIIIIZZ = iLJII;
        }
        float f = iLJIIIIZZ;
        if (iLJII / f < 1.5555556f && f > UIUtils.dip2Px(getContext(), 375.0f)) {
            progressBar.getLayoutParams().width = (int) UIUtils.dip2Px(getContext(), 255.0f);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 950);
        CustomInstallInfo customInstallInfo = this.c;
        if (customInstallInfo != null && (inInstallGuide3 = customInstallInfo.getInInstallGuide()) != null && (num = inInstallGuide3.stayDuration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 20;
        }
        valueAnimatorOfInt.setDuration(iIntValue * 1000);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.06jf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Integer num2;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Integer) && (num2 = (Integer) animatedValue) != null) {
                    int iIntValue2 = num2.intValue();
                    if (24 <= Build.VERSION.SDK_INT) {
                        progressBar.setProgress(iIntValue2, false);
                    } else {
                        progressBar.setProgress(iIntValue2);
                    }
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new TimeInterpolator() { // from class: X.11et
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f2) {
                return ((float) Math.log10((100 * f2) + 1)) / 2;
            }
        });
        this.f3981m = valueAnimatorOfInt;
        ArrayList arrayList = new ArrayList();
        CustomInstallInfo customInstallInfo2 = this.c;
        String str2 = null;
        if (customInstallInfo2 != null && (inInstallGuide2 = customInstallInfo2.getInInstallGuide()) != null) {
            str = inInstallGuide2.packageGuideText;
        } else {
            str = null;
        }
        if ((!TextUtils.isEmpty(str)) && str != null) {
            arrayList.add(str);
        }
        CustomInstallInfo customInstallInfo3 = this.c;
        if (customInstallInfo3 != null && (inInstallGuide = customInstallInfo3.getInInstallGuide()) != null) {
            str2 = inInstallGuide.attractUserInstallText;
        }
        if ((!TextUtils.isEmpty(str2)) && str2 != null) {
            arrayList.add(str2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2bt_res_0x7f0ab852);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2bu_res_0x7f0ab853);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2bv_res_0x7f0ab854);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = new RunnableC19724911zg((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, arrayList);
    }
}
