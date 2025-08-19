package X;

import Y.ADListenerS441S0200000_48;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.mix.util.AgreePrivacyLaunchUtils;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1Cxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251571Cxk extends AbstractC1022380cbR implements InterfaceC21617519cA {
    public static boolean k;
    public final WeakReference<Activity> a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile boolean d;
    public final C2251591Cxm e;
    public PrivacyPolicyDialog f;
    public final CountDownLatch g;
    public boolean h;
    public final MainTabPreferences i;
    public C856600XcF j;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC1022380cbR, X.InterfaceC549150LYw
    public final long getTimeout() {
        return 150000L;
    }

    @Override // X.InterfaceC21617519cA
    public final void LJ() {
        C856600XcF c856600XcF = this.j;
        if (c856600XcF != null) {
            c856600XcF.LIZIZ();
        }
        this.j = null;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EventBusWrapper.register(this);
        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(context.LIZ, MainTabPreferences.class);
        Context context2 = context.LIZ;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        return C2251611Cxo.LIZ(context2, mainTabPreferences);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onSettingSyncDone(C1294810jgq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
        if (!AppContextManager.INSTANCE.isPreinstall() && PrivacyPolicyDialog.shouldShow(event.LIZ, this.a.get()) && !k && !this.b) {
            this.b = true;
            this.g.countDown();
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.1Cxm, java.lang.Object] */
    public C2251571Cxk(WeakReference<Activity> activityReference) {
        Intrinsics.checkNotNullParameter(activityReference, "activityReference");
        this.a = activityReference;
        ?? r6 = new Object() { // from class: X.1Cxm
            @Subscribe
            public final void onVideoPageChangeEvent(C1232430i4E event) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(event, "event");
                Activity activity = this.LIZ.a.get();
                if (activity != null && (aweme = event.LIZ) != null && aweme.getAuthor() != null && !CommonAdDataBaseUtils.LJJJ(event.LIZ)) {
                    C2251571Cxk c2251571Cxk = this.LIZ;
                    c2251571Cxk.getClass();
                    if (C2251611Cxo.LIZ(activity, c2251571Cxk.i)) {
                        this.LIZ.c = true;
                        this.LIZ.g.countDown();
                        EventBusWrapper.unregister(this);
                    }
                }
            }
        };
        this.e = r6;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.g = countDownLatch;
        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(activityReference.get(), MainTabPreferences.class);
        this.i = mainTabPreferences;
        final Activity activity = activityReference.get();
        EventBusWrapper.register(r6);
        if (activity != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PrivacyDialogTask_<init>");
            transmitHandler.post(new Runnable() { // from class: X.1Cxn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity2 = activity;
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    Lifecycle lifecycle = ((ComponentActivity) activity2).getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    final C2251571Cxk c2251571Cxk = this;
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1Cxp
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            EventBusWrapper.unregister(this);
                            EventBusWrapper.unregister(c2251571Cxk.e);
                        }
                    });
                }
            });
        }
        Activity activity2 = activityReference.get();
        if (activity2 != null && C2251611Cxo.LIZ(activity2, mainTabPreferences)) {
            this.d = true;
            countDownLatch.countDown();
        }
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) throws InterruptedException {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Activity activity = this.a.get();
            if (activity != null && C2251611Cxo.LIZ(activity, this.i) && C965170b7A.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (!this.b && !this.c && !z) {
                this.g.await();
                C549160LYx.LIZ(this, true);
            } else {
                C549160LYx.LIZ(this, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.gui1.pri47", "ruasta", "java/lang/Exception", ProfileManager.VERSION);
            String log = e.toString();
            Intrinsics.checkNotNullParameter(log, "log");
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.j = wrapper;
        final FragmentActivity activity = C808500Vgr.LIZ(context);
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!AppContextManager.INSTANCE.isPreinstall() && this.i.getShouldShowPrivacyPolicyDialog(true)) {
            if (this.b || this.c || this.d || C965170b7A.LIZ()) {
                if (PrivacyDialogBusinessService.LIZJ().enable()) {
                    try {
                        k = true;
                        this.c = false;
                        if (!this.h) {
                            PrivacyDialogBusinessService.LIZJ().LIZ(activity, new InterfaceC833600WgF() { // from class: X.1Cxl
                                @Override // X.InterfaceC833600WgF
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LIZIZ(Activity activity2) {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LIZJ() {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LJ() {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LJFF(Activity activity2) {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LJI(Activity activity2) {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LJII() {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LJIIIZ(Activity activity2, int i) {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void onReject() {
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void LJIIIIZZ(String type) {
                                    Intrinsics.checkNotNullParameter(type, "type");
                                }

                                @Override // X.InterfaceC833600WgF
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    String str;
                                    String str2;
                                    if ((PermissionUtils.LIZIZ(activity) != 0 || !C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION")) && !this.i.hasReadPhoneStateRequested()) {
                                        if (!this.i.getShouldShowPrivacyPolicyDialog(true)) {
                                            EventBusWrapper.post(new C1671190tTu(this));
                                        } else {
                                            C856600XcF c856600XcF = this.j;
                                            if (c856600XcF != null) {
                                                c856600XcF.LIZIZ();
                                            }
                                        }
                                    } else {
                                        C856600XcF c856600XcF2 = this.j;
                                        if (c856600XcF2 != null) {
                                            c856600XcF2.LIZIZ();
                                        }
                                    }
                                    EventBusWrapper.unregister(this.e);
                                    try {
                                        if (!this.i.getShouldShowPrivacyPolicyDialog(true)) {
                                            IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                                            C856600XcF c856600XcF3 = this.j;
                                            String str3 = "";
                                            if (c856600XcF3 == null || (str = c856600XcF3.LIZIZ) == null) {
                                                str = "";
                                            }
                                            C856600XcF c856600XcF4 = this.j;
                                            if (c856600XcF4 != null && (str2 = c856600XcF4.LIZJ) != null) {
                                                str3 = str2;
                                            }
                                            iPizzaPopViewExtendServiceLJI.LIZLLL(str, str3);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.gui1.PrivacyDialogTask$show$1$1", "odis", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
                                @Override // X.InterfaceC833600WgF
                                public final void LIZLLL(boolean z, Activity activity2) {
                                    CallScope callScope = new CallScope();
                                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                    if (!callScope.getHasMatched()) {
                                        callScope.getCallResult().value = Unit.INSTANCE;
                                    }
                                    callScope.getCallResult();
                                }
                            });
                            this.h = true;
                            AgreePrivacyLaunchUtils.LIZ();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.gui1.pri47", "s", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                this.f = new PrivacyPolicyDialog(activity, false);
                k = true;
                this.c = false;
                PrivacyPolicyDialog privacyPolicyDialog = this.f;
                Intrinsics.checkNotNull(privacyPolicyDialog);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(privacyPolicyDialog, new ADListenerS441S0200000_48(activity, this, 1));
                if (!this.h) {
                    PrivacyPolicyDialog privacyPolicyDialog2 = this.f;
                    Intrinsics.checkNotNull(privacyPolicyDialog2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(privacyPolicyDialog2);
                    C1105310elC.LIZ(0, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.guidemanager.PrivacyDialogTask$show$1$3
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 0;
                        }
                    }, "homepage_hot");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", (String) null);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("secret_notify_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.guidemanager.PrivacyDialogTask", "com.ss.android.ugc.aweme.main.guidemanager.PrivacyDialogTask", "show", "(Landroid/app/Activity;)Landroid/app/Dialog;", "0");
                    this.h = true;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    AgreePrivacyLaunchUtils.LIZ();
                }
            }
        }
    }
}
