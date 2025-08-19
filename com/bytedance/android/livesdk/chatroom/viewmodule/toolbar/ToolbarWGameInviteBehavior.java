package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1627510sLS;
import X.C183P;
import X.C1888507Lc;
import X.InterfaceC1702506eq;
import X.InterfaceC1944907cq;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvConflictScene;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarWGameInviteBehavior implements C078W {
    public View a;
    public DataCenter b;
    public final CompositeDisposable c = new CompositeDisposable();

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
            OperateMonitor.onClick(view, ToolbarWGameInviteBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.c.clear();
    }

    public static void LIZ(ToolbarWGameInviteBehavior toolbarWGameInviteBehavior, View view) {
        toolbarWGameInviteBehavior.getClass();
        String simpleName = null;
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).requestConflictCheck(KtvConflictScene.SCENE_WGAME)) {
            DataCenter dataCenter = toolbarWGameInviteBehavior.b;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            dataCenter.lambda$put$1("cmd_wgame_anchor_show_invite_dialog", Boolean.TRUE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarWGameInviteBehavior.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.ToolbarWGameInviteBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_ToolbarWGameInviteBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        AnchorInviteViewModel anchorInviteViewModelLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = view;
        this.b = dataCenter;
        UtilityKotlinExtentionsKt.LJIJI(view);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(Integer.valueOf(dataCenter.hashCode()));
        View view2 = null;
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        RoomContext roomContext = (RoomContext) c1627510sLSLJFF;
        if (roomContext == null) {
            return;
        }
        InterfaceC1944907cq interfaceC1944907cq = (InterfaceC1944907cq) ((InterfaceC1702506eq) roomContext.K8.LIZ(roomContext, RoomContext.S9[10])).getValue();
        if (interfaceC1944907cq != null) {
            anchorInviteViewModelLIZ = interfaceC1944907cq.LIZ();
        } else {
            anchorInviteViewModelLIZ = null;
        }
        if ((anchorInviteViewModelLIZ instanceof AnchorInviteViewModel) && anchorInviteViewModelLIZ != null) {
            Disposable disposableSubscribe = anchorInviteViewModelLIZ.f.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 602), 376));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.c.add(disposableSubscribe);
        } else {
            View view3 = this.a;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarView");
            } else {
                view2 = view3;
            }
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
    }
}
