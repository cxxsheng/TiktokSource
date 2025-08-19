package com.bytedance.android.live.broadcastgame.openplatform.behavior;

import X.AbstractC1128204Mr;
import X.C1428370nAG;
import X.C1461020o0v;
import X.C1462100o2f;
import X.C1462970o44;
import X.C1463530o4y;
import X.C1888507Lc;
import X.C1929407aL;
import X.InterfaceC1162304Zu;
import X.InterfaceC1425010n4q;
import X.InterfaceC1462190o2o;
import android.view.View;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackType;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformFeatureIconBehavior implements InterfaceC1425010n4q {
    public final /* synthetic */ C1428370nAG a;
    public C1463530o4y b;
    public final InterfaceC1462190o2o c;
    public String d;
    public Integer e;
    public String f;
    public C1462100o2f g;
    public final String h;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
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

    @Override // X.InterfaceC1425010n4q
    public final void m7(C1463530o4y interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        this.b = interactItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, OpenPlatformFeatureIconBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(C1463530o4y c1463530o4y) {
        C1462100o2f c1462100o2f;
        boolean z;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1461020o0v c1461020o0v = InteractID.Companion;
        int i = c1463530o4y.a;
        c1461020o0v.getClass();
        if (C1461020o0v.LIZ(C1461020o0v.LIZIZ(i)) && (c1462100o2f = this.g) != null) {
            String value = c1462100o2f.LIZ.getValue();
            if (c1462100o2f.LIZ == OpenFeatureIconCallbackFrom.TAB_LIST) {
                value = "game_tab";
            }
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c1463530o4y.k = value;
            if (c1462100o2f.LIZIZ != OpenFeatureIconCallbackType.START_BUTTON && c1462100o2f.LIZ != OpenFeatureIconCallbackFrom.RECENT_USE) {
                z = false;
            } else {
                z = true;
            }
            c1463530o4y.l = z;
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ.f3372O.LIZ(c1462970o44LIZ, C1462970o44.Q[26])) != null) {
                interfaceC1162304Zu.setValue(value);
            }
        }
    }

    public OpenPlatformFeatureIconBehavior(C1463530o4y interactItem, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        this.a = new C1428370nAG();
        this.b = interactItem;
        this.c = interfaceC1462190o2o;
        this.d = null;
        this.e = null;
        this.f = "";
        this.h = "open_ability_closeTipDialog";
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.bytedance.android.live.broadcastgame.openplatform.behavior.OpenPlatformFeatureIconBehavior r14, final android.view.View r15) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.openplatform.behavior.OpenPlatformFeatureIconBehavior.LIZ(com.bytedance.android.live.broadcastgame.openplatform.behavior.OpenPlatformFeatureIconBehavior, android.view.View):void");
    }
}
