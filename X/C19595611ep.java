package X;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.BeforeInstallGuide;
import com.bytedance.android.gamecp.business.download.custommade.BeforeInstallGuideDesc;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.11ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19595611ep extends AbstractC19591711eC {

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f3980m;
    public RunnableC19724911zg n;
    public long o;
    public int p;
    public ProgressBar q;

    @Override // X.AbstractC19591711eC
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1426;
    }

    @Override // X.AbstractC19591711eC, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/gamecp/business/download/custommade/fragment/CustomInstallPrepareFragment";
    }

    @Override // X.AbstractC19591711eC, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CustomInstallPrepareFragment";
    }

    @Override // X.AbstractC19591711eC
    public final String zV() {
        return "install_before";
    }

    public final boolean handleBackPressed() {
        if (SystemClock.elapsedRealtime() - this.o > 2000) {
            this.o = SystemClock.elapsedRealtime();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            HostProxy.getHostService().getHostAppService().makeShowCustomToast(fragmentActivityRequireActivity, "正在安装，请稍后...", 1000);
            return true;
        }
        this.o = SystemClock.elapsedRealtime();
        return false;
    }

    @Override // X.AbstractC19591711eC, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.f3980m;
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
        if (getActivity() instanceof NewCustomInstallActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity");
            ((NewCustomInstallActivity) activity).o = null;
        }
    }

    public final void CV(int i) {
        if (CustomInstaller.LIZJ() && (getActivity() instanceof NewCustomInstallActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSessionInstallProgress progress: ");
            sb.append(i);
            sb.append(' ');
            GameCPLogger.LIZ("CustomInstallPrepareFragment", StringBuilderCache.release(sb));
            ProgressBar progressBar = null;
            if (24 <= Build.VERSION.SDK_INT) {
                ProgressBar progressBar2 = this.q;
                if (progressBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    progressBar = progressBar2;
                }
                progressBar.setProgress(i, false);
                return;
            }
            ProgressBar progressBar3 = this.q;
            if (progressBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                progressBar = progressBar3;
            }
            progressBar.setProgress(i);
        }
    }

    @Override // X.AbstractC19591711eC, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("gamecp_progress");
        } else {
            i = 0;
        }
        this.p = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initProgress: ");
        sb.append(this.p);
        GameCPLogger.LIZ("CustomInstallPrepareFragment", StringBuilderCache.release(sb));
        if (getActivity() instanceof NewCustomInstallActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity");
            ((NewCustomInstallActivity) activity).o = new ALambdaS923S0100000_39(this, 43);
        }
    }

    @Override // X.AbstractC19591711eC
    public final void initView(View contentView) {
        int iIntValue;
        BeforeInstallGuide beforeInstallGuide;
        Integer num;
        BeforeInstallGuide beforeInstallGuide2;
        List<BeforeInstallGuideDesc> list;
        BeforeInstallGuide beforeInstallGuide3;
        List<BeforeInstallGuideDesc> list2;
        BeforeInstallGuide beforeInstallGuide4;
        BeforeInstallGuide beforeInstallGuide5;
        List<BeforeInstallGuideDesc> list3;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2hl_res_0x7f0ab93a)).setText("安装准备...");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.u2a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.q = progressBar;
        String str = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        int iLJIIIIZZ = C826900WPd.LJIIIIZZ();
        int iLJII = C826900WPd.LJII();
        if (iLJIIIIZZ > iLJII) {
            iLJIIIIZZ = iLJII;
        }
        float f = iLJIIIIZZ;
        if (iLJII / f < 1.5555556f && f > UIUtils.dip2Px(getContext(), 375.0f)) {
            progressBar.getLayoutParams().width = (int) UIUtils.dip2Px(getContext(), 255.0f);
        }
        if (CustomInstaller.LIZJ() && (getActivity() instanceof NewCustomInstallActivity)) {
            CV(this.p);
        } else {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.p, 950);
            CustomInstallInfo customInstallInfo = this.c;
            if (customInstallInfo != null && (beforeInstallGuide = customInstallInfo.getBeforeInstallGuide()) != null && (num = beforeInstallGuide.stayDuration) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 20;
            }
            valueAnimatorOfInt.setDuration(iIntValue * 1000);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.11er
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Integer num2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    ProgressBar progressBar2 = null;
                    if ((animatedValue instanceof Integer) && (num2 = (Integer) animatedValue) != null) {
                        int iIntValue2 = num2.intValue();
                        if (24 <= Build.VERSION.SDK_INT) {
                            ProgressBar progressBar3 = this.a.q;
                            if (progressBar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                            } else {
                                progressBar2 = progressBar3;
                            }
                            progressBar2.setProgress(iIntValue2, false);
                            return;
                        }
                        ProgressBar progressBar4 = this.a.q;
                        if (progressBar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        } else {
                            progressBar2 = progressBar4;
                        }
                        progressBar2.setProgress(iIntValue2);
                    }
                }
            });
            valueAnimatorOfInt.setInterpolator(new TimeInterpolator() { // from class: X.11es
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f2) {
                    return ((float) Math.log10((100 * f2) + 1)) / 2;
                }
            });
            this.f3980m = valueAnimatorOfInt;
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            valueAnimatorOfInt.start();
        }
        CustomInstallInfo customInstallInfo2 = this.c;
        if (customInstallInfo2 == null || (beforeInstallGuide5 = customInstallInfo2.getBeforeInstallGuide()) == null || (list3 = beforeInstallGuide5.guideDesc) == null || list3.isEmpty() || C19591111e6.LIZLLL(getContext())) {
            ArrayList arrayList = new ArrayList();
            CustomInstallInfo customInstallInfo3 = this.c;
            if (customInstallInfo3 != null && (beforeInstallGuide4 = customInstallInfo3.getBeforeInstallGuide()) != null) {
                str = beforeInstallGuide4.packageGuideText;
            }
            if ((!TextUtils.isEmpty(str)) && str != null) {
                arrayList.add(str);
            }
            if (AhUtils.isUnknownSourceEnabled(GlobalInfo.getContext())) {
                CustomInstallInfo customInstallInfo4 = this.c;
                if (customInstallInfo4 != null && (beforeInstallGuide3 = customInstallInfo4.getBeforeInstallGuide()) != null && (list2 = beforeInstallGuide3.guideDesc) != null) {
                    int size = list2.size();
                    for (int i = 1; i < size; i++) {
                        String str2 = list2.get(i).title;
                        if ((!TextUtils.isEmpty(str2)) && str2 != null) {
                            arrayList.add(str2);
                        }
                    }
                }
            } else {
                CustomInstallInfo customInstallInfo5 = this.c;
                if (customInstallInfo5 != null && (beforeInstallGuide2 = customInstallInfo5.getBeforeInstallGuide()) != null && (list = beforeInstallGuide2.guideDesc) != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String str3 = ((BeforeInstallGuideDesc) it.next()).title;
                        if ((!TextUtils.isEmpty(str3)) && str3 != null) {
                            arrayList.add(str3);
                        }
                    }
                }
            }
            GameCPLogger.LIZ("CustomInstallPrepareFragment", "showTextGuideTips tips = " + arrayList);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2bt_res_0x7f0ab852);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2bu_res_0x7f0ab853);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2bv_res_0x7f0ab854);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            RunnableC19724911zg runnableC19724911zg = new RunnableC19724911zg((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, arrayList);
            this.n = runnableC19724911zg;
            Intrinsics.checkNotNull(runnableC19724911zg);
            runnableC19724911zg.LIZIZ();
        }
    }
}
