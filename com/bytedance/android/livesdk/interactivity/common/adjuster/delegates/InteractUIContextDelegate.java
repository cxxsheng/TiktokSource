package com.bytedance.android.livesdk.interactivity.common.adjuster.delegates;

import X.C1621630sBy;
import X.C1640606Nt;
import X.C1808606vx;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1563005xR;
import X.InterfaceC1591810rPs;
import X.InterfaceC1593430rSU;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractUIContextDelegate implements InterfaceC1593430rSU {
    public final InterfaceC1591810rPs a;
    public final DataCenter b;
    public final Lazy c;

    @Override // X.InterfaceC1593430rSU
    public final boolean isPortraitView() {
        Boolean boolLJJJJZI = this.a.LJJJJZI();
        if (boolLJJJJZI != null) {
            return boolLJJJJZI.booleanValue();
        }
        return true;
    }

    @Override // X.InterfaceC1593430rSU
    public final int YP() {
        Object obj = this.b.get("cast_game_panel_height_change", (String) 0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    @Override // X.InterfaceC1593430rSU
    public final int getVideoBottom() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        C1640606Nt c1640606Nt = (C1640606Nt) this.c.getValue();
        if (c1640606Nt != null && (interfaceC1162204ZtAl1 = c1640606Nt.al1()) != null) {
            return interfaceC1162204ZtAl1.getValue().intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1593430rSU
    public final boolean isAudioLiveMode() {
        Object obj = null;
        Object obj2 = this.b.get("data_live_mode", (String) null);
        if (obj2 instanceof LiveMode) {
            obj = obj2;
        }
        if (obj == LiveMode.AUDIO) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1563005xR
    public final boolean isBannerContainerVisible() {
        InterfaceC1162704Zy<InterfaceC1563005xR> interfaceC1162704ZyZk1;
        InterfaceC1563005xR value;
        C1640606Nt c1640606Nt = (C1640606Nt) this.c.getValue();
        if (c1640606Nt != null && (interfaceC1162704ZyZk1 = c1640606Nt.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            return value.isBannerContainerVisible();
        }
        return false;
    }

    @Override // X.InterfaceC1593430rSU
    public final int qM() {
        Integer num;
        Object obj = null;
        LinkCrossRoomEvent linkCrossRoomEvent = (LinkCrossRoomEvent) this.b.get("cmd_pk_state_change", (String) null);
        if (linkCrossRoomEvent != null) {
            obj = linkCrossRoomEvent.LIZIZ;
        }
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1593430rSU
    public final InterfaceC1162204Zt<Integer> sM() {
        C1640606Nt c1640606Nt = (C1640606Nt) this.c.getValue();
        if (c1640606Nt != null) {
            return c1640606Nt.al1();
        }
        return null;
    }

    @Override // X.InterfaceC1593430rSU
    public final boolean isAudioRoomOverLap() {
        if (C1621630sBy.LIZJ(308.0f) + C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(Boolean.valueOf(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false)))) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d32) <= getInteractLayerHeight()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1563005xR
    public final int getInteractLayerHeight() {
        int iLJIL;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1162704Zy<InterfaceC1563005xR> interfaceC1162704ZyZk1;
        InterfaceC1563005xR value2;
        C1640606Nt c1640606Nt = (C1640606Nt) this.c.getValue();
        if (c1640606Nt != null && (interfaceC1162704ZyZk1 = c1640606Nt.Zk1()) != null && (value2 = interfaceC1162704ZyZk1.getValue()) != null) {
            iLJIL = value2.getInteractLayerHeight();
        } else {
            iLJIL = C1621630sBy.LJIL();
        }
        int iIntValue = 0;
        String idStr = null;
        if (DataCenterMiddlewareExKt.isMiddlewarePortrait(this.b, true)) {
            Object obj = this.b.get("data_feedback_bottombar_height", (String) 0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            iIntValue = ((Number) obj).intValue();
        }
        int i = iLJIL - iIntValue;
        if (iIntValue > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[roomId:");
            InterfaceC1591810rPs interfaceC1591810rPs = this.a;
            if (interfaceC1591810rPs != null && (room = interfaceC1591810rPs.getRoom()) != null && (value = room.getValue()) != null) {
                idStr = value.getIdStr();
            }
            sb.append(idStr);
            sb.append("]the feedback bottombar height is ");
            sb.append(iIntValue);
            ALogger.i("feedbackInteractHeight", StringBuilderCache.release(sb));
        }
        if (i <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("change interact height fail.the interactHeight is ");
            sb2.append(iLJIL);
            sb2.append("\tthe feedbackBottomBarHeight is ");
            sb2.append(iIntValue);
            ALogger.e("feedbackInteractHeight", StringBuilderCache.release(sb2));
            return iLJIL;
        }
        return i;
    }

    public InteractUIContextDelegate(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = roomContext;
        this.b = dataCenter;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 350));
    }
}
