package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS152S0100000_14;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.ug.IECUGHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.api.ITabKitEventListener;
import com.bytedance.android.marketing.sdk.api.ECMarketingSDK;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.shopping.store.tabkit.events.TabKitEventCenter;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.android.shopping.store.tabkit.view.MixTabLayout;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0NeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC603120NeN extends AbstractC603220NeX {
    public static WeakReference<Function2<String, WindowManager, Unit>> j;
    public static WeakReference<Function1<String, Unit>> k;
    public final IECUGHostService h;

    @Override // X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/brandmall/HybridTabKitFragment";
    }

    @Override // X.AbstractC603220NeX, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HybridTabKitFragment";
    }

    public abstract Observable<C603490Ney> vV();

    public AbstractC603120NeN() {
        IECUGHostService eCUGHostService;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null) {
            eCUGHostService = iECHostService.getECUGHostService();
        } else {
            eCUGHostService = null;
        }
        this.h = eCUGHostService;
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public final void onDestroy() {
        TabKitRouterParams tabKitRouterParamsHl1;
        String lifecycleListenerId;
        ITabKitEventListener iTabKitEventListenerLIZ;
        Function1<String, Unit> function1;
        String string;
        super.onDestroy();
        WeakReference<Function1<String, Unit>> weakReference = k;
        if (weakReference != null && (function1 = weakReference.get()) != null) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("fraction_listener_id")) == null) {
                string = "topTabMall";
            }
            function1.invoke(string);
        }
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null && (tabKitRouterParamsHl1 = c603250Nea.hl1()) != null && (lifecycleListenerId = tabKitRouterParamsHl1.getLifecycleListenerId()) != null && (iTabKitEventListenerLIZ = TabKitEventCenter.LIZ(lifecycleListenerId)) != null) {
            iTabKitEventListenerLIZ.onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C603290Nee c603290Nee;
        super.onDestroyView();
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null && (c603290Nee = c603250Nea.D) != null) {
            MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(MonitorScenes.EC_TABKIT_FPS_MONITOR, c603290Nee.LIZ.hl1().getBizTag(), null);
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.stopFluencyMonitor(monitorSceneWrapper);
            commerceMonitorManager.stopFpsMonitor(monitorSceneWrapper);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        TabKitRouterParams tabKitRouterParamsHl1;
        String deeplinkBackScene;
        ViewGroup viewGroup;
        super.onPause();
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null && (tabKitRouterParamsHl1 = c603250Nea.hl1()) != null && (deeplinkBackScene = tabKitRouterParamsHl1.getDeeplinkBackScene()) != null) {
            View view = getView();
            if (view != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g___res_0x7f0a3323);
            } else {
                viewGroup = null;
            }
            IECUGHostService iECUGHostService = this.h;
            if (iECUGHostService != null) {
                iECUGHostService.removeDeeplinkBackView(viewGroup, getActivity(), deeplinkBackScene);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        TabKitRouterParams tabKitRouterParamsHl1;
        String deeplinkBackScene;
        ViewGroup viewGroup;
        super.onResume();
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null && (tabKitRouterParamsHl1 = c603250Nea.hl1()) != null && (deeplinkBackScene = tabKitRouterParamsHl1.getDeeplinkBackScene()) != null) {
            View view = getView();
            if (view != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g___res_0x7f0a3323);
            } else {
                viewGroup = null;
            }
            IECUGHostService iECUGHostService = this.h;
            if (iECUGHostService != null) {
                iECUGHostService.addDeeplinkBackView(viewGroup, getActivity(), deeplinkBackScene);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV() {
        /*
            r4 = this;
            X.0Nea r0 = r4.c
            r3 = 0
            if (r0 == 0) goto L7
            com.bytedance.android.shopping.store.tabkit.brandmall.TabkitPrefetchJobKey r3 = r0.F
        L7:
            com.bytedance.android.ec.store.prefetch.PrefetchScene r2 = com.bytedance.android.ec.store.prefetch.PrefetchScene.TABKIT
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r3 == 0) goto L4b
            java.util.concurrent.ConcurrentHashMap<com.bytedance.android.ec.store.prefetch.PrefetchScene, java.util.concurrent.ConcurrentHashMap<com.bytedance.android.ec.store.prefetch.PrefetchJobKey<?>, X.0sUR<?>>> r1 = X.C603140NeP.LIZ
            java.lang.Object r0 = r1.get(r2)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            if (r0 != 0) goto L22
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.put(r2, r0)
        L22:
            java.lang.Object r1 = r0.remove(r3)
            boolean r0 = r1 instanceof X.AbstractC1633080sUR
            if (r0 == 0) goto L4b
            io.reactivex.Observable r1 = (io.reactivex.Observable) r1
            if (r1 == 0) goto L4b
        L2e:
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            if (r1 == 0) goto L4a
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            if (r1 == 0) goto L4a
            X.0NeO r0 = new X.0NeO
            r0.<init>()
            r1.subscribe(r0)
        L4a:
            return
        L4b:
            io.reactivex.Observable r1 = r4.vV()
            if (r1 == 0) goto L4a
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC603120NeN.wV():void");
    }

    public final void xV() {
        float fFloatValue;
        MutableLiveData<Boolean> mutableLiveData;
        Integer value;
        Integer splitIndicatorHidden;
        MutableLiveData<Float> mutableLiveData2;
        Float value2;
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null && (mutableLiveData2 = c603250Nea.f) != null && (value2 = mutableLiveData2.getValue()) != null) {
            fFloatValue = value2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        C603250Nea c603250Nea2 = this.c;
        int iLIZIZ = 0;
        if (c603250Nea2 != null && (mutableLiveData = c603250Nea2.y) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            float statusBarHeight = UIUtils.getStatusBarHeight(getContext()) * fFloatValue;
            C603250Nea c603250Nea3 = this.c;
            if (c603250Nea3 != null && (value = c603250Nea3.a.getValue()) != null && value.intValue() == 1 && ((splitIndicatorHidden = c603250Nea3.hl1().getSplitIndicatorHidden()) == null || splitIndicatorHidden.intValue() != 1)) {
                iLIZIZ = C357840Dtj.LIZIZ(13);
            }
            iLIZIZ = (int) (statusBarHeight + (iLIZIZ * (1 - fFloatValue)));
        }
        View view = this.e.j;
        if (view != null) {
            view.setPadding(view.getPaddingLeft(), iLIZIZ, view.getPaddingRight(), view.getPaddingBottom());
        }
        MixTabLayout mixTabLayout = this.e.e;
        if (mixTabLayout != null) {
            mixTabLayout.setPadding(mixTabLayout.getPaddingLeft(), iLIZIZ, mixTabLayout.getPaddingRight(), mixTabLayout.getPaddingBottom());
        }
        View view2 = getView();
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    @Override // X.AbstractC603220NeX, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C603290Nee c603290Nee;
        ECTabLayout nativeTabLayout;
        ECTabLayout nativeTabLayout2;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Float> mutableLiveData3;
        String passThroughMarketingInfo;
        TabKitRouterParams tabKitRouterParamsHl1;
        String lifecycleListenerId;
        ITabKitEventListener iTabKitEventListenerLIZ;
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C603250Nea c603250Nea = this.c;
        String strLJ = null;
        if (c603250Nea != null && (tabKitRouterParamsHl1 = c603250Nea.hl1()) != null && (lifecycleListenerId = tabKitRouterParamsHl1.getLifecycleListenerId()) != null && (iTabKitEventListenerLIZ = TabKitEventCenter.LIZ(lifecycleListenerId)) != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                windowManager = activity.getWindowManager();
            } else {
                windowManager = null;
            }
            iTabKitEventListenerLIZ.onShow(windowManager);
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0NYl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function2<String, WindowManager, Unit> function2;
                String string;
                WindowManager windowManager2;
                WeakReference<Function2<String, WindowManager, Unit>> weakReference = AbstractC603120NeN.j;
                if (weakReference != null && (function2 = weakReference.get()) != null) {
                    Bundle arguments = this.a.getArguments();
                    if (arguments == null || (string = arguments.getString("fraction_listener_id")) == null) {
                        string = "topTabMall";
                    }
                    FragmentActivity activity2 = this.a.getActivity();
                    if (activity2 != null) {
                        windowManager2 = activity2.getWindowManager();
                    } else {
                        windowManager2 = null;
                    }
                    function2.invoke(string, windowManager2);
                }
            }
        });
        C603250Nea c603250Nea2 = this.c;
        if (c603250Nea2 != null) {
            TabKitRouterParams tabKitRouterParamsHl12 = c603250Nea2.hl1();
            if (tabKitRouterParamsHl12 != null && (passThroughMarketingInfo = tabKitRouterParamsHl12.getPassThroughMarketingInfo()) != null) {
                try {
                    Map<String, Object> mapLJFF = StringExtensionsKt.LJFF(new JSONObject(passThroughMarketingInfo));
                    FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g___res_0x7f0a3323);
                    IMarketingServiceV2 iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ();
                    if (iMarketingServiceV2LIZIZ != null) {
                        ServiceBuilder serviceBuilder = new ServiceBuilder(null, this, 1);
                        Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(mapLJFF);
                        Intrinsics.checkNotNullParameter(mutableMap, "<set-?>");
                        serviceBuilder.LJIIL = mutableMap;
                        if (frameLayout != null) {
                            serviceBuilder.setPageContainer(frameLayout);
                        }
                        strLJ = iMarketingServiceV2LIZIZ.LJ(serviceBuilder, null);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.bra.hyb34", "regmar1as", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Result.m1865boximpl(objCreateFailure);
                }
            }
            c603250Nea2.L = strLJ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y8u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 929));
        }
        wV();
        C603250Nea c603250Nea3 = this.c;
        if (c603250Nea3 != null && (mutableLiveData3 = c603250Nea3.f) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 269));
        }
        C603250Nea c603250Nea4 = this.c;
        if (c603250Nea4 != null && (mutableLiveData2 = c603250Nea4.y) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 270));
        }
        C603250Nea c603250Nea5 = this.c;
        if (c603250Nea5 != null && (mutableLiveData = c603250Nea5.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 271));
        }
        MixTabLayout mixTabLayout = this.e.e;
        if (mixTabLayout != null && (nativeTabLayout2 = mixTabLayout.getNativeTabLayout()) != null) {
            nativeTabLayout2.setIndicatorBottomMargin(C357840Dtj.LIZIZ(3));
        }
        MixTabLayout mixTabLayout2 = this.e.e;
        if (mixTabLayout2 != null && (nativeTabLayout = mixTabLayout2.getNativeTabLayout()) != null) {
            nativeTabLayout.setIndicatorBottomMargin(C357840Dtj.LIZIZ(3));
        }
        C603250Nea c603250Nea6 = this.c;
        if (c603250Nea6 != null && (c603290Nee = c603250Nea6.D) != null) {
            MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(MonitorScenes.EC_TABKIT_FPS_MONITOR, c603290Nee.LIZ.hl1().getBizTag(), null);
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.startFluencyMonitor(monitorSceneWrapper);
            commerceMonitorManager.startFpsMonitor(monitorSceneWrapper);
        }
    }
}
