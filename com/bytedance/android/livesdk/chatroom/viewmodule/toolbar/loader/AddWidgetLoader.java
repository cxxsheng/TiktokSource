package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.C04WM;
import X.C04WQ;
import X.C04YG;
import X.C06RW;
import X.C1673506aA;
import X.C1792506tM;
import X.C18589079s;
import X.C282040Aul;
import X.InterfaceC1792606tN;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.AddWidgetBehavior;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AddWidgetLoader extends C06RW {
    public final AddWidgetBehavior h;

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onUnLoad() {
        super.onUnLoad();
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        return CollectionsKt__CollectionsKt.arrayListOf(ToolbarButton.LIVE_WIDGET);
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.LIVE_WIDGET);
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final boolean LIZIZ() {
        C1792506tM c1792506tM;
        DataCenter dataCenter;
        Room room;
        RoomAuthStatus roomAuthStatus;
        if (!C04WQ.LIZJ || (c1792506tM = this.a) == null || (dataCenter = c1792506tM.LIZ) == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableRoomWidget() || !C18589079s.LIZ.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void LIZLLL() {
        Room room;
        if (C04WM.LIZ.getValue().LIZIZ()) {
            return;
        }
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        C282040Aul.LIZ("livesdk_live_widget_show", room, AFLambdaS358S0000000_6.get$arr$(197));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddWidgetLoader(C1792506tM env) {
        DataCenter dataCenter;
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        C04YG c04yg = RoomContext.R9;
        C1792506tM c1792506tM = this.a;
        if (c1792506tM != null) {
            dataCenter = c1792506tM.LIZ;
        } else {
            dataCenter = null;
        }
        C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        this.h = new AddWidgetBehavior();
    }
}
