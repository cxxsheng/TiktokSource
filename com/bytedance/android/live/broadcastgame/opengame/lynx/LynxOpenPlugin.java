package com.bytedance.android.live.broadcastgame.opengame.lynx;

import X.AbstractC1476610oQ4;
import X.C02OF;
import X.C1462970o44;
import X.C1463530o4y;
import X.C1464590o6g;
import X.C1465180o7d;
import X.C1465310o7q;
import X.C1465560o8F;
import X.C1466600o9v;
import X.C1474650oMu;
import X.C1475170oNk;
import X.C1476340oPd;
import X.C1476350oPe;
import X.C1476640oQ7;
import X.C1476660oQ9;
import X.C1486500og1;
import X.C1929407aL;
import X.InterfaceC1465150o7a;
import X.InterfaceC1465460o85;
import X.InterfaceC1465790o8c;
import X.InterfaceC1466620o9x;
import X.InterfaceC1476330oPc;
import X.InterfaceC1476370oPg;
import X.InterfaceC1476480oPr;
import X.InterfaceC1476490oPs;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.transition.Slide;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.LaunchMode;
import com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.bdp.live.livecontainer.base.LiveContainerParams;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.bdp.live.livecontainer.lynx.LiveMetaHelper;
import com.bytedance.bdp.live.livecontainer.meta.LiveMeta;
import com.bytedance.bdp.live.livecontainer.meta.metainfo.MetaInfoResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.navigator.LynxHolder;
import com.lynx.tasm.navigator.LynxNavigator;
import com.lynx.tasm.navigator.LynxRoute;
import com.lynx.tasm.navigator.LynxViewCreationListener;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;
import kotlin.jvm.internal.ALambdaS149S0400000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS58S1300000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes25.dex */
public final class LynxOpenPlugin extends LiveBasePluginWithPanel implements LynxHolder {
    public InterfaceC1476330oPc A;
    public final InterfaceC1465790o8c B;
    public final C1476340oPd C;
    public final C1476350oPe D;
    public final PluginContext q;
    public InterfaceC1465460o85 r;
    public IOpenLynxComponent s;

    /* renamed from: t, reason: collision with root package name */
    public final Stack<IOpenLynxComponent> f5717t;
    public String u;
    public String v;
    public String w;
    public boolean x;
    public long y;
    public boolean z;

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.InterfaceC1465410o80
    public final void LJI() {
        super.LJI();
        this.x = true;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel
    public final InterfaceC1476490oPs LJIIJJI() {
        return new AbstractC1476610oQ4() { // from class: com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin$createOpenPanelFactory$1
            @Override // X.AbstractC1476610oQ4
            public final Function0<InterfaceC1476330oPc> LIZLLL() {
                return new ALambdaS861S0100000_30(this.LIZIZ, 359);
            }
        };
    }

    @Override // X.InterfaceC1466740oA9
    public final void LIZIZ() {
        C1465310o7q.LJFF("LynxOpenPlugin", "on panel real show");
        if (this.f5717t.isEmpty()) {
            LJJI();
        }
        LJIJJLI();
    }

    @Override // X.InterfaceC1466740oA9
    public final void LIZJ() {
        C1465310o7q.LJFF("LynxOpenPlugin", "on panel real hide");
        LJJ();
        LJIJJ();
    }

    public final Map<String, Object> LJIJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("startMode", Integer.valueOf(LJIIL()));
        return linkedHashMap;
    }

    public final void LJJ() {
        IOpenLynxComponent iOpenLynxComponent = this.s;
        LynxView lynxView = null;
        if (iOpenLynxComponent != null) {
            lynxView = iOpenLynxComponent.getLynxView();
        }
        if ((lynxView instanceof LynxView) && lynxView != null) {
            LJIL(lynxView);
        }
        C1465310o7q.LJI("root lynx view enter background", "");
    }

    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void quit() {
        if (this.f5717t.size() <= 0) {
            this.q.getRuntime().LIZ();
        }
    }

