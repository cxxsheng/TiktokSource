package X;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06OO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06OO implements ILandscapeSpiltManager {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final FrameLayout LIZLLL;
    public final FrameLayout LJ;
    public final FrameLayout LJFF;
    public final View LJI;
    public final PropertyOwner<ILandscapeSpiltManager.State> LJII;
    public final PropertyOwner LJIIIIZZ;
    public final View LJIIIZ;
    public final View LJIIJ;

    @Override // com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager
    public final PropertyOwner getState() {
        return this.LJIIIIZZ;
    }

    public static boolean LIZ() {
        DataCenter value;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        InterfaceC1702406ep<DataCenter> interfaceC1702406epZl1;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702406epZl1 = roomContextLIZLLL2.zl1()) != null) {
            value = interfaceC1702406epZl1.getValue();
        } else {
            value = null;
        }
        if (VrUtils.LJIILLIIL(value, true) && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value2 = room.getValue()) != null && value2.isMediaRoom()) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        InterfaceC1162704Zy<ILandscapeSpiltManager> interfaceC1162704ZyLo1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyLo1 = roomContextLIZLLL.lo1()) != null) {
            interfaceC1162704ZyLo1.setValue(this);
        }
        this.LIZLLL.addView(this.LIZ, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = this.LIZLLL;
        View view = this.LIZJ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c5f), -1);
        layoutParams.gravity = 5;
        frameLayout.addView(view, layoutParams);
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setFitsSystemWindows(false);
        }
    }

    public final void LIZLLL(int i) {
        UIUtils.updateLayoutMargin(this.LIZ, -3, -3, i, -3);
    }

    public final void LIZIZ(ILandscapeSpiltManager.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJII.LIZJ(state);
    }

    public static void LJ(boolean z) {
        if (z) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_pannel_show", new HashMap(), new C274780Aj3(), IRoom.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C06OO(android.view.View r10) {
        /*
            r9 = this;
            java.lang.String r0 = "interactionRootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9.<init>()
            r9.LIZ = r10
            android.content.Context r0 = r10.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131574230(0x7f0d3dd6, float:1.8774222E38)
            r5 = 0
            android.view.View r3 = r1.inflate(r0, r5)
            java.lang.String r4 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r9.LIZIZ = r3
            android.content.Context r0 = r10.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131574229(0x7f0d3dd5, float:1.877422E38)
            android.view.View r2 = r1.inflate(r0, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r9.LIZJ = r2
            r0 = 2131403190(0x7f0aa1b6, float:1.8427311E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r9.LIZLLL = r0
            r0 = 2131403188(0x7f0aa1b4, float:1.8427307E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r9.LJ = r0
            r0 = 2131403185(0x7f0aa1b1, float:1.8427301E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r9.LJFF = r0
            r0 = 2131403187(0x7f0aa1b3, float:1.8427305E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r9.LJI = r0
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r1 = new com.bytedance.android.live.core.arch.mvvm.PropertyOwner
            com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager$State r0 = com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager.State.HIDE
            r1.<init>(r0)
            r9.LJII = r1
            r9.LJIIIIZZ = r1
            r0 = 2131387871(0x7f0a65df, float:1.839624E38)
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            r1 = 0
            r6 = 3
            r7 = 2131260177(0x7f087311, float:1.8137247E38)
            r4 = 0
            if (r8 == 0) goto Lfd
            X.06Bi r0 = X.C1756906nc.LJIILL()
            if (r0 == 0) goto L9c
            r0.LJIILIIL()
            r8.setBackgroundResource(r7)
        L9c:
            boolean r0 = LIZ()
            if (r0 == 0) goto Lfa
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r0, r5, r1, r6)
            if (r0 == 0) goto Lb3
            X.04Zy r0 = r0.yl1()
            if (r0 == 0) goto Lb3
            r0.getValue()
        Lb3:
            boolean r0 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LJIILL()
            if (r0 != 0) goto Lfa
            r0 = 0
        Lba:
            r8.setVisibility(r0)
        Lbd:
            r9.LJIIIZ = r8
            r0 = 2131387869(0x7f0a65dd, float:1.8396237E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r3 == 0) goto Lf7
            X.06Bi r0 = X.C1756906nc.LJIILL()
            if (r0 == 0) goto Ld4
            r0.LJIILIIL()
            r3.setBackgroundResource(r7)
        Ld4:
            boolean r0 = LIZ()
            if (r0 == 0) goto Lf1
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r0, r5, r1, r6)
            if (r0 == 0) goto Leb
            X.04Zy r0 = r0.yl1()
            if (r0 == 0) goto Leb
            r0.getValue()
        Leb:
            boolean r0 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LJIILL()
            if (r0 == 0) goto Lf3
        Lf1:
            r4 = 8
        Lf3:
            r3.setVisibility(r4)
            r5 = r3
        Lf7:
            r9.LJIIJ = r5
            return
        Lfa:
            r0 = 8
            goto Lba
        Lfd:
            r8 = r5
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06OO.<init>(android.view.View):void");
    }

    public final void LIZJ(int i, int i2) {
        UIUtils.updateLayoutMargin(this.LIZ, i, -3, i2, -3);
    }
}
