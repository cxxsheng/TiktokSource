package Y;

import X.C0LMC;
import X.C1231970i3U;
import X.C1232430i4E;
import X.C13WV;
import X.C1681480tkV;
import X.C2002107m4;
import X.C21621719cq;
import X.C21629519e6;
import X.C2371831HmE;
import X.C927410a8G;
import X.C927620a8b;
import X.C928590aAA;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.button.ripple.SplashRippleButton;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ARunnableS343S0100000_4 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$3(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        ((BaseListFragmentPanel) aRunnableS343S0100000_4.l0).lambda$onFollowFail$23();
    }

    public static final void run$4(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        ((BaseListFragmentPanel) aRunnableS343S0100000_4.l0).lambda$new$0();
    }

    public static final void run$5(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        ((BaseListFragmentPanel) aRunnableS343S0100000_4.l0).lambda$checkPlayStatusAfter$26();
    }

    public static final void run$7(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        ((BaseListFragmentPanel) aRunnableS343S0100000_4.l0).adaptationViewPager();
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$10(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        ((IMEditLayout) aRunnableS343S0100000_4.l0).c = false;
    }

    public static final void run$12(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        Function0 tmp0 = (Function0) aRunnableS343S0100000_4.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void run$13(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        Function0 action = (Function0) aRunnableS343S0100000_4.l0;
        Intrinsics.checkNotNullParameter(action, "$action");
        action.invoke();
    }

    public static final void run$15(ARunnableS343S0100000_4 aRunnableS343S0100000_4) throws Throwable {
        Throwable throwable = (Throwable) aRunnableS343S0100000_4.l0;
        Intrinsics.checkNotNullParameter(throwable, "$throwable");
        throw throwable;
    }

    public static final void run$11(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        Context context = (Context) aRunnableS343S0100000_4.l0;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PushInitializer_lambda$doSetup$6");
        transmitHandler.post(new ARunnableS346S0100000_10(context, 11));
    }

    public static final void run$14(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        try {
            ((Runnable) aRunnableS343S0100000_4.l0).run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cre8.dom1.ut.RxUtil", "lambda$scheduleDirectSafe$2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$1(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        NetworkDancer networkDancer = (NetworkDancer) aRunnableS343S0100000_4.l0;
        if (!networkDancer.LIZIZ) {
            networkDancer.LIZ = false;
            networkDancer.LIZIZ = true;
            synchronized (NetworkDancer.LJIILIIL) {
                Iterator<C13WV> it = networkDancer.LJIIIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(false);
                }
            }
        }
    }

    public static final void run$2(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        SplashRippleButton this$0 = (SplashRippleButton) aRunnableS343S0100000_4.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this$0, iArr);
        this$0.d = iArr[0];
        this$0.e = iArr[1];
    }

    public static final void run$8(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        View view = (View) aRunnableS343S0100000_4.l0;
        view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L).withEndAction(new ARunnableS344S0100000_6(view, 18)).start();
    }

    public static final void run$9(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        View view = (View) aRunnableS343S0100000_4.l0;
        view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L).withEndAction(new ARunnableS344S0100000_6(view, 19)).start();
    }

    public static final void run$0(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        NetworkDancer networkDancer = (NetworkDancer) aRunnableS343S0100000_4.l0;
        networkDancer.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - networkDancer.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("block duration ");
        sb.append(jElapsedRealtime);
        sb.append(" block status ");
        sb.append(networkDancer.LJ.get());
        StringBuilderCache.release(sb);
        C2371831HmE.LIZJ("NetworkDancer");
        if (networkDancer.LJ.compareAndSet(true, false) && jElapsedRealtime >= 1990) {
            synchronized (NetworkDancer.LJIILIIL) {
                Iterator<C13WV> it = networkDancer.LJIIIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(true);
                }
            }
            networkDancer.LIZ = true;
            networkDancer.LIZIZ = false;
            C2371831HmE.LIZJ("NetworkDancer");
        }
        networkDancer.LJ.set(false);
        networkDancer.LJI = 0L;
    }

    public static final void run$16(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        C0LMC c0lmc = (C0LMC) aRunnableS343S0100000_4.l0;
        if (c0lmc.isViewValid()) {
            IFeedViewHolder curViewHolder = c0lmc.getCurViewHolder();
            if (curViewHolder != null) {
                curViewHolder.bind(curViewHolder.getAweme());
                C2002107m4.cl1((FragmentActivity) c0lmc.getActivity(), curViewHolder.getAweme());
                EventBusWrapper.post(new C1681480tkV(c0lmc.param.getPageType(), curViewHolder.getAweme(), c0lmc, c0lmc.param.getEventType()));
                if (curViewHolder.getAwemeType() == 2) {
                    return;
                }
            }
            c0lmc.hideIvPlay();
            c0lmc.tryPlay();
            if (!c0lmc.isUseSurfaceView() || curViewHolder == null) {
                return;
            }
            curViewHolder.onPageScrolled();
        }
    }

    public static final void run$17(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        C0LMC c0lmc = (C0LMC) aRunnableS343S0100000_4.l0;
        if (c0lmc.isViewValid()) {
            IFeedViewHolder curViewHolder = c0lmc.getCurViewHolder();
            if (curViewHolder != null) {
                C2002107m4.cl1((FragmentActivity) c0lmc.getActivity(), curViewHolder.getAweme());
            }
            if (C21621719cq.LJJIII(curViewHolder)) {
                if (!C21629519e6.LJIJI(curViewHolder.getAweme())) {
                    curViewHolder.bind(curViewHolder.getWrappedOriginalAweme());
                }
                if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn()) {
                    c0lmc.getFeedContext();
                    if (!c0lmc.feedPlayerContext().LJIJJLI(curViewHolder.getAweme())) {
                        c0lmc.tryPlay(curViewHolder.getAweme());
                    }
                } else {
                    c0lmc.tryPlay(curViewHolder.getAweme());
                }
                if (c0lmc.isUseSurfaceView()) {
                    curViewHolder.onPageScrolled();
                }
            }
        }
    }

    public static final void run$6(ARunnableS343S0100000_4 aRunnableS343S0100000_4) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS343S0100000_4.l0;
        if (c1231970i3U.isViewValid()) {
            IFeedViewHolder curFeedViewHolderExcludeLive = c1231970i3U.getCurFeedViewHolderExcludeLive();
            if (curFeedViewHolderExcludeLive != null) {
                curFeedViewHolderExcludeLive.bind(curFeedViewHolderExcludeLive.getAweme());
                if ((c1231970i3U.getActivity() instanceof FragmentActivity) && c1231970i3U.isInMainPage()) {
                    EventBusWrapper.post(new C1232430i4E(curFeedViewHolderExcludeLive.getAweme()));
                    C2002107m4.cl1((FragmentActivity) c1231970i3U.getActivity(), curFeedViewHolderExcludeLive.getAweme());
                }
                EventBusWrapper.post(new C1681480tkV(c1231970i3U.param.getPageType(), curFeedViewHolderExcludeLive.getAweme(), c1231970i3U, c1231970i3U.param.getEventType()));
            }
            IFeedViewHolder curViewHolder = c1231970i3U.getCurViewHolder();
            if ((C928590aAA.LIZ(c1231970i3U.param.getEventType()) || (c1231970i3U.isInDetailPage() && C927410a8G.LIZ(c1231970i3U.param.getEventType()))) && curViewHolder != null && curViewHolder.getAwemeType() == 101) {
                c1231970i3U.basePanelProxy.LJJIIJZLJL();
                if (c1231970i3U.getActivity() instanceof FragmentActivity) {
                    C2002107m4.cl1((FragmentActivity) c1231970i3U.getActivity(), curViewHolder.getAweme());
                }
                EventBusWrapper.post(new C1681480tkV(c1231970i3U.param.getPageType(), curViewHolder.getAweme(), c1231970i3U, c1231970i3U.param.getEventType()));
            }
            if (curFeedViewHolderExcludeLive != null && curFeedViewHolderExcludeLive.getAwemeType() == 2) {
                return;
            }
            c1231970i3U.hideIvPlay();
            C927620a8b.LIZ().LIZJ();
            c1231970i3U.tryPlay();
            if (!c1231970i3U.isUseSurfaceView() || curFeedViewHolderExcludeLive == null) {
                return;
            }
            curFeedViewHolderExcludeLive.onPageScrolled();
        }
    }

    public ARunnableS343S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
