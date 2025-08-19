package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.BaseViewService;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334330kia extends BulletContainerView implements InterfaceC1302690jtY {
    public BulletContext a;
    public Uri b;
    public final AtomicBoolean c;
    public String d;
    public View e;
    public InterfaceC515701su f;
    public final TransmitHandler g;

    @Override // X.InterfaceC1302690jtY
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1302690jtY
    public String getDynamicViewTag() {
        return this.d;
    }

    public final InterfaceC515701su getTabActionResponder() {
        return this.f;
    }

    @Override // X.InterfaceC1302690jtY
    public Uri getTabUri() {
        Uri uri = this.b;
        if (uri == null) {
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        return uri;
    }

    @Override // X.InterfaceC1302690jtY
    public final void LJI() {
        if (!this.c.compareAndSet(false, true)) {
            return;
        }
        loadUri(getTabUri(), null, this.a, null, new IBulletLifeCycle.Base() { // from class: X.0kib
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                final C1334330kia c1334330kia = this.a;
                c1334330kia.g.post(new Runnable() { // from class: X.01sz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC515701su tabActionResponder = c1334330kia.getTabActionResponder();
                        if (tabActionResponder == null) {
                            return;
                        }
                        C1334330kia c1334330kia2 = c1334330kia;
                        c1334330kia2.LLILZIL(tabActionResponder.D2(c1334330kia2));
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC1302690jtY
    public final void destroy() {
        this.a = null;
        this.b = null;
        this.f = null;
        this.d = "";
        this.c.set(false);
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        release();
    }

    public final void setTabActionResponder(InterfaceC515701su interfaceC515701su) {
        this.f = interfaceC515701su;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1334330kia(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new AtomicBoolean(false);
        this.d = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BulletTabRenderView_<init>_mainHandler");
        this.g = transmitHandler;
    }

    @Override // X.InterfaceC1302690jtY
    public final void LLILZIL(boolean z) {
        String str;
        if (z) {
            str = "appear";
        } else {
            str = "disappear";
        }
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            kitView.sendEvent("lmt_page_show_status_change", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lmt_page_show_status", str))));
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mul.v.bul25", "com_ss_android_ugc_aweme_multitab_view_BulletTabRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        this.e = viewRealView;
        super.onKitViewCreate(uri, iKitViewService);
    }

    @Override // X.InterfaceC1302690jtY
    public final void sendEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            kitView.sendEvent(eventName, params);
        }
    }

    public final void LJJ(C517401tB tabItem, Map<String, ? extends Object> map, InterfaceC515701su interfaceC515701su) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        this.f = interfaceC515701su;
        String strLIZLLL = tabItem.LIZLLL();
        if (strLIZLLL != null) {
            this.d = strLIZLLL;
        }
        try {
            String strLIZJ = tabItem.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            objCreateFailure = Uri.parse(strLIZJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.v.bul25", "in", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        this.b = (Uri) objCreateFailure;
        BulletContext orCreateContext = BulletContextManager.Companion.getInstance().getOrCreateContext("default_bid", getTabUri(), null, false, null);
        BulletContainerContext containerContext = orCreateContext.getContainerContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> globalProps = orCreateContext.getContainerContext().getGlobalProps();
        if (globalProps != null && (!globalProps.isEmpty())) {
            linkedHashMap.putAll(globalProps);
        }
        linkedHashMap.putAll(map);
        containerContext.setGlobalProps(linkedHashMap);
        orCreateContext.getContainerContext().LJIIL = new BaseViewService() { // from class: X.0kip
            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final ILoadingView createLoadingView(Context context, String type) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(type, "type");
                return new C05O7(context, null, 0);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final IErrorView createErrorView(final Context context, String type) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(type, "type");
                final DmtStatusView dmtStatusView = new DmtStatusView(context);
                final DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
                builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                if (TiktokSkinHelper.isNightMode()) {
                    dmtStatusView.setForceDarkTheme(Boolean.TRUE);
                    dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
                } else {
                    dmtStatusView.setForceLightTheme(Boolean.TRUE);
                    dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060005));
                }
                return new IErrorView() { // from class: X.08mI
                    @Override // com.bytedance.ies.bullet.service.base.IErrorView
                    public final void hide() {
                        IErrorView.DefaultImpls.hide(this);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.IErrorView
                    public final void show() {
                        IErrorView.DefaultImpls.show(this);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.IErrorView
                    public final View getView(Function0<Unit> function0, Function0<Unit> function02) {
                        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
                        builder.title(R.string.__res_0x7f115408);
                        builder.desc(R.string.__res_0x7f115407);
                        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtDefaultView, new ACListenerS40S0100000_2(function02, 6));
                        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                        dmtDefaultView.setVisibility(0);
                        return dmtStatusView;
                    }
                };
            }
        };
        this.a = orCreateContext;
    }
}
