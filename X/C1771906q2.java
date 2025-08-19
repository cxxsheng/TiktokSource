package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06q2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1771906q2 implements C078W, C07CX {
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final InterfaceC1772006q3 e;
    public final C078V f;
    public ExtendedToolbarButton g;
    public DataCenter h;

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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    @Override // X.C07CX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onShow() {
        /*
            r6 = this;
            X.06q3 r0 = r6.e
            if (r0 == 0) goto L7
            r0.onShow()
        L7:
            long r3 = r6.a
            com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage$ELEM_TYPE r0 = com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage.ELEM_TYPE.PREDICTOR
            long r1 = r0.type
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L78
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r6.h
            if (r2 == 0) goto L78
            java.lang.String r1 = "data_room"
            r0 = 0
            java.lang.Object r2 = r2.get(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r2
            if (r2 == 0) goto L78
            com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
            r0 = 4
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            java.lang.String r1 = "anchor_id"
            java.lang.String r0 = r2.getOwnerUserIdString()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4 = 0
            r5[r4] = r0
            long r0 = r2.getRoomId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 1
            r5[r0] = r1
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "more"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r5[r0] = r1
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r6.h
            if (r2 == 0) goto L79
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.String r0 = "data_is_portrait"
            java.lang.Object r0 = r2.get(r0, r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L79
            java.lang.String r1 = "0"
        L64:
            java.lang.String r0 = "liveroom_orientation"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r5[r0] = r1
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "livesdk_user_prediction_main_entrance_show"
            r3.sendLog(r0, r2, r1)
        L78:
            return
        L79:
            java.lang.String r1 = "1"
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1771906q2.onShow():void");
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        InterfaceC1772006q3 interfaceC1772006q3 = this.e;
        if (interfaceC1772006q3 != null) {
            interfaceC1772006q3.qd(command);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1771906q2.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.h = dataCenter;
        InterfaceC1772006q3 interfaceC1772006q3 = this.e;
        if (interfaceC1772006q3 != null) {
            interfaceC1772006q3.LLLLLLIL(view, dataCenter);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        InterfaceC1772006q3 interfaceC1772006q3 = this.e;
        if (interfaceC1772006q3 != null) {
            interfaceC1772006q3.j0(view, dataCenter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1771906q2 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1771906q2.LIZ(X.06q2, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1771906q2(long r6, android.content.Context r8, boolean r9, long r10, long r12, java.lang.String r14) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "elemName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r5.<init>()
            r5.a = r6
            r5.b = r10
            r5.c = r12
            r5.d = r14
            r3 = 0
            if (r9 == 0) goto L50
            X.06RT r4 = X.C1673506aA.LIZJ()
            boolean r0 = r4 instanceof X.C078V
            if (r0 == 0) goto L59
        L20:
            r5.f = r4
            com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage$ELEM_TYPE r0 = com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage.ELEM_TYPE.OPEN_GAME
            long r1 = r0.type
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 != 0) goto L40
            if (r4 == 0) goto L4e
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.OPEN_PLATFORM_LYNX_GAME
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = r0.extended()
            X.078W r1 = r4.LJIIL(r0)
        L36:
            boolean r0 = r1 instanceof X.InterfaceC1772006q3
            if (r0 == 0) goto L3d
            r3 = r1
            X.06q3 r3 = (X.InterfaceC1772006q3) r3
        L3d:
            r5.e = r3
            return
        L40:
            com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage$ELEM_TYPE r0 = com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage.ELEM_TYPE.PREDICTOR
            long r1 = r0.type
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 != 0) goto L4e
            com.bytedance.android.livesdk.gameguess.toolbar.ToolbarPredictorTempAreaBehavior r1 = new com.bytedance.android.livesdk.gameguess.toolbar.ToolbarPredictorTempAreaBehavior
            r1.<init>()
            goto L36
        L4e:
            r1 = r3
            goto L36
        L50:
            X.06RT r4 = X.C1673506aA.LIZLLL()
            boolean r0 = r4 instanceof X.C078V
            if (r0 == 0) goto L59
            goto L20
        L59:
            r4 = r3
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1771906q2.<init>(long, android.content.Context, boolean, long, long, java.lang.String):void");
    }
}
