package X;

import android.app.Activity;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0M3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566400M3f {
    public static final /* synthetic */ int LJII = 0;
    public final Activity LIZ;
    public final View LIZIZ;
    public final VerticalViewPager LIZJ;
    public final InterfaceC545960LMp LIZLLL;
    public final View LJ;
    public final Set<View> LJFF;
    public final VideoViewLocation LJI;

    public final boolean LIZ() {
        Aweme currentAweme;
        VideoViewLocation videoViewLocation = this.LJI;
        if (videoViewLocation == null || (currentAweme = ((C545920LMl) this.LIZLLL).LIZ.getCurrentAweme()) == null) {
            return false;
        }
        return Intrinsics.areEqual(currentAweme.getAid(), videoViewLocation.aid);
    }

    public final void LIZIZ() {
        Activity activity = this.LIZ;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("DetailVideoEnterTransitionFragment");
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Subscribe
    public final void onPlayerControllerRenderFirstFrameEvent(C1681590tkg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
        TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.0M3g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
                Iterator<View> it = this.a.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().setAlpha(1.0f);
                }
                View view = this.a.LJ;
                if (view != null) {
                    view.setVisibility(0);
                    view.setAlpha(1.0f);
                }
                C707770Rim.LIZ(this.a.LIZ);
            }
        });
    }

    public C566400M3f(Activity activity, View view, VerticalViewPager viewPager, C545920LMl awemeProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(awemeProvider, "awemeProvider");
        this.LIZ = activity;
        this.LIZIZ = view;
        this.LIZJ = viewPager;
        this.LIZLLL = awemeProvider;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LJFF = linkedHashSet;
        VideoViewLocation videoViewLocationLIZ = C912980Zkz.LIZ(activity);
        if (videoViewLocationLIZ != null) {
            this.LJI = videoViewLocationLIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_layout).setBackground(null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
                linkedHashSet.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
                linkedHashSet.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fx__res_0x7f0a2a81);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1d
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.LIZIZ.getViewTreeObserver(), this);
                    if (!this.a.LIZ()) {
                        C707770Rim.LIZ(this.a.LIZ);
                    } else {
                        C566400M3f c566400M3f = this.a;
                        if (c566400M3f.LJI != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c566400M3f.LIZIZ, R.id.ji__res_0x7f0a4143);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                C566400M3f c566400M3f2 = this.a;
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(0.0f);
                                c566400M3f2.LJFF.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            }
                            C566400M3f c566400M3f3 = this.a;
                            c566400M3f3.getClass();
                            EventBusWrapper.register(c566400M3f3);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c566400M3f3.LIZJ, 0);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            if (viewGroup.getChildCount() == 1) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type android.view.ViewGroup");
                                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                            }
                            ViewGroup viewGroup2 = null;
                            viewGroup.setBackground(null);
                            int childCount = viewGroup.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getId() == R.id.pr2) {
                                    viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
                                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getAlpha() == 1.0f) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.setAlpha(0.0f);
                                    Set<View> set = c566400M3f3.LJFF;
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                                    set.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                                }
                            }
                            if (viewGroup2 != null) {
                                boolean z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0) instanceof KeepSurfaceTextureView;
                            }
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    }
                    String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077060e1d.class.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predraw false ");
                    sb.append(strCheckClassName);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    OnPreDrawLancet.cancelCount++;
                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predraw false ");
                    sb2.append(strCheckClassName);
                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                        OnPreDrawLancet.cancelCount = 0;
                        int i2 = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i2 + 1;
                        if (i2 % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return false;
                }
            });
        }
    }
}
