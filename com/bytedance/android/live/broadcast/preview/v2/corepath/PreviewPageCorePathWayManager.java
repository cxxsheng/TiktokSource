package com.bytedance.android.live.broadcast.preview.v2.corepath;

import X.AbstractC1446550nda;
import X.AbstractC1446950neE;
import X.AbstractC783390UhS;
import X.C1444420na9;
import X.C1444860nar;
import X.C1444870nas;
import X.C1445620nc5;
import X.C1446660ndl;
import X.C1446700ndp;
import X.C1446720ndr;
import X.C1446740ndt;
import X.C1446750ndu;
import X.C1446770ndw;
import X.C1446790ndy;
import X.C1446810ne0;
import X.C1446820ne1;
import X.C1446840ne3;
import X.C1446870ne6;
import X.C1446880ne7;
import X.C1446910neA;
import X.C1446920neB;
import X.C1447020neL;
import X.InterfaceC1437980nPl;
import X.InterfaceC1446990neI;
import X.InterfaceC1447060neP;
import android.app.Application;
import android.content.res.Resources;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener;
import com.bytedance.android.live.broadcast.corepath.TaskLevel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.v2.corepath.abi.UserVerifyEventHandle;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.PreRoomCreateInfoRequestHandleTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.RoomCreateInfoRequestHandleTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.UserPermissionRequestHandleTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.InOrderOtherComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.InOrderP0ComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.QuickStartOtherComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.QuickStartP0ComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.StartCaptureAndRenderTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.other.PreviewAsrInitTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.other.PreviewChallengeTask;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetConfigLoaderNew;
import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import com.bytedance.android.live.broadcast.widget.livepreview.SinglePageShootModeWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewPageCorePathWayManager {
    public final StartLiveScene LIZ;
    public final C1447020neL LIZIZ;
    public final C1445620nc5 LIZJ;

    public final void LIZLLL() {
        ArrayList arrayList = new ArrayList();
        final ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 199);
        arrayList.add(new InterfaceC1447060neP(aLambdaS861S0100000_30) { // from class: X.0ndh
            public final Function0<Unit> LIZ;

            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new AbstractC1446650ndk() { // from class: X.0ne4
                    {
                        TaskLevel taskLevel = TaskLevel.System;
                    }
                };
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                ILinkVideoManager linkVideoManager;
                C042A.LIZ.clear();
                C042A.LIZIZ.clear();
                PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_PREVIEW_MEDEA_INTRODUCTION;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, "");
                C1440830nUM.LIZ = null;
                IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService != null && (linkVideoManager = iRoomModuleService.getLinkVideoManager()) != null) {
                    linkVideoManager.clearLinkedVideoId();
                }
                this.LIZ.invoke();
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS861S0100000_30, "function");
                this.LIZ = aLambdaS861S0100000_30;
            }
        });
        this.LIZIZ.LIZJ(arrayList, null);
    }

    public PreviewPageCorePathWayManager(StartLiveScene startLiveScene) {
        Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
        this.LIZ = startLiveScene;
        this.LIZIZ = new C1447020neL("PreviewStartLiveTaskExecutor");
        this.LIZJ = new C1445620nc5(startLiveScene);
        new HashMap();
    }

    public final void LIZJ(final Fragment sceneContext, final C1444860nar componentSystem) {
        Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
        Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
        this.LIZ.j.LIZ(InterfaceC1437980nPl.class, new UserVerifyEventHandle(new ALambdaS861S0100000_30(this, 198)));
        ArrayList arrayList = new ArrayList();
        HashMap<InterfaceC1447060neP, ArrayList<AbstractC783390UhS>> map = new HashMap<>();
        if (!StartPageAbConfig.LIZLLL()) {
            C1446700ndp.LIZ(new InterfaceC1447060neP(sceneContext) { // from class: X.0ndj
                public final WeakReference<Fragment> LIZ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446770ndw.LIZ;
                }

                @Override // X.InterfaceC1447060neP
                public final void run() {
                    ILinkVideoManager linkVideoManager;
                    C1440830nUM.LIZ = this.LIZ;
                    IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                    if (iRoomModuleService != null && (linkVideoManager = iRoomModuleService.getLinkVideoManager()) != null) {
                        linkVideoManager.clearLinkedVideoId();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
                    this.LIZ = new WeakReference<>(sceneContext);
                }
            }, arrayList, null);
            AbstractC1446950neE abstractC1446950neE = new AbstractC1446950neE() { // from class: X.0ndg
                @Override // X.AbstractC1446950neE, X.InterfaceC1447060neP
                public final void run() {
                }

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446750ndu.LIZ;
                }

                @Override // X.AbstractC1446950neE
                public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                    Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                    C301650BlI c301650BlI = C301650BlI.LIZ;
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.corepath.uti.pre69", "chserava", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("NewStartLiveFragmentTag", "checkServiceAvailable: false!! rua exception:" + e + ", this:" + c301650BlI.hashCode());
                    }
                    if (ServiceManager.getService(IUserService.class) != null && ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user() != null) {
                        ALogger.d("NewStartLiveFragmentTag", "checkServiceAvailable: true, this:" + c301650BlI.hashCode());
                        return C1446980neH.LIZ;
                    }
                    ALogger.e("NewStartLiveFragmentTag", "checkServiceAvailable: false!! rua ,this:" + c301650BlI.hashCode());
                    ALogger.e("NewStartLiveFragmentTag", "onCreate: checkServiceAvailable false, finish activity");
                    return new C1446940neD("Start Check Error.");
                }
            };
            final StartLiveScene startLiveScene = this.LIZ;
            abstractC1446950neE.LIZ = new InterfaceC1446990neI(startLiveScene) { // from class: X.0ndn
                public final StartLiveScene LIZ;

                @Override // X.InterfaceC1446990neI
                public final void onError() {
                    FragmentActivity activity = this.LIZ.c.getActivity();
                    if (activity == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, R.string.__res_0x7f119652, 0));
                    activity.finish();
                    this.LIZ.getClass();
                }

                {
                    Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
                    this.LIZ = startLiveScene;
                }
            };
            LIZIZ(abstractC1446950neE, map, C1446770ndw.LIZ);
            C1446700ndp.LIZ(abstractC1446950neE, arrayList, null);
            C1444870nas c1444870nasLJ = this.LIZ.LJ();
            C1445620nc5 c1445620nc5 = this.LIZJ;
            AbstractC1446550nda abstractC1446550ndaLIZJ = this.LIZ.e.LIZJ();
            if (abstractC1446550ndaLIZJ == null) {
                PreInitFragmentContext.r.getClass();
                abstractC1446550ndaLIZJ = PreInitFragmentContext.Companion.LIZ();
            }
            RoomCreateInfoRequestHandleTask roomCreateInfoRequestHandleTask = new RoomCreateInfoRequestHandleTask(c1444870nasLJ, c1445620nc5, abstractC1446550ndaLIZJ);
            C1446750ndu c1446750ndu = C1446750ndu.LIZ;
            LIZIZ(roomCreateInfoRequestHandleTask, map, c1446750ndu);
            C1446700ndp.LIZ(roomCreateInfoRequestHandleTask, arrayList, null);
            C1445620nc5 c1445620nc52 = this.LIZJ;
            AbstractC1446550nda abstractC1446550ndaLIZJ2 = this.LIZ.e.LIZJ();
            if (abstractC1446550ndaLIZJ2 == null) {
                PreInitFragmentContext.r.getClass();
                abstractC1446550ndaLIZJ2 = PreInitFragmentContext.Companion.LIZ();
            }
            PreRoomCreateInfoRequestHandleTask preRoomCreateInfoRequestHandleTask = new PreRoomCreateInfoRequestHandleTask(c1445620nc52, abstractC1446550ndaLIZJ2);
            LIZIZ(preRoomCreateInfoRequestHandleTask, map, c1446750ndu);
            C1446700ndp.LIZ(preRoomCreateInfoRequestHandleTask, arrayList, new ALambdaS861S0100000_30(this, 201));
            C1445620nc5 c1445620nc53 = this.LIZJ;
            AbstractC1446550nda abstractC1446550ndaLIZJ3 = this.LIZ.e.LIZJ();
            if (abstractC1446550ndaLIZJ3 == null) {
                PreInitFragmentContext.r.getClass();
                abstractC1446550ndaLIZJ3 = PreInitFragmentContext.Companion.LIZ();
            }
            UserPermissionRequestHandleTask userPermissionRequestHandleTask = new UserPermissionRequestHandleTask(c1445620nc53, abstractC1446550ndaLIZJ3);
            LIZIZ(userPermissionRequestHandleTask, map, c1446750ndu);
            C1446700ndp.LIZ(userPermissionRequestHandleTask, arrayList, null);
            AbstractC1446950neE abstractC1446950neE2 = new AbstractC1446950neE(componentSystem) { // from class: X.0nbU
                public final C1444860nar LIZJ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446820ne1.LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
                    this.LIZJ = componentSystem;
                }

                @Override // X.AbstractC1446950neE
                public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                    Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                    C1444860nar c1444860nar = this.LIZJ;
                    c1444860nar.getClass();
                    ArrayList<C0QKV<? extends Widget>> arrayList2 = C1445200nbP.LIZ;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator<C0QKV<? extends Widget>> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(new C0QKU(it.next()));
                    }
                    PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = c1444860nar.LJFF;
                    if (previewWidgetConfigLoaderNew == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                        previewWidgetConfigLoaderNew = null;
                    }
                    previewWidgetConfigLoaderNew.LIZIZ(arrayList3, c1444860nar.LIZ, 0L, 0L, new Runnable() { // from class: X.0nbV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    });
                    return C1446980neH.LIZ;
                }
            };
            LIZIZ(abstractC1446950neE2, map, c1446750ndu);
            C1446700ndp.LIZ(abstractC1446950neE2, arrayList, null);
            C1444420na9 c1444420na9 = new C1444420na9(this.LIZ, this.LIZJ);
            LIZIZ(c1444420na9, map, C1446820ne1.LIZ);
            C1446700ndp.LIZ(c1444420na9, arrayList, null);
            final StartLiveScene startLiveScene2 = this.LIZ;
            C1446720ndr c1446720ndr = new C1446720ndr(startLiveScene2) { // from class: X.0ndq
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(C1446830ne2.LIZ);
                    Intrinsics.checkNotNullParameter(startLiveScene2, "startLiveScene");
                }
            };
            LIZIZ(c1446720ndr, map, c1446750ndu);
            C1446700ndp.LIZ(c1446720ndr, arrayList, null);
            final StartLiveScene startLiveScene3 = this.LIZ;
            InterfaceC1447060neP interfaceC1447060neP = new InterfaceC1447060neP(startLiveScene3) { // from class: X.0nbA
                public final StartLiveScene LIZ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446880ne7.LIZ;
                }

                @Override // X.InterfaceC1447060neP
                public final void run() throws Resources.NotFoundException {
                    C1445040nb9 c1445040nb9 = new C1445040nb9(this.LIZ);
                    c1445040nb9.WV();
                    InterfaceC1444510naI interfaceC1444510naI = (InterfaceC1444510naI) this.LIZ.getAbility(InterfaceC1444510naI.class);
                    if (interfaceC1444510naI != null) {
                        interfaceC1444510naI.NW(c1445040nb9);
                    }
                    this.LIZ.j.LIZ(InterfaceC1445630nc6.class, c1445040nb9);
                }

                {
                    Intrinsics.checkNotNullParameter(startLiveScene3, "startLiveScene");
                    this.LIZ = startLiveScene3;
                }
            };
            LIZIZ(interfaceC1447060neP, map, c1446720ndr.LIZJ);
            C1446810ne0 c1446810ne0 = C1446810ne0.LIZ;
            LIZIZ(interfaceC1447060neP, map, c1446810ne0);
            C1446700ndp.LIZ(interfaceC1447060neP, arrayList, null);
            InterfaceC1447060neP interfaceC1447060neP2 = new InterfaceC1447060neP(componentSystem) { // from class: X.0nbG
                public final C1444860nar LIZ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446740ndt.LIZ;
                }

                @Override // X.InterfaceC1447060neP
                public final void run() {
                    PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew;
                    C0QKV<? extends Widget> next;
                    StartLiveScene startLiveScene4;
                    C1444870nas c1444870nasLJ2;
                    C1444860nar c1444860nar = this.LIZ;
                    c1444860nar.getClass();
                    ArrayList<C0QKV<? extends Widget>> arrayList2 = C1445200nbP.LIZIZ;
                    Iterator<C0QKV<? extends Widget>> it = arrayList2.iterator();
                    while (true) {
                        previewWidgetConfigLoaderNew = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.LIZ, "SinglePageShootModeWidget")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (C1559805wv.LIZ.getValue().booleanValue() && (startLiveScene4 = c1444860nar.LIZ) != null && (c1444870nasLJ2 = startLiveScene4.LJ()) != null && c1444870nasLJ2.LJII) {
                        if (next == null) {
                            arrayList2.add(new C0QKV<>("SinglePageShootModeWidget", SinglePageShootModeWidget.class));
                        }
                    } else if (next != null) {
                        arrayList2.remove(next);
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator<C0QKV<? extends Widget>> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new C0QKU(it2.next()));
                    }
                    PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew2 = c1444860nar.LJFF;
                    if (previewWidgetConfigLoaderNew2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                    } else {
                        previewWidgetConfigLoaderNew = previewWidgetConfigLoaderNew2;
                    }
                    previewWidgetConfigLoaderNew.LIZIZ(arrayList3, c1444860nar.LIZ, 0L, 0L, new Runnable() { // from class: X.0nbH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    });
                }

                {
                    Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
                    this.LIZ = componentSystem;
                }
            };
            LIZIZ(interfaceC1447060neP2, map, c1446810ne0);
            C1446880ne7 c1446880ne7 = C1446880ne7.LIZ;
            LIZIZ(interfaceC1447060neP2, map, c1446880ne7);
            C1446700ndp.LIZ(interfaceC1447060neP2, arrayList, null);
            AbstractC1446950neE abstractC1446950neE3 = new AbstractC1446950neE() { // from class: X.0ndi
                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return new AbstractC1446650ndk() { // from class: X.0ndv
                        {
                            TaskLevel taskLevel = TaskLevel.System;
                        }
                    };
                }

                @Override // X.AbstractC1446950neE
                public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                    Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                    if (!NewPluginType.LiveResource.isInstalled() && !(!r1.isInstalled())) {
                        return new C1446940neD("Error");
                    }
                    PreviewDataContext.c.getClass();
                    StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                    if (startLiveViewModel != null) {
                        startLiveViewModel.u10();
                    }
                    return C1446980neH.LIZ;
                }
            };
            LIZIZ(abstractC1446950neE3, map, c1446810ne0);
            LIZIZ(abstractC1446950neE3, map, c1446720ndr.LIZJ);
            C1446700ndp.LIZ(abstractC1446950neE3, arrayList, null);
            Lazy lazy = NewStartLiveFragmentConfig.LIZ;
            if (NewStartLiveFragmentConfig.LIZ(null)) {
                if (((C1444870nas) this.LIZ.LIZJ()).LJIIIIZZ) {
                    QuickStartP0ComponentsLoadTask quickStartP0ComponentsLoadTask = new QuickStartP0ComponentsLoadTask(this.LIZJ, componentSystem);
                    LIZIZ(quickStartP0ComponentsLoadTask, map, c1446880ne7);
                    LIZIZ(quickStartP0ComponentsLoadTask, map, c1446810ne0);
                    LIZIZ(quickStartP0ComponentsLoadTask, map, C1446740ndt.LIZ);
                    LIZIZ(quickStartP0ComponentsLoadTask, map, c1446720ndr.LIZJ);
                    LIZIZ(quickStartP0ComponentsLoadTask, map, C1446920neB.LIZ);
                    C1446700ndp.LIZ(quickStartP0ComponentsLoadTask, arrayList, null);
                    StartCaptureAndRenderTask startCaptureAndRenderTask = new StartCaptureAndRenderTask(this.LIZ.g);
                    C1446910neA c1446910neA = C1446910neA.LIZ;
                    LIZIZ(startCaptureAndRenderTask, map, c1446910neA);
                    LIZIZ(startCaptureAndRenderTask, map, c1446720ndr.LIZJ);
                    C1446700ndp.LIZ(startCaptureAndRenderTask, arrayList, null);
                    QuickStartOtherComponentsLoadTask quickStartOtherComponentsLoadTask = new QuickStartOtherComponentsLoadTask(componentSystem);
                    LIZIZ(quickStartOtherComponentsLoadTask, map, c1446910neA);
                    LIZIZ(quickStartOtherComponentsLoadTask, map, C1446870ne6.LIZ);
                    LIZIZ(quickStartOtherComponentsLoadTask, map, c1446720ndr.LIZJ);
                    C1446700ndp.LIZ(quickStartOtherComponentsLoadTask, arrayList, null);
                } else {
                    InOrderP0ComponentsLoadTask inOrderP0ComponentsLoadTask = new InOrderP0ComponentsLoadTask(componentSystem);
                    LIZIZ(inOrderP0ComponentsLoadTask, map, c1446880ne7);
                    LIZIZ(inOrderP0ComponentsLoadTask, map, c1446810ne0);
                    LIZIZ(inOrderP0ComponentsLoadTask, map, c1446720ndr.LIZJ);
                    LIZIZ(inOrderP0ComponentsLoadTask, map, C1446740ndt.LIZ);
                    C1446700ndp.LIZ(inOrderP0ComponentsLoadTask, arrayList, null);
                    StartCaptureAndRenderTask startCaptureAndRenderTask2 = new StartCaptureAndRenderTask(this.LIZ.g);
                    C1446790ndy c1446790ndy = C1446790ndy.LIZ;
                    LIZIZ(startCaptureAndRenderTask2, map, c1446790ndy);
                    LIZIZ(startCaptureAndRenderTask2, map, c1446720ndr.LIZJ);
                    C1446700ndp.LIZ(startCaptureAndRenderTask2, arrayList, null);
                    InOrderOtherComponentsLoadTask inOrderOtherComponentsLoadTask = new InOrderOtherComponentsLoadTask(componentSystem);
                    LIZIZ(inOrderOtherComponentsLoadTask, map, c1446790ndy);
                    LIZIZ(inOrderOtherComponentsLoadTask, map, c1446720ndr.LIZJ);
                    LIZIZ(inOrderOtherComponentsLoadTask, map, C1446870ne6.LIZ);
                    C1446700ndp.LIZ(inOrderOtherComponentsLoadTask, arrayList, null);
                }
            } else {
                final C1445620nc5 c1445620nc54 = this.LIZJ;
                AbstractC1446950neE abstractC1446950neE4 = new AbstractC1446950neE(c1445620nc54, componentSystem) { // from class: X.0nc7
                    public final C1445620nc5 LIZJ;
                    public final C1444860nar LIZLLL;

                    @Override // X.InterfaceC1447060neP
                    public final AbstractC783390UhS getName() {
                        return new AbstractC1446650ndk() { // from class: X.0ne5
                            {
                                TaskLevel taskLevel = TaskLevel.System;
                            }
                        };
                    }

                    @Override // X.AbstractC1446950neE
                    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                        if (!StartPageAbConfig.LIZLLL()) {
                            this.LIZJ.LIZ();
                        }
                        this.LIZLLL.LIZ();
                        return C1446980neH.LIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1445620nc54, "roomCoreDataCenter");
                        Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
                        this.LIZJ = c1445620nc54;
                        this.LIZLLL = componentSystem;
                    }
                };
                LIZIZ(abstractC1446950neE4, map, c1446880ne7);
                LIZIZ(abstractC1446950neE4, map, c1446810ne0);
                C1446740ndt c1446740ndt = C1446740ndt.LIZ;
                LIZIZ(abstractC1446950neE4, map, c1446740ndt);
                LIZIZ(abstractC1446950neE4, map, C1446920neB.LIZ);
                C1446700ndp.LIZ(abstractC1446950neE4, arrayList, new ALambdaS861S0100000_30(this, 202));
                AbstractC1446950neE abstractC1446950neE5 = new AbstractC1446950neE(componentSystem) { // from class: X.0ndo
                    public final C1444860nar LIZJ;

                    @Override // X.InterfaceC1447060neP
                    public final AbstractC783390UhS getName() {
                        return new AbstractC1446650ndk() { // from class: X.0ndz
                            {
                                TaskLevel taskLevel = TaskLevel.System;
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
                        this.LIZJ = componentSystem;
                    }

                    @Override // X.AbstractC1446950neE
                    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                        this.LIZJ.LIZ();
                        return C1446980neH.LIZ;
                    }
                };
                LIZIZ(abstractC1446950neE5, map, c1446880ne7);
                LIZIZ(abstractC1446950neE5, map, c1446810ne0);
                LIZIZ(abstractC1446950neE5, map, c1446740ndt);
                C1446700ndp.LIZ(abstractC1446950neE5, arrayList, new ALambdaS861S0100000_30(this, CameraPositionSearchWaitTime.DEFAULT));
            }
        } else {
            C1446660ndl c1446660ndl = new C1446660ndl(this.LIZ, this.LIZJ);
            InterfaceC1447060neP interfaceC1447060neP3 = new InterfaceC1447060neP(sceneContext) { // from class: X.0ndj
                public final WeakReference<Fragment> LIZ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446770ndw.LIZ;
                }

                @Override // X.InterfaceC1447060neP
                public final void run() {
                    ILinkVideoManager linkVideoManager;
                    C1440830nUM.LIZ = this.LIZ;
                    IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                    if (iRoomModuleService != null && (linkVideoManager = iRoomModuleService.getLinkVideoManager()) != null) {
                        linkVideoManager.clearLinkedVideoId();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
                    this.LIZ = new WeakReference<>(sceneContext);
                }
            };
            AbstractC1446950neE abstractC1446950neE6 = new AbstractC1446950neE() { // from class: X.0ndg
                @Override // X.AbstractC1446950neE, X.InterfaceC1447060neP
                public final void run() {
                }

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446750ndu.LIZ;
                }

                @Override // X.AbstractC1446950neE
                public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                    Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                    C301650BlI c301650BlI = C301650BlI.LIZ;
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.corepath.uti.pre69", "chserava", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("NewStartLiveFragmentTag", "checkServiceAvailable: false!! rua exception:" + e + ", this:" + c301650BlI.hashCode());
                    }
                    if (ServiceManager.getService(IUserService.class) != null && ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user() != null) {
                        ALogger.d("NewStartLiveFragmentTag", "checkServiceAvailable: true, this:" + c301650BlI.hashCode());
                        return C1446980neH.LIZ;
                    }
                    ALogger.e("NewStartLiveFragmentTag", "checkServiceAvailable: false!! rua ,this:" + c301650BlI.hashCode());
                    ALogger.e("NewStartLiveFragmentTag", "onCreate: checkServiceAvailable false, finish activity");
                    return new C1446940neD("Start Check Error.");
                }
            };
            final StartLiveScene startLiveScene4 = c1446660ndl.LIZ;
            abstractC1446950neE6.LIZ = new InterfaceC1446990neI(startLiveScene4) { // from class: X.0ndn
                public final StartLiveScene LIZ;

                @Override // X.InterfaceC1446990neI
                public final void onError() {
                    FragmentActivity activity = this.LIZ.c.getActivity();
                    if (activity == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, R.string.__res_0x7f119652, 0));
                    activity.finish();
                    this.LIZ.getClass();
                }

                {
                    Intrinsics.checkNotNullParameter(startLiveScene4, "startLiveScene");
                    this.LIZ = startLiveScene4;
                }
            };
            C1444870nas c1444870nasLJ2 = c1446660ndl.LIZ.LJ();
            C1445620nc5 c1445620nc55 = c1446660ndl.LIZIZ;
            AbstractC1446550nda abstractC1446550ndaLIZJ4 = c1446660ndl.LIZ.e.LIZJ();
            if (abstractC1446550ndaLIZJ4 == null) {
                PreInitFragmentContext.r.getClass();
                abstractC1446550ndaLIZJ4 = PreInitFragmentContext.Companion.LIZ();
            }
            RoomCreateInfoRequestHandleTask roomCreateInfoRequestHandleTask2 = new RoomCreateInfoRequestHandleTask(c1444870nasLJ2, c1445620nc55, abstractC1446550ndaLIZJ4);
            C1445620nc5 c1445620nc56 = c1446660ndl.LIZIZ;
            AbstractC1446550nda abstractC1446550ndaLIZJ5 = c1446660ndl.LIZ.e.LIZJ();
            if (abstractC1446550ndaLIZJ5 == null) {
                PreInitFragmentContext.r.getClass();
                abstractC1446550ndaLIZJ5 = PreInitFragmentContext.Companion.LIZ();
            }
            PreRoomCreateInfoRequestHandleTask preRoomCreateInfoRequestHandleTask2 = new PreRoomCreateInfoRequestHandleTask(c1445620nc56, abstractC1446550ndaLIZJ5);
            C1445620nc5 c1445620nc57 = c1446660ndl.LIZIZ;
            AbstractC1446550nda abstractC1446550ndaLIZJ6 = c1446660ndl.LIZ.e.LIZJ();
            if (abstractC1446550ndaLIZJ6 == null) {
                PreInitFragmentContext.r.getClass();
                abstractC1446550ndaLIZJ6 = PreInitFragmentContext.Companion.LIZ();
            }
            UserPermissionRequestHandleTask userPermissionRequestHandleTask2 = new UserPermissionRequestHandleTask(c1445620nc57, abstractC1446550ndaLIZJ6);
            AbstractC1446950neE abstractC1446950neE7 = new AbstractC1446950neE(componentSystem) { // from class: X.0nbU
                public final C1444860nar LIZJ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446820ne1.LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
                    this.LIZJ = componentSystem;
                }

                @Override // X.AbstractC1446950neE
                public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                    Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                    C1444860nar c1444860nar = this.LIZJ;
                    c1444860nar.getClass();
                    ArrayList<C0QKV<? extends Widget>> arrayList2 = C1445200nbP.LIZ;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator<C0QKV<? extends Widget>> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(new C0QKU(it.next()));
                    }
                    PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = c1444860nar.LJFF;
                    if (previewWidgetConfigLoaderNew == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                        previewWidgetConfigLoaderNew = null;
                    }
                    previewWidgetConfigLoaderNew.LIZIZ(arrayList3, c1444860nar.LIZ, 0L, 0L, new Runnable() { // from class: X.0nbV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    });
                    return C1446980neH.LIZ;
                }
            };
            C1444420na9 c1444420na92 = new C1444420na9(c1446660ndl.LIZ, c1446660ndl.LIZIZ);
            final StartLiveScene startLiveScene5 = c1446660ndl.LIZ;
            C1446720ndr c1446720ndr2 = new C1446720ndr(startLiveScene5) { // from class: X.0ndq
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(C1446830ne2.LIZ);
                    Intrinsics.checkNotNullParameter(startLiveScene5, "startLiveScene");
                }
            };
            final StartLiveScene startLiveScene6 = c1446660ndl.LIZ;
            InterfaceC1447060neP interfaceC1447060neP4 = new InterfaceC1447060neP(startLiveScene6) { // from class: X.0nbA
                public final StartLiveScene LIZ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446880ne7.LIZ;
                }

                @Override // X.InterfaceC1447060neP
                public final void run() throws Resources.NotFoundException {
                    C1445040nb9 c1445040nb9 = new C1445040nb9(this.LIZ);
                    c1445040nb9.WV();
                    InterfaceC1444510naI interfaceC1444510naI = (InterfaceC1444510naI) this.LIZ.getAbility(InterfaceC1444510naI.class);
                    if (interfaceC1444510naI != null) {
                        interfaceC1444510naI.NW(c1445040nb9);
                    }
                    this.LIZ.j.LIZ(InterfaceC1445630nc6.class, c1445040nb9);
                }

                {
                    Intrinsics.checkNotNullParameter(startLiveScene6, "startLiveScene");
                    this.LIZ = startLiveScene6;
                }
            };
            InterfaceC1447060neP interfaceC1447060neP5 = new InterfaceC1447060neP(componentSystem) { // from class: X.0nbG
                public final C1444860nar LIZ;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return C1446740ndt.LIZ;
                }

                @Override // X.InterfaceC1447060neP
                public final void run() {
                    PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew;
                    C0QKV<? extends Widget> next;
                    StartLiveScene startLiveScene42;
                    C1444870nas c1444870nasLJ22;
                    C1444860nar c1444860nar = this.LIZ;
                    c1444860nar.getClass();
                    ArrayList<C0QKV<? extends Widget>> arrayList2 = C1445200nbP.LIZIZ;
                    Iterator<C0QKV<? extends Widget>> it = arrayList2.iterator();
                    while (true) {
                        previewWidgetConfigLoaderNew = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.LIZ, "SinglePageShootModeWidget")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (C1559805wv.LIZ.getValue().booleanValue() && (startLiveScene42 = c1444860nar.LIZ) != null && (c1444870nasLJ22 = startLiveScene42.LJ()) != null && c1444870nasLJ22.LJII) {
                        if (next == null) {
                            arrayList2.add(new C0QKV<>("SinglePageShootModeWidget", SinglePageShootModeWidget.class));
                        }
                    } else if (next != null) {
                        arrayList2.remove(next);
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator<C0QKV<? extends Widget>> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new C0QKU(it2.next()));
                    }
                    PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew2 = c1444860nar.LJFF;
                    if (previewWidgetConfigLoaderNew2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                    } else {
                        previewWidgetConfigLoaderNew = previewWidgetConfigLoaderNew2;
                    }
                    previewWidgetConfigLoaderNew.LIZIZ(arrayList3, c1444860nar.LIZ, 0L, 0L, new Runnable() { // from class: X.0nbH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    });
                }

                {
                    Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
                    this.LIZ = componentSystem;
                }
            };
            AbstractC1446950neE abstractC1446950neE8 = new AbstractC1446950neE() { // from class: X.0ndi
                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return new AbstractC1446650ndk() { // from class: X.0ndv
                        {
                            TaskLevel taskLevel = TaskLevel.System;
                        }
                    };
                }

                @Override // X.AbstractC1446950neE
                public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                    Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                    if (!NewPluginType.LiveResource.isInstalled() && !(!r1.isInstalled())) {
                        return new C1446940neD("Error");
                    }
                    PreviewDataContext.c.getClass();
                    StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                    if (startLiveViewModel != null) {
                        startLiveViewModel.u10();
                    }
                    return C1446980neH.LIZ;
                }
            };
            QuickStartP0ComponentsLoadTask quickStartP0ComponentsLoadTask2 = new QuickStartP0ComponentsLoadTask(c1446660ndl.LIZIZ, componentSystem);
            StartCaptureAndRenderTask startCaptureAndRenderTask3 = new StartCaptureAndRenderTask(c1446660ndl.LIZ.g);
            QuickStartOtherComponentsLoadTask quickStartOtherComponentsLoadTask2 = new QuickStartOtherComponentsLoadTask(componentSystem);
            final C1445620nc5 c1445620nc58 = c1446660ndl.LIZIZ;
            AbstractC1446950neE abstractC1446950neE9 = new AbstractC1446950neE(c1445620nc58, componentSystem) { // from class: X.0nc7
                public final C1445620nc5 LIZJ;
                public final C1444860nar LIZLLL;

                @Override // X.InterfaceC1447060neP
                public final AbstractC783390UhS getName() {
                    return new AbstractC1446650ndk() { // from class: X.0ne5
                        {
                            TaskLevel taskLevel = TaskLevel.System;
                        }
                    };
                }

                @Override // X.AbstractC1446950neE
                public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
                    Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                    if (!StartPageAbConfig.LIZLLL()) {
                        this.LIZJ.LIZ();
                    }
                    this.LIZLLL.LIZ();
                    return C1446980neH.LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(c1445620nc58, "roomCoreDataCenter");
                    Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
                    this.LIZJ = c1445620nc58;
                    this.LIZLLL = componentSystem;
                }
            };
            C1446700ndp.LIZ(interfaceC1447060neP3, arrayList, null);
            C1446660ndl.LIZ(abstractC1446950neE6, map, C1446770ndw.LIZ);
            C1446700ndp.LIZ(abstractC1446950neE6, arrayList, null);
            C1446750ndu c1446750ndu2 = C1446750ndu.LIZ;
            C1446660ndl.LIZ(roomCreateInfoRequestHandleTask2, map, c1446750ndu2);
            C1446700ndp.LIZ(roomCreateInfoRequestHandleTask2, arrayList, null);
            C1446660ndl.LIZ(preRoomCreateInfoRequestHandleTask2, map, c1446750ndu2);
            C1446700ndp.LIZ(preRoomCreateInfoRequestHandleTask2, arrayList, null);
            C1446660ndl.LIZ(userPermissionRequestHandleTask2, map, c1446750ndu2);
            C1446700ndp.LIZ(userPermissionRequestHandleTask2, arrayList, null);
            C1446660ndl.LIZ(abstractC1446950neE7, map, c1446750ndu2);
            C1446700ndp.LIZ(abstractC1446950neE7, arrayList, null);
            C1446660ndl.LIZ(c1446720ndr2, map, c1446750ndu2);
            C1446700ndp.LIZ(c1446720ndr2, arrayList, null);
            C1446660ndl.LIZ(c1444420na92, map, C1446820ne1.LIZ);
            boolean z = !new SSettingKey<Boolean>() { // from class: X.0OrE
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue();
            C1446920neB c1446920neB = C1446920neB.LIZ;
            AbstractC783390UhS[] abstractC783390UhSArr = {c1446920neB};
            if (z) {
                C1446660ndl.LIZ(c1444420na92, map, (AbstractC783390UhS[]) Arrays.copyOf(abstractC783390UhSArr, 1));
            }
            C1446660ndl.LIZ(c1444420na92, map, C1446840ne3.LIZ);
            C1446700ndp.LIZ(c1444420na92, arrayList, null);
            C1446660ndl.LIZ(interfaceC1447060neP4, map, c1446720ndr2.LIZJ);
            C1446810ne0 c1446810ne02 = C1446810ne0.LIZ;
            C1446660ndl.LIZ(interfaceC1447060neP4, map, c1446810ne02);
            C1446700ndp.LIZ(interfaceC1447060neP4, arrayList, null);
            C1446660ndl.LIZ(interfaceC1447060neP5, map, c1446810ne02);
            C1446880ne7 c1446880ne72 = C1446880ne7.LIZ;
            C1446660ndl.LIZ(interfaceC1447060neP5, map, c1446880ne72);
            C1446700ndp.LIZ(interfaceC1447060neP5, arrayList, null);
            C1446660ndl.LIZ(abstractC1446950neE8, map, c1446810ne02);
            C1446660ndl.LIZ(abstractC1446950neE8, map, c1446720ndr2.LIZJ);
            C1446700ndp.LIZ(abstractC1446950neE8, arrayList, null);
            Lazy lazy2 = NewStartLiveFragmentConfig.LIZ;
            if (NewStartLiveFragmentConfig.LIZ(null)) {
                C1446660ndl.LIZ(quickStartP0ComponentsLoadTask2, map, c1446880ne72);
                C1446660ndl.LIZ(quickStartP0ComponentsLoadTask2, map, c1446810ne02);
                C1446660ndl.LIZ(quickStartP0ComponentsLoadTask2, map, C1446740ndt.LIZ);
                C1446660ndl.LIZ(quickStartP0ComponentsLoadTask2, map, c1446720ndr2.LIZJ);
                AbstractC783390UhS[] abstractC783390UhSArr2 = {c1446920neB};
                if (!r14.getValue().booleanValue()) {
                    C1446660ndl.LIZ(quickStartP0ComponentsLoadTask2, map, (AbstractC783390UhS[]) Arrays.copyOf(abstractC783390UhSArr2, 1));
                }
                C1446700ndp.LIZ(quickStartP0ComponentsLoadTask2, arrayList, null);
                C1446910neA c1446910neA2 = C1446910neA.LIZ;
                C1446660ndl.LIZ(startCaptureAndRenderTask3, map, c1446910neA2);
                C1446660ndl.LIZ(startCaptureAndRenderTask3, map, c1446720ndr2.LIZJ);
                C1446700ndp.LIZ(startCaptureAndRenderTask3, arrayList, null);
                C1446660ndl.LIZ(quickStartOtherComponentsLoadTask2, map, c1446910neA2);
                C1446660ndl.LIZ(quickStartOtherComponentsLoadTask2, map, C1446870ne6.LIZ);
                C1446660ndl.LIZ(quickStartOtherComponentsLoadTask2, map, c1446720ndr2.LIZJ);
                C1446700ndp.LIZ(quickStartOtherComponentsLoadTask2, arrayList, null);
            } else {
                C1446660ndl.LIZ(abstractC1446950neE9, map, c1446880ne72);
                C1446660ndl.LIZ(abstractC1446950neE9, map, c1446810ne02);
                C1446660ndl.LIZ(abstractC1446950neE9, map, C1446740ndt.LIZ);
                C1446660ndl.LIZ(abstractC1446950neE9, map, c1446920neB);
                C1446700ndp.LIZ(abstractC1446950neE9, arrayList, null);
            }
        }
        InterfaceC1447060neP interfaceC1447060neP6 = new InterfaceC1447060neP() { // from class: X.0ncP
            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new C1446730nds("IInteractServiceTask");
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    iInteractService.updateSwitchSceneSource("live_shoot_page");
                }
            }
        };
        C1446750ndu c1446750ndu3 = C1446750ndu.LIZ;
        LIZ(interfaceC1447060neP6, arrayList, map, c1446750ndu3);
        LIZ(new InterfaceC1447060neP() { // from class: X.0aMy
            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new C1446730nds("IAiServiceTask");
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                IAiService iAiService;
                IBroadcastPreviewLifecycleListener iBroadcastPreviewLifecycleListenerBroadcastPreviewLifecycleListener;
                if (C911510Zic.LIZ.getValue().getEnableBroadcastPreviewListener() && (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) != null && (iBroadcastPreviewLifecycleListenerBroadcastPreviewLifecycleListener = iAiService.broadcastPreviewLifecycleListener()) != null) {
                    iBroadcastPreviewLifecycleListenerBroadcastPreviewLifecycleListener.onPreviewCreated();
                }
            }
        }, arrayList, map, c1446750ndu3);
        LIZ(new InterfaceC1447060neP() { // from class: X.0aMx
            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new C1446730nds("InstallBMFPlugin");
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                PluginType pluginType = PluginType.LiveBMFSo;
                if (!pluginType.isInstalled()) {
                    ALogger.d("bmf_plugin", "start install bmf so !");
                    IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
                    if (iHostPlugin == null) {
                        ALogger.d("bmf_plugin", "null IHostPlugin");
                        return;
                    }
                    Application applicationLIZ = C442650HHg.LIZ();
                    if (applicationLIZ == null) {
                        ALogger.d("bmf_plugin", "null context");
                    } else {
                        iHostPlugin.check(applicationLIZ, pluginType, "", new InterfaceC2270621DnN() { // from class: X.0aMw
                            @Override // X.InterfaceC2270621DnN
                            public final void onCancel(String packageName) {
                                Intrinsics.checkNotNullParameter(packageName, "packageName");
                                ALogger.d("bmf_plugin", "bmf so plugin install failed!");
                            }

                            @Override // X.InterfaceC2270621DnN
                            public final void onSuccess(String packageName) {
                                Intrinsics.checkNotNullParameter(packageName, "packageName");
                                ALogger.d("bmf_plugin", "bmf so plugin install success!");
                            }
                        }, false);
                    }
                }
            }
        }, arrayList, map, c1446750ndu3);
        LIZ(new InterfaceC1447060neP() { // from class: X.0ndm
            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new C1446730nds("GpsStartTask");
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                if (iHostBusiness != null) {
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-live_anchor_verify_overseas_broadcast_address");
                    tokenCertWith.auth("sktk");
                    iHostBusiness.tryToLocate(tokenCertWith);
                }
            }
        }, arrayList, map, c1446750ndu3);
        LIZ(new InterfaceC1447060neP() { // from class: X.0aaP
            @Override // X.InterfaceC1447060neP
            public final AbstractC783390UhS getName() {
                return new C1446730nds("PreviewPaidLiveTraceTask");
            }

            @Override // X.InterfaceC1447060neP
            public final void run() {
                PreviewDataContext.c.getClass();
                StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                if (startLiveViewModel != null) {
                    C929640aBr.LIZIZ(new InterfaceC929650aBs(startLiveViewModel) { // from class: X.0aaO
                        public final StartLiveViewModel LIZ;

                        @Override // X.InterfaceC929650aBs
                        public final String H() {
                            return "";
                        }

                        @Override // X.InterfaceC929650aBs
                        public final String LIZ() {
                            return "false";
                        }

                        @Override // X.InterfaceC929650aBs
                        public final String LIZIZ() {
                            return "";
                        }

                        @Override // X.InterfaceC929650aBs
                        public final void getEpisodeId() {
                        }

                        @Override // X.InterfaceC929650aBs
                        public final String getRoomId() {
                            return GeckoXAdapter.INVALID_BUCKET_ID;
                        }

                        @Override // X.InterfaceC929650aBs
                        public final String LIZJ() {
                            if (this.LIZ.Fl1().getValue().intValue() == 1) {
                                return ProfileManager.VERSION;
                            }
                            return "0";
                        }

                        @Override // X.InterfaceC929650aBs
                        public final long getTicketId() {
                            return this.LIZ.am1().getValue().longValue();
                        }

                        @Override // X.InterfaceC929650aBs
                        public final String getUserId() {
                            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
                            try {
                                C04QB hostService = TTLiveSDKContext.getHostService();
                                if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null) {
                                    String currentUserIdStr = interfaceC1485280oe3LJIIIIZZ.getCurrentUserIdStr();
                                    if (currentUserIdStr != null) {
                                        return currentUserIdStr;
                                    }
                                }
                                return "0";
                            } catch (NullPointerException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.pai13", "gusid", "java/lang/NullPointerException", ProfileManager.VERSION);
                                return "0";
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
                            this.LIZ = startLiveViewModel;
                        }
                    });
                }
            }
        }, arrayList, map, c1446750ndu3);
        LIZ(new PreviewChallengeTask(this.LIZ.LJ(), new PreviewPageCorePathWayManager$runInitTask$1(this.LIZ)), arrayList, map, c1446750ndu3);
        LIZ(new PreviewAsrInitTask(this.LIZ.e.LIZLLL()), arrayList, map, c1446750ndu3);
        this.LIZIZ.LIZJ(arrayList, map);
    }

    public static void LIZIZ(InterfaceC1447060neP interfaceC1447060neP, HashMap map, AbstractC783390UhS... abstractC783390UhSArr) {
        ArrayList arrayList = (ArrayList) map.get(interfaceC1447060neP);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (AbstractC783390UhS abstractC783390UhS : abstractC783390UhSArr) {
            arrayList.add(abstractC783390UhS);
        }
        map.put(interfaceC1447060neP, arrayList);
    }

    public static void LIZ(InterfaceC1447060neP interfaceC1447060neP, ArrayList arrayList, HashMap map, C1446750ndu c1446750ndu) {
        LIZIZ(interfaceC1447060neP, map, c1446750ndu);
        arrayList.add(interfaceC1447060neP);
    }
}
