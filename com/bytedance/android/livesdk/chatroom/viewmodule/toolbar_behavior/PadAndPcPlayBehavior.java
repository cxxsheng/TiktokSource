package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C07HB;
import X.C1627510sLS;
import X.C1888507Lc;
import X.InterfaceC1702406ep;
import android.view.View;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes34.dex */
public final class PadAndPcPlayBehavior implements C078W {
    public final RoomContext a;
    public DataCenter b;
    public C07HB c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(222));
    public final String e;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, PadAndPcPlayBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public PadAndPcPlayBehavior(RoomContext roomContext, String str) {
        this.a = roomContext;
        this.e = str;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Object obj;
        InterfaceC1702406ep<C1627510sLS> interfaceC1702406epLm1;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = dataCenter;
        RoomContext roomContext = this.a;
        C07HB c07hb = null;
        if (roomContext != null && (interfaceC1702406epLm1 = roomContext.lm1()) != null) {
            obj = (C1627510sLS) interfaceC1702406epLm1.getValue();
        } else {
            obj = null;
        }
        if (obj instanceof C07HB) {
            c07hb = (C07HB) obj;
        }
        this.c = c07hb;
        if (Intrinsics.areEqual(this.e, "landscape_control")) {
            LivePadPcLogger.LIZIZ("continued_broadcast_button_show", dataCenter, this.e, AFLambdaS355S0000000_3.get$arr$(415));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior r35, android.view.View r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior.LIZ(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.PadAndPcPlayBehavior, android.view.View):void");
    }
}
