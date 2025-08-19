package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.C06R5;
import X.C06RW;
import X.C078W;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1792506tM;
import X.C18485075s;
import X.C282300AvB;
import X.C945080aal;
import X.InterfaceC1485280oe3;
import X.InterfaceC1792606tN;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.api.IUserHonor;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.depend.SwitchAccountSource;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SwitchAccountLoader extends C06RW {
    public final C06R5 h;
    public final CompositeDisposable i;
    public boolean j;

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(ToolbarButton.SWITCH_ACCOUNT);
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final boolean LIZIZ() {
        return !DataCenterExtensionsKt.isAnchor(this.b, false);
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onUnLoad() {
        super.onUnLoad();
        this.j = false;
        this.i.clear();
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        int level;
        Observable<IUser> observableObserveCurrentUser;
        Observable observableTake;
        Disposable disposableSubscribe;
        IUser currentUser;
        IUserHonor userHonor;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null) {
            interfaceC1485280oe3User = iUserService.user();
            if (interfaceC1485280oe3User != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && (userHonor = currentUser.getUserHonor()) != null) {
                level = userHonor.getLevel();
            }
            LJFF(level);
            if (interfaceC1485280oe3User == null && (observableObserveCurrentUser = interfaceC1485280oe3User.observeCurrentUser()) != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableObserveCurrentUser.compose(new C945080aal());
                if (observableCompose != 0 && (observableTake = observableCompose.take(1L)) != null && (disposableSubscribe = observableTake.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 629), 389), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(405), 389))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.i);
                    return;
                }
                return;
            }
        }
        interfaceC1485280oe3User = null;
        level = 0;
        LJFF(level);
        if (interfaceC1485280oe3User == null) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.06R5] */
    public SwitchAccountLoader(C1792506tM env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.h = new C078W() { // from class: X.06R5
            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C06R5.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
            }

            @Override // X.C078W
            public final void j0(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            public static void LIZ(C06R5 c06r5, View view) {
                String simpleName;
                c06r5.getClass();
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && iInteractService.isAudienceLinkEngineOn()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b076);
                } else {
                    C282310AvC c282310AvC = C282300AvB.LIZIZ;
                    C282300AvB.LIZIZ(SwitchAccountSource.SOURCE_MORE_PANEL);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c06r5.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarSwitchAccountBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarSwitchAccountBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.i = new CompositeDisposable();
    }

    public final void LJFF(int i) {
        Observable<C18485075s> observableRegisterJsEventSubscriber;
        Disposable disposableSubscribe;
        if (!this.j && C282300AvB.LIZ(i)) {
            C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.SWITCH_ACCOUNT);
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBaseBrowserService != null && (observableRegisterJsEventSubscriber = iBaseBrowserService.registerJsEventSubscriber("live.open_switch_account_page")) != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableRegisterJsEventSubscriber.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 628), 389))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.i);
                }
            }
            this.j = true;
        }
    }
}
