package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.C04YG;
import X.C06RW;
import X.C07HB;
import X.C1792506tM;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PadAndPcPlayLoader extends C06RW {
    public final PadAndPcPlayBehavior h;
    public C07HB i;

    public final RoomContext LJFF() {
        return C04YG.LIZLLL(RoomContext.R9, this.a.LIZ, 0L, 2);
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onUnLoad() {
        super.onUnLoad();
        C07HB c07hb = this.i;
        if (c07hb != null) {
            c07hb.release();
        }
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final boolean LIZIZ() {
        if (PadConfigUtils.LIZ() || DataCenterExtensionsKt.isAnchor(this.a.LIZ, false)) {
            return false;
        }
        return true;
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void LIZLLL() {
        if (!LivePadAndPcPlayUtil.LJII()) {
            DataCenter dataCenter = this.a.LIZ;
            if (LivePadAndPcPlayUtil.LJI(this.b) && LivePadAndPcPlayUtil.LJIIIIZZ(this.b) && !this.e && dataCenter != null) {
                LivePadPcLogger.LIZ("livesdk_screen_share_button_show", this.b, AFLambdaS355S0000000_3.get$arr$(399));
                LivePadPcLogger.LIZJ("continued_broadcast_button_show", this.b, AFLambdaS355S0000000_3.get$arr$(400));
                return;
            }
            return;
        }
        DataCenter dataCenter2 = this.a.LIZ;
        if ((!LivePadAndPcPlayUtil.LJI(this.b) && !LivePadAndPcPlayUtil.LJIIIIZZ(this.b)) || dataCenter2 == null) {
            return;
        }
        LivePadPcLogger.LIZ("livesdk_screen_share_button_show", this.b, AFLambdaS355S0000000_3.get$arr$(401));
        LivePadPcLogger.LIZJ("continued_broadcast_button_show", this.b, AFLambdaS355S0000000_3.get$arr$(402));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    @Override // X.C06RW, X.InterfaceC1791606tD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad() {
        /*
            r5 = this;
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.LJFF()
            if (r0 == 0) goto L86
            X.06ep r3 = r0.lm1()
            if (r3 == 0) goto L86
            java.lang.Object r0 = r3.getValue()
            if (r0 != 0) goto L28
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.LJFF()
            if (r0 == 0) goto L28
            X.06ep r2 = r0.lm1()
            if (r2 == 0) goto L28
            kotlin.jvm.internal.ALambdaS878S0100000_47 r1 = new kotlin.jvm.internal.ALambdaS878S0100000_47
            r0 = 13
            r1.<init>(r5, r0)
            r2.LIZJ(r1)
        L28:
            java.lang.Object r1 = r3.getValue()
            boolean r0 = r1 instanceof X.C07HB
            if (r0 == 0) goto L86
            X.07HB r1 = (X.C07HB) r1
        L32:
            r5.i = r1
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior r0 = r5.h
            kotlin.Lazy r0 = r0.d
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livehostapi.business.IHostMultiDeviceResume r0 = (com.bytedance.android.livehostapi.business.IHostMultiDeviceResume) r0
            if (r0 == 0) goto L88
            boolean r1 = r0.hostIconEnable()
            r0 = 1
            if (r1 != r0) goto L88
            X.06RT r2 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.PAD_AND_PC_PLAY
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior r0 = r5.h
            r2.LIZJ(r0, r1)
            boolean r0 = com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil.LJII()
            if (r0 == 0) goto L63
            X.06RT r2 = X.C1673506aA.LIZLLL()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.PAD_AND_PC_PLAY
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior r0 = r5.h
            r2.LIZJ(r0, r1)
        L63:
            X.06En r0 = X.C1616606En.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L85
            X.06RT r4 = X.C1673506aA.LIZLLL()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r3 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.PAD_AND_PC_PLAY_LANDSCAPE
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior r2 = new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior
            com.bytedance.android.livesdk.chatroom.RoomContext r1 = r5.LJFF()
            java.lang.String r0 = "landscape_control"
            r2.<init>(r1, r0)
            r4.LIZJ(r2, r3)
        L85:
            return
        L86:
            r1 = 0
            goto L32
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.PadAndPcPlayLoader.onLoad():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010b  */
    @Override // X.InterfaceC1791606tD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.InterfaceC1792606tN> LJ() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.PadAndPcPlayLoader.LJ():java.util.List");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAndPcPlayLoader(C1792506tM env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.h = new PadAndPcPlayBehavior(LJFF(), null);
    }
}
