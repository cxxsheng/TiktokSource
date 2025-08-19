package X;

import Y.AObserverS258S0100000_28;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.plugin.xground.ground.XGroundServiceImpl;
import com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0khk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333810khk extends C818150VwQ implements InterfaceC1314000kBn, ByteXGenericLifecycleObserver {
    public static final Map<FragmentManager, Fragment> f = new LinkedHashMap();
    public final int a = R.id.iku;
    public final int b = R.id.elr;
    public Aweme c;
    public XGroundService d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        if (this.e) {
            W();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        XGroundService xGroundService;
        if (this.e && (xGroundService = this.d) != null) {
            xGroundService.onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        XGroundService xGroundService;
        if (this.e && (xGroundService = this.d) != null) {
            xGroundService.onStop();
        }
    }

    @Override // X.InterfaceC1314000kBn
    public final Activity getActivity() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            return interfaceC1659530tB6.getActivityP();
        }
        return null;
    }

    @Override // X.InterfaceC1314000kBn
    public final String getEnterFrom() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            return videoItemParams.getEventType();
        }
        return null;
    }

    @Override // X.InterfaceC1314000kBn
    public final void LJJJIL() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIJIL(this.videoItemParams.getAweme(), false);
        }
    }

    @Override // X.InterfaceC1314000kBn
    public final void LLZLL() {
        ViewGroup viewGroupU = U(this.a);
        if (viewGroupU != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupU);
        }
        ViewGroup viewGroupU2 = U(this.b);
        if (viewGroupU2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupU2);
        }
    }

    @Override // X.InterfaceC1314000kBn
    public final void S() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIL(this.videoItemParams.getAweme());
        }
    }

    public final void W() {
        if (this.c != null) {
            XGroundService xGroundService = this.d;
            if (xGroundService != null) {
                xGroundService.unbind();
            }
            this.d = null;
            this.c = null;
        }
    }

    @Override // X.InterfaceC1314000kBn
    public final View LLJLILLLLZIIL() throws Throwable {
        ViewGroup viewGroupU = U(this.b);
        if (viewGroupU != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupU);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroupU.getContext()), R.layout.__res_0x7f0d06d6, viewGroupU, false);
            viewGroupU.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }

    @Override // X.InterfaceC1314000kBn
    public final View LLZ() throws Throwable {
        ViewGroup viewGroupU = U(this.a);
        if (viewGroupU != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupU);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroupU.getContext()), R.layout.__res_0x7f0d06d5, viewGroupU, false);
            viewGroupU.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        Aweme aweme;
        Lifecycle lifecycle;
        super.unBindSafe();
        this.e = false;
        Fragment fragmentV = V(this.videoItemParams);
        if (fragmentV != null && (lifecycle = fragmentV.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        W();
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (T(aweme)) {
            EventBusWrapper.unregister(this);
        }
    }

    public static boolean T(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && StringUtilKt.isNotNullOrEmpty(awemeRawAdLIZIZ.getCloudGameId()) && awemeRawAdLIZIZ.canCloudGameEnterProfile()) {
            return true;
        }
        return false;
    }

    public final ViewGroup U(int i) {
        if (!hasBind()) {
            return null;
        }
        C1333820khl.LIZ(null, "XGround");
        return (ViewGroup) getQuery().find(i).view();
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.b.observe(fragment, new AObserverS258S0100000_28(this, 15));
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (!T(aweme)) {
            feedItemFragmentVM.P5.observe(fragment, new AObserverS258S0100000_28(this, 16));
        }
    }

    public static Fragment V(VideoItemParams videoItemParams) {
        Fragment fragment;
        final FragmentManager childFragmentManager;
        String canonicalName;
        Fragment fragmentFindFragmentByTag = null;
        if ((videoItemParams instanceof VideoItemParams) && videoItemParams != null && (fragment = videoItemParams.fragment) != null && fragment.isAdded() && (childFragmentManager = fragment.getChildFragmentManager()) != null && (fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag((canonicalName = C1333810khk.class.getCanonicalName()))) == null) {
            Map<FragmentManager, Fragment> map = f;
            fragmentFindFragmentByTag = (Fragment) ((LinkedHashMap) map).get(childFragmentManager);
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new Fragment();
                map.put(childFragmentManager, fragmentFindFragmentByTag);
                if (C02Q0.LIZ(childFragmentManager)) {
                    FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, canonicalName);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } else {
                    FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction2.add(fragmentFindFragmentByTag, canonicalName);
                    fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                }
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "XGroundPresenter_getSafeLifecycleFragment");
                transmitHandler.post(new Runnable() { // from class: X.0khn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1333810khk.f.remove(childFragmentManager);
                    }
                });
            }
        }
        return fragmentFindFragmentByTag;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void launchCloudGame(C1333830khm event) {
        Aweme aweme;
        boolean z;
        InterfaceC1333850kho interfaceC1333850kho;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        VideoItemParams videoItemParams = this.videoItemParams;
        FragmentActivity activity = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchCloudGame, ");
        sb.append(event);
        sb.append(", ");
        if (this.videoItemParams == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("XGroundPresenter", StringBuilderCache.release(sb));
        ALog.i("XGroundPresenter", String.valueOf(aweme));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xGroundService:");
        sb2.append(this.d);
        ALog.i("XGroundPresenter", StringBuilderCache.release(sb2));
        if (!T(aweme) && !event.LIZIZ) {
            ALog.i("XGroundPresenter", "not launch");
            return;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (fragment = videoItemParams2.fragment) != null) {
            activity = fragment.getActivity();
        }
        if (Intrinsics.areEqual(aweme, C2002107m4.al1(activity))) {
            XGroundService xGroundService = this.d;
            if ((xGroundService instanceof InterfaceC1333850kho) && (interfaceC1333850kho = (InterfaceC1333850kho) xGroundService) != null) {
                interfaceC1333850kho.LIZIZ(event.LIZ);
            }
            ALog.i("XGroundPresenter", "launch");
            return;
        }
        ALog.i("XGroundPresenter", "launch cur aweme is not select");
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Aweme aweme;
        XGroundService xGroundServiceImpl;
        Lifecycle lifecycle;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        Aweme aweme2 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (NunkiOptAB.LIZ()) {
            ALambdaS553S0200000_28 aLambdaS553S0200000_28 = new ALambdaS553S0200000_28(aweme, this, 47);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                C1277010jE8.LIZLLL(aLambdaS553S0200000_28, new ALambdaS209S1100000_33("enable_xground_degrade", aLambdaS553S0200000_28, 18));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS553S0200000_28.invoke();
            }
        } else if (aweme != null && aweme != this.c) {
            W();
            Set<String> set = XGroundServiceImpl.LIZIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(XGroundService.class, false);
            if (serviceFromMap != null) {
                xGroundServiceImpl = (XGroundService) serviceFromMap;
            } else {
                xGroundServiceImpl = new XGroundServiceImpl();
            }
            this.d = xGroundServiceImpl;
            xGroundServiceImpl.LIZLLL(aweme, this);
            this.c = aweme;
        }
        Fragment fragmentV = V(this.videoItemParams);
        if (fragmentV != null && (lifecycle = fragmentV.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        if (T(aweme2)) {
            EventBusWrapper.register(this);
        }
    }
}
