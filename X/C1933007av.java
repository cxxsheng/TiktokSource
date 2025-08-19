package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.revenue.toolbar.RevRedDot;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1933007av implements C078W, ILivePreviewBusinessInject {
    public final InterfaceC1933107aw a;

    @Override // X.C078W
    public final void KC(C1888507Lc toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
    }

    @Override // X.C078W
    public final void ry(ToolbarButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
    }

    @Override // X.C078W
    public final void setAlpha(float f) {
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        return this.a.showRedDot();
    }

    @Override // X.C078W
    public final RedDot q() {
        RevRedDot revRedDotQ = this.a.q();
        if (revRedDotQ != null) {
            int i = C1933607b1.LIZ[revRedDotQ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return C1770006pj.LJI;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return C1770006pj.LJIILIIL;
            }
            return C1770006pj.LJIIL;
        }
        return null;
    }

    public C1933007av(InterfaceC1933107aw original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.a = original;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return this.a.LJIILLIIL(bridge);
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.a.LJIIJJI(new C1644060sm9(button.LIZJ, button.LIZLLL, button.LJIIJJI.LIZIZ));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1933007av.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        AbstractC1934607bB c1933907b4;
        Intrinsics.checkNotNullParameter(command, "command");
        InterfaceC1933107aw interfaceC1933107aw = this.a;
        if (command instanceof IconBubbleCommand) {
            IconBubbleCommand iconBubbleCommand = (IconBubbleCommand) command;
            c1933907b4 = new C1933507b0(iconBubbleCommand.LIZ, iconBubbleCommand.LIZIZ, iconBubbleCommand.LIZJ, iconBubbleCommand.LIZLLL, iconBubbleCommand.LJ, iconBubbleCommand.LJFF, iconBubbleCommand.LJI, iconBubbleCommand.LJII, iconBubbleCommand.LJIIIIZZ, iconBubbleCommand.LJIIIZ, null, iconBubbleCommand.getTitle(), iconBubbleCommand.getIcon(), iconBubbleCommand.getLandingIcon(), 1024);
        } else if (command instanceof C1933207ax) {
            c1933907b4 = new C1933707b2(((C1933207ax) command).LIZ);
        } else if (command instanceof C07BA) {
            C07BA c07ba = (C07BA) command;
            boolean z = false;
            if (c07ba.LIZ) {
                z = true;
            }
            c1933907b4 = new C1933807b3(z, c07ba.LIZIZ);
        } else {
            if (command instanceof C1933307ay) {
                c1933907b4 = C1934207b7.LIZ;
            } else if (command instanceof C1934007b5) {
                c1933907b4 = C1934307b8.LIZ;
            } else if (command instanceof C078Z) {
                c1933907b4 = new C1933907b4(((C078Z) command).LIZ);
            } else if (!(command instanceof C079E)) {
                return;
            } else {
                c1933907b4 = C1934107b6.LIZ;
            }
            if (c1933907b4 == null) {
                return;
            }
        }
        interfaceC1933107aw.LIZIZ(c1933907b4);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a.LLLLLLIL(view, dataCenter);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a.j0(view, dataCenter);
    }

    public static void LIZ(C1933007av c1933007av, View view) {
        c1933007av.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        c1933007av.a.onClick(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1933007av.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.to.RevToolbarBehaviorAdapter", "com_bytedance_android_livesdk_revenue_toolbar_RevToolbarBehaviorAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