    public final void LJIJI() {
        ViewGroup contentView;
        this.s = LJIIZILJ(this.q.getPluginInfo(), this.C, true);
        InterfaceC1476330oPc interfaceC1476330oPc = this.A;
        LynxView lynxView = null;
        if (interfaceC1476330oPc != null && (contentView = interfaceC1476330oPc.getContentView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(contentView);
            IOpenLynxComponent iOpenLynxComponent = this.s;
            if (iOpenLynxComponent != null) {
                lynxView = iOpenLynxComponent.getLynxView();
            }
            contentView.addView(lynxView);
        }
    }

    public final void LJIJJ() {
        if (!this.f5717t.isEmpty()) {
            LynxView lynxView = this.f5717t.peek().getLynxView();
            if ((lynxView instanceof LynxView) && lynxView != null) {
                LJIL(lynxView);
                C1465310o7q.LJI("lyxn 栈顶子页面 进入后台", "");
            }
        }
    }

    public final void LJIJJLI() {
        if (!this.f5717t.isEmpty()) {
            LynxView lynxView = this.f5717t.peek().getLynxView();
            if ((lynxView instanceof LynxView) && lynxView != null) {
                if (ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE.INSTANCE.getValue().booleanValue()) {
                    lynxView.onEnterForeground();
                }
                C1465310o7q.LJI("lyxn 栈顶子页面 进入前台", "");
            }
        }
    }

    public final void LJJI() {
        if (this.f5717t.isEmpty()) {
            IOpenLynxComponent iOpenLynxComponent = this.s;
            LynxView lynxView = null;
            if (iOpenLynxComponent != null) {
                lynxView = iOpenLynxComponent.getLynxView();
            }
            if ((lynxView instanceof LynxView) && lynxView != null && ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE.INSTANCE.getValue().booleanValue()) {
                lynxView.onEnterForeground();
            }
            C1465310o7q.LJI("root lynx view enter foreground", "");
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.AbstractC1476310oPa, X.InterfaceC1465410o80
    public final void onHide() {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AQl1;
        super.onHide();
        if (this.x && this.f) {
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1616790s4AQl1 = c1462970o44LIZ.ql1()) != null) {
                interfaceC1616790s4AQl1.LIZ(Boolean.TRUE);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.InterfaceC1465410o80
    public final void onStop() {
        super.onStop();
        this.z = true;
        InterfaceC1476480oPr interfaceC1476480oPr = this.e;
        if (interfaceC1476480oPr != null) {
            interfaceC1476480oPr.release();
        }
        IOpenLynxComponent iOpenLynxComponent = this.s;
        if (iOpenLynxComponent != null) {
            iOpenLynxComponent.release();
        }
        Iterator<T> it = this.f5717t.iterator();
        while (it.hasNext()) {
            ((InterfaceC1476370oPg) it.next()).release();
        }
        InterfaceC1465790o8c interfaceC1465790o8c = this.B;
        if (interfaceC1465790o8c != null) {
            interfaceC1465790o8c.LIZIZ();
        }
        LynxNavigator.inst().unRegisterLynxHolder(this);
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.InterfaceC1465410o80
    public final void onStart() {
        Object objCreateFailure;
        InterfaceC1465790o8c interfaceC1465790o8c;
        super.onStart();
        if (this.q.getPluginInfo().LJ == null) {
            LJIIJ("boot info must not null");
            return;
        }
        LynxNavigator.inst().registerLynxHolder(this);
        if (this.d == LaunchMode.FROM_DEBUG) {
            try {
                objCreateFailure = Uri.parse(this.q.getPluginInfo().LJI);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.ly.lyn84", "ost", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Uri uri = (Uri) objCreateFailure;
            if (uri != null && (interfaceC1465790o8c = this.B) != null) {
                interfaceC1465790o8c.LIZJ(uri, new ALambdaS1015S0100000_30(this, 4));
                return;
            }
            return;
        }
        Disposable disposableSubscribe = Observable.just(this.q.getPluginInfo().LJFF).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 544), 248), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(55), 248));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.LIZ(disposableSubscribe);
    }

    public static void LJIL(LynxView lynxView) {
        if (ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE.INSTANCE.getValue().booleanValue()) {
            lynxView.onEnterBackground();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel
    public final void LJIILL(InterfaceC1476330oPc panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        C1465310o7q.LJFF("LynxOpenPlugin", "on panel create");
        this.A = panel;
        panel.registerListener(new InterfaceC1466620o9x() { // from class: X.0oPf
            @Override // X.InterfaceC1466620o9x
            public final void onPanelCreate() {
            }

            @Override // X.InterfaceC1466620o9x
            public final void onPanelFromLockScreen() {
            }

            @Override // X.InterfaceC1466620o9x
            public final void onBackPressed() {
                InterfaceC1476330oPc interfaceC1476330oPc;
                this.a.q.getRuntime().LIZ();
                if (this.a.f5717t.size() == 0 && (interfaceC1476330oPc = this.a.A) != null) {
                    interfaceC1476330oPc.setTopRightBtnVisibility(0);
                }
            }

            @Override // X.InterfaceC1466620o9x
            public final void onPanelCancel() {
                InterfaceC1476330oPc interfaceC1476330oPc;
                this.a.q.getRuntime().LIZ();
                if (this.a.f5717t.size() == 0 && (interfaceC1476330oPc = this.a.A) != null) {
                    interfaceC1476330oPc.setTopRightBtnVisibility(0);
                }
            }

            @Override // X.InterfaceC1466620o9x
            public final void onPanelInternalDestroy() {
                ViewGroup contentView;
                IOpenLynxComponent iOpenLynxComponent = this.a.s;
                if (iOpenLynxComponent != null) {
                    iOpenLynxComponent.release();
                }
                Iterator<T> it = this.a.f5717t.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1476370oPg) it.next()).release();
                }
                InterfaceC1476330oPc interfaceC1476330oPc = this.a.A;
                if (interfaceC1476330oPc != null && (contentView = interfaceC1476330oPc.getContentView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(contentView);
                }
                InterfaceC1476480oPr interfaceC1476480oPr = this.a.e;
                if (interfaceC1476480oPr != null) {
                    interfaceC1476480oPr.release();
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0oPd] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0oPe] */
    public LynxOpenPlugin(PluginContext pluginContext) {
        InterfaceC1465790o8c interfaceC1465790o8c;
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.q = pluginContext;
        this.f5717t = new Stack<>();
        InterfaceC1465150o7a pluginDebugger = pluginContext.getPluginDebugger();
        if (pluginDebugger instanceof InterfaceC1465790o8c) {
            interfaceC1465790o8c = (InterfaceC1465790o8c) pluginDebugger;
        } else {
            interfaceC1465790o8c = null;
        }
        this.B = interfaceC1465790o8c;
        this.C = new C1486500og1() { // from class: X.0oPd
            @Override // X.C1486500og1
            public final void LIZ() {
                InterfaceC1476330oPc interfaceC1476330oPc = this.LIZ.A;
                if (interfaceC1476330oPc != null) {
                    interfaceC1476330oPc.updateDialogBackground(false);
                }
                Function1<? super String, Unit> function1 = this.LIZ.f5722m;
                if (function1 != null) {
                    function1.invoke("lynx panel load fail");
                }
                InterfaceC1476330oPc interfaceC1476330oPc2 = this.LIZ.A;
                if (interfaceC1476330oPc2 != null) {
                    interfaceC1476330oPc2.showLoadFail();
                }
                this.LIZ.getClass();
                OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.LIZ.q.getService(OpenPlatformMonitorService.class);
                openPlatformMonitorService.getClass();
                openPlatformMonitorService.LIZ("ttlive_open_platform_resource_load", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 1, null, null).LIZLLL();
            }

            @Override // X.C1486500og1
            public final void LIZIZ(LynxView lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                ((OpenPlatformMonitorService) this.LIZ.q.getService(OpenPlatformMonitorService.class)).LJ();
                C1465310o7q.LJI("on first srceen of root lynx view", "");
                InterfaceC1476330oPc interfaceC1476330oPc = this.LIZ.A;
                if (interfaceC1476330oPc != null && interfaceC1476330oPc.isShowing()) {
                    this.LIZ.LJJI();
                }
            }

            @Override // X.C1486500og1
            public final void LIZLLL(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                InterfaceC1476330oPc interfaceC1476330oPc = this.LIZ.A;
                if (interfaceC1476330oPc != null) {
                    interfaceC1476330oPc.updateDialogBackground(true);
                }
                InterfaceC1476330oPc interfaceC1476330oPc2 = this.LIZ.A;
                if (interfaceC1476330oPc2 != null) {
                    interfaceC1476330oPc2.hideDoubleBallLoading();
                }
                Function0<Unit> function0 = this.LIZ.l;
                if (function0 != null) {
                    function0.invoke();
                }
                this.LIZ.getClass();
                OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.LIZ.q.getService(OpenPlatformMonitorService.class);
                openPlatformMonitorService.getClass();
                openPlatformMonitorService.LIZ("ttlive_open_platform_resource_load", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
            }
        };
        this.D = new LiveMeta.LiveMetaListener() { // from class: X.0oPe
            @Override // com.bytedance.bdp.live.livecontainer.meta.LiveMeta.LiveMetaListener
            public final void onMetaDownloadSuccess(File downloadFile) {
                Intrinsics.checkNotNullParameter(downloadFile, "downloadFile");
            }

            @Override // com.bytedance.bdp.live.livecontainer.meta.LiveMeta.LiveMetaListener
            public final void onMetaInfoSuccess(MetaInfoResult metaInfo) {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            }

            @Override // com.bytedance.bdp.live.livecontainer.meta.LiveMeta.LiveMetaListener
            public final void onMetaPackageAvailable(File availableDir) {
                Intrinsics.checkNotNullParameter(availableDir, "availableDir");
                OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.LIZ.q.getService(OpenPlatformMonitorService.class);
                openPlatformMonitorService.getClass();
                openPlatformMonitorService.LIZ("ttlive_open_platform_resource_download", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
                LynxOpenPlugin lynxOpenPlugin = this.LIZ;
                InterfaceC1465460o85 interfaceC1465460o85 = lynxOpenPlugin.r;
                if (interfaceC1465460o85 != null) {
                    interfaceC1465460o85.LJIIJ(availableDir, lynxOpenPlugin.q.getPluginInfo().LIZIZ);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
            @Override // com.bytedance.bdp.live.livecontainer.meta.LiveMeta.LiveMetaListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onMetaFail(java.lang.String r7, java.lang.String r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "stage"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.Throwable r1 = new java.lang.Throwable
                    r5 = r8
                    if (r5 != 0) goto L72
                    java.lang.String r0 = "unknown error"
                Lc:
                    r1.<init>(r0)
                    java.lang.System.currentTimeMillis()
                    com.bytedance.bdp.live.livecontainer.meta.LiveMeta r1 = com.bytedance.bdp.live.livecontainer.meta.LiveMeta.INSTANCE
                    java.lang.String r0 = r1.getSTAGE_PARSE_PARAMS()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                    r3 = 1
                    if (r0 != 0) goto L70
                    java.lang.String r0 = r1.getSTAGE_FETCH_INFO()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                    if (r0 != 0) goto L70
                    java.lang.String r0 = r1.getSTAGE_DOWNLOAD()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                    if (r0 == 0) goto L64
                    r2 = 2
                L34:
                    com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin r0 = r6.LIZ
                    com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r1 = r0.q
                    java.lang.Class<com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService> r0 = com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService.class
                    X.0oA4 r0 = r1.getService(r0)
                    com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService r0 = (com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService) r0
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                    r0.getClass()
                    java.lang.String r1 = "ttlive_open_platform_resource_download"
                    com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventType r2 = com.bytedance.android.live.core.monitor.LiveTracingMonitor.EventType.BUSSINESS_API_CALL
                    X.0oCs r0 = r0.LIZ(r1, r2, r3, r4, r5)
                    r0.LIZLLL()
                    com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin r0 = r6.LIZ
                    X.0o85 r1 = r0.r
                    if (r1 == 0) goto L63
                    com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r0 = r0.q
                    X.0o6g r0 = r0.getPluginInfo()
                    java.lang.String r0 = r0.LIZIZ
                    r1.LJII(r0, r5, r7)
                L63:
                    return
                L64:
                    java.lang.String r0 = r1.getSTAGE_ACTIVE()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                    if (r0 == 0) goto L70
                    r2 = 3
                    goto L34
                L70:
                    r2 = 1
                    goto L34
                L72:
                    r0 = r5
                    goto Lc
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1476350oPe.onMetaFail(java.lang.String, java.lang.String):void");
            }

            @Override // com.bytedance.bdp.live.livecontainer.meta.LiveMeta.LiveMetaListener
            public final void onMetaDownloadProgress(int i, long j, long j2) {
                LynxOpenPlugin lynxOpenPlugin = this.LIZ;
                InterfaceC1465460o85 interfaceC1465460o85 = lynxOpenPlugin.r;
                if (interfaceC1465460o85 != null) {
                    interfaceC1465460o85.onDownloadProgress(lynxOpenPlugin.q.getPluginInfo().LIZIZ, i);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.InterfaceC1465410o80
    public final void onShow(Map<String, String> map) {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AQl1;
        InterfaceC1476330oPc interfaceC1476330oPc;
        super.onShow(map);
        if (this.f5717t.size() == 0 && (interfaceC1476330oPc = this.A) != null) {
            interfaceC1476330oPc.setTopRightBtnVisibility(0);
        }
        if (this.x && this.f) {
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1616790s4AQl1 = c1462970o44LIZ.ql1()) != null) {
                interfaceC1616790s4AQl1.LIZ(Boolean.FALSE);
            }
        }
    }

    public final void LJJIFFI(String str) {
        PanelType panelType;
        C1465560o8F c1465560o8FLIZJ;
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        if (Intrinsics.areEqual(str, ProfileManager.VERSION) && (c1465560o8FLIZJ = ((BootInfoService) this.q.getService(BootInfoService.class)).LIZJ()) != null && (c1466600o9v = c1465560o8FLIZJ.LIZIZ) != null && (list = c1466600o9v.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C1475170oNk) it.next()).LIZ, "heightPanel")) {
                    panelType = PanelType.PANEL_TYPE_X_SCREEN;
                    break;
                }
            }
            panelType = PanelType.PANEL_TYPE_X_SCREEN_LOW;
        } else {
            panelType = PanelType.PANEL_TYPE_X_SCREEN_LOW;
        }
        Intrinsics.checkNotNullParameter(panelType, "<set-?>");
        InterfaceC1476330oPc interfaceC1476330oPc = this.A;
        if (interfaceC1476330oPc != null) {
            interfaceC1476330oPc.setPanelType(panelType);
        }
    }

    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void dismissLynxView(LynxView lynxView) {
        ViewGroup contentView;
        ViewGroup contentView2;
        if (lynxView != null) {
            InterfaceC1476330oPc interfaceC1476330oPc = this.A;
            if (interfaceC1476330oPc != null) {
                interfaceC1476330oPc.hideDoubleBallLoading();
            }
            Slide slide = new Slide(80);
            InterfaceC1476330oPc interfaceC1476330oPc2 = this.A;
            if (interfaceC1476330oPc2 != null) {
                contentView = interfaceC1476330oPc2.getContentView();
            } else {
                contentView = null;
            }
            TransitionManager.beginDelayedTransition(contentView, slide);
            LJIL(lynxView);
            C1465310o7q.LJI("lynx 子页面 进入后台（dismissLynxView)", "");
            InterfaceC1476330oPc interfaceC1476330oPc3 = this.A;
            if (interfaceC1476330oPc3 != null && (contentView2 = interfaceC1476330oPc3.getContentView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(contentView2, lynxView);
            }
        }
        if (this.f5717t.size() > 0) {
            IOpenLynxComponent iOpenLynxComponentPop = this.f5717t.pop();
            InterfaceC1476480oPr interfaceC1476480oPr = this.e;
            if (interfaceC1476480oPr != null) {
                Intrinsics.checkNotNull(iOpenLynxComponentPop);
                interfaceC1476480oPr.LIZIZ(iOpenLynxComponentPop);
            }
            iOpenLynxComponentPop.release();
            LJIJJLI();
        }
        if (this.f5717t.size() == 0) {
            InterfaceC1476330oPc interfaceC1476330oPc4 = this.A;
            if (interfaceC1476330oPc4 != null) {
                interfaceC1476330oPc4.setTopRightBtnVisibility(0);
            }
            LJJI();
        }
    }

    public static void LJJII(int i, Map map) {
        if (map != null && TypeIntrinsics.isMutableMap(map)) {
            map.put("ERROR_CODE", Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC1465410o80
    public final <T> void sendEvent(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        IOpenLynxComponent iOpenLynxComponent = this.s;
        if (iOpenLynxComponent != null) {
            iOpenLynxComponent.sendJsEvent(name, data);
        }
        Iterator<IOpenLynxComponent> it = this.f5717t.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IOpenLynxComponent next = it.next();
            if (next != null) {
                next.sendJsEvent(name, data);
            }
        }
    }

    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void showLynxView(LynxView lynxView, String str) {
        ViewGroup contentView;
        ViewGroup contentView2;
        if (lynxView != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            Slide slide = new Slide(80);
            InterfaceC1476330oPc interfaceC1476330oPc = this.A;
            if (interfaceC1476330oPc != null) {
                contentView = interfaceC1476330oPc.getContentView();
            } else {
                contentView = null;
            }
            TransitionManager.beginDelayedTransition(contentView, slide);
            InterfaceC1476330oPc interfaceC1476330oPc2 = this.A;
            if (interfaceC1476330oPc2 != null && (contentView2 = interfaceC1476330oPc2.getContentView()) != null) {
                contentView2.addView(lynxView, layoutParams);
            }
        }
        InterfaceC1476330oPc interfaceC1476330oPc3 = this.A;
        if (interfaceC1476330oPc3 != null) {
            interfaceC1476330oPc3.setTopRightBtnVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin$createLynxView$1] */
    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void createLynxView(LynxRoute lynxRoute, final LynxViewCreationListener lynxViewCreationListener) {
        String templateUrl;
        int iLIZ;
        String templateUrl2;
        String templateUrl3;
        C1476660oQ9 value;
        C1464590o6g pluginInfo = this.q.getPluginInfo();
        String templateUrl4 = null;
        Map<String, Object> param = null;
        if (lynxRoute != null && (templateUrl = lynxRoute.getTemplateUrl()) != null && templateUrl.length() != 0) {
            int size = this.f5717t.size() + 1;
            C1476640oQ7 c1476640oQ7 = new SSettingKey<C1476660oQ9>() { // from class: X.0oQ7
                {
                    new C1476660oQ9();
                    new C1476660oQ9();
                }
            };
            if (c1476640oQ7 != null && (value = c1476640oQ7.getValue()) != null) {
                iLIZ = value.LIZ();
            } else {
                iLIZ = 10;
            }
            if (size >= iLIZ) {
                if (lynxRoute != null) {
                    param = lynxRoute.getParam();
                }
                LJJII(BaseOpenMethod.g, param);
                return;
            }
            InterfaceC1476330oPc interfaceC1476330oPc = this.A;
            if (interfaceC1476330oPc != null) {
                interfaceC1476330oPc.showDoubleBallLoading();
            }
            final IOpenLynxComponent iOpenLynxComponentLJIIZILJ = LJIIZILJ(pluginInfo, null, false);
            iOpenLynxComponentLJIIZILJ.LIZIZ(new C1486500og1() { // from class: com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin.createLynxView.1
                @Override // X.C1486500og1
                public final void LIZIZ(LynxView lynxView) {
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    C1465310o7q.LJI("子 lynxview on first screen", "");
                    InterfaceC1476330oPc interfaceC1476330oPc2 = LynxOpenPlugin.this.A;
                    if (interfaceC1476330oPc2 != null && interfaceC1476330oPc2.isShowing()) {
                        LynxOpenPlugin.this.LJIJJLI();
                    }
                }

                @Override // X.C1486500og1
                public final void LIZJ(LynxView lynxView) {
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    ToastUtil.centerToast("跳转失败：资源加载失败！");
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(LynxOpenPlugin.this, 358));
                }

                @Override // X.C1486500og1
                public final void LIZLLL(View lynxView) {
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS149S0400000_30(LynxOpenPlugin.this, lynxView, lynxViewCreationListener, iOpenLynxComponentLJIIZILJ, 0));
                }
            });
            String str = this.u;
            if (str != null && str.length() != 0) {
                if (lynxRoute != null) {
                    templateUrl2 = lynxRoute.getTemplateUrl();
                } else {
                    templateUrl2 = null;
                }
                if (Intrinsics.areEqual(templateUrl2, "introduce")) {
                    Observable.just(1).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, lynxRoute, iOpenLynxComponentLJIIZILJ, 17), 248), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(54), 248));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.u);
                if (lynxRoute != null) {
                    templateUrl3 = lynxRoute.getTemplateUrl();
                } else {
                    templateUrl3 = null;
                }
                sb.append(templateUrl3);
                sb.append("/template.js");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                if (lynxRoute != null) {
                    templateUrl4 = lynxRoute.getTemplateUrl();
                }
                sb2.append(templateUrl4);
                sb2.append("/template.js");
                iOpenLynxComponentLJIIZILJ.loadUrl(StringBuilderCache.release(sb2), strRelease, LJIJ());
                return;
            }
            Observable.just(pluginInfo.LJFF).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS58S1300000_30(this, "跳转失败：资源加载失败！", lynxRoute, iOpenLynxComponentLJIIZILJ, 0), 248), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(53), 248));
        }
    }

    public final IOpenLynxComponent LJIIZILJ(C1464590o6g c1464590o6g, C1476340oPd c1476340oPd, boolean z) {
        String absolutePath;
        IOpenLynxComponent iOpenLynxComponentCreateOpenLynxComponent;
        Object objValueOf;
        int screenWidth = UIUtils.getScreenWidth(this.q.getContext());
        String str = this.u;
        if (str != null && str.length() != 0) {
            iOpenLynxComponentCreateOpenLynxComponent = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).createOpenLynxComponent(this.q.getContext(), screenWidth, LynxThreadStrategy.ALL_ON_UI, (C1486500og1) c1476340oPd, this.u);
        } else {
            IBrowserService iBrowserService = (IBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
            Context context = this.q.getContext();
            LynxThreadStrategy lynxThreadStrategy = LynxThreadStrategy.ALL_ON_UI;
            File file = c1464590o6g.LJFF;
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            iOpenLynxComponentCreateOpenLynxComponent = iBrowserService.createOpenLynxComponent(context, screenWidth, lynxThreadStrategy, (C1486500og1) c1476340oPd, absolutePath);
        }
        InterfaceC1476480oPr interfaceC1476480oPr = this.e;
        if (interfaceC1476480oPr != null) {
            interfaceC1476480oPr.LIZ(iOpenLynxComponentCreateOpenLynxComponent, new C1474650oMu(c1464590o6g.LIZIZ, this.q.getRoomId(), this.q.getContext(), this.d, c1464590o6g.LIZ, c1464590o6g.LIZIZ(this.f)));
        }
        iOpenLynxComponentCreateOpenLynxComponent.LIZJ();
        iOpenLynxComponentCreateOpenLynxComponent.LIZLLL(c1464590o6g.LIZIZ, Constants.APP_ID);
        iOpenLynxComponentCreateOpenLynxComponent.LIZLLL(c1464590o6g.LIZIZ(this.f), "app_name");
        iOpenLynxComponentCreateOpenLynxComponent.LIZLLL(Boolean.valueOf(this.f), "is_anchor");
        C1463530o4y c1463530o4yLJ = c1464590o6g.LJ();
        if (c1463530o4yLJ != null) {
            objValueOf = Integer.valueOf(c1463530o4yLJ.a);
        } else {
            objValueOf = "";
        }
        iOpenLynxComponentCreateOpenLynxComponent.LIZLLL(objValueOf, "game_type");
        iOpenLynxComponentCreateOpenLynxComponent.LIZLLL(Integer.valueOf(C1465180o7d.LIZ(c1464590o6g.LJI)), "mode");
        return iOpenLynxComponentCreateOpenLynxComponent;
    }

    @Override // X.InterfaceC1465410o80
    public final void LJ(Context context, String schema, Map<String, ? extends Object> map, InterfaceC1465460o85 interfaceC1465460o85) {
        String str;
        String str2;
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.r = interfaceC1465460o85;
        if (this.d == LaunchMode.FROM_DEBUG) {
            if (interfaceC1465460o85 != null) {
                interfaceC1465460o85.LJIIJ(new File(""), this.q.getPluginInfo().LIZIZ);
                return;
            }
            return;
        }
        LiveSchemaInfo liveSchemaInfo = LiveSchemaInfo.Companion.parse(schema);
        if (liveSchemaInfo == null) {
            return;
        }
        this.y = System.currentTimeMillis();
        LiveMetaHelper liveMetaHelper = LiveMetaHelper.INSTANCE;
        LiveContainerParams liveContainerParams = new LiveContainerParams();
        liveContainerParams.setContext(this.q.getContext());
        liveContainerParams.getMap().put(liveMetaHelper.getKEY_AID(), String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId()));
        liveContainerParams.getMap().put(liveMetaHelper.getKEY_APP_VERSION(), ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionCode());
        Map<String, Object> map2 = liveContainerParams.getMap();
        String key_meta_basepath = liveMetaHelper.getKEY_META_BASEPATH();
        Context context2 = this.q.getContext();
        Intrinsics.checkNotNullParameter(context2, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2);
        Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
        String absolutePath = FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "opengame").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        map2.put(key_meta_basepath, absolutePath);
        Map<String, Object> map3 = liveContainerParams.getMap();
        String key_target = liveMetaHelper.getKEY_TARGET();
        if (this.f) {
            str = "anchor";
        } else {
            str = "audience";
        }
        map3.put(key_target, str);
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
            str2 = "developer-boe.toutiao.com/api/apps/live_meta";
        } else {
            str2 = "developer.toutiao.com/api/apps/live_meta";
        }
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        liveContainerParams.getMap().put(liveMetaHelper.getKEY_META_BASEURL(), strRelease);
        liveContainerParams.getMap().put(liveMetaHelper.getKEY_META_DECOMPRESS(), Boolean.TRUE);
        Object objLIZ = C02OF.LIZ(this.D);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "wrap(...)");
        liveMetaHelper.useMeta(context, liveSchemaInfo, liveContainerParams, (LiveMeta.LiveMetaListener) objLIZ);
    }
}
