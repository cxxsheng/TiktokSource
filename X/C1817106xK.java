package X;

import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1817106xK extends C06RW {
    public final ArrayList<InterfaceC1817606xP> h;
    public C1806206vZ i;

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        this.h.add(new InterfaceC1817606xP() { // from class: X.06xO
            @Override // X.InterfaceC1817606xP
            public final boolean LIZIZ(InterfaceC1792606tN button) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (button == ToolbarButton.VS_MESSAGE_BOARD) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1817606xP
            public final C1673606aB LIZ(InterfaceC1792606tN button) {
                Intrinsics.checkNotNullParameter(button, "button");
                C1673706aC c1673706aC = ExtendedToolbarButton.g;
                ToolbarButton toolbarButton = ToolbarButton.VS_MESSAGE_BOARD;
                c1673706aC.getClass();
                C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                c1673606aBLIZ.f = 1;
                return c1673606aBLIZ;
            }
        });
        if (!C1792306tK.LIZ.getValue().booleanValue()) {
            this.h.add(new InterfaceC1817606xP() { // from class: X.06xN
                @Override // X.InterfaceC1817606xP
                public final boolean LIZIZ(InterfaceC1792606tN button) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    if (button == ToolbarButton.VS_ACTIVITY_ONE) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1817606xP
                public final C1673606aB LIZ(InterfaceC1792606tN button) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    C1673706aC c1673706aC = ExtendedToolbarButton.g;
                    ToolbarButton toolbarButton = ToolbarButton.VS_ACTIVITY_ONE;
                    c1673706aC.getClass();
                    C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                    c1673606aBLIZ.f = 1;
                    return c1673606aBLIZ;
                }
            });
        }
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        Object next;
        boolean zBooleanValue;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJJZI;
        InterfaceC1622060sCf tbContext;
        InterfaceC1618680s7D interfaceC1618680s7DOc;
        List<ToolbarButton> listKi;
        ArrayList arrayList = new ArrayList();
        if (!NewCommonSlotOpt.LIZIZ()) {
            return arrayList;
        }
        DataCenter dataCenter = this.b;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) dataCenter.get("data_is_anchor", (String) bool);
        if (C1622200sCt.LIZ(this.b)) {
            IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
            if (iToolbarService != null && (tbContext = iToolbarService.getTbContext(C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2), this.b)) != null && (interfaceC1618680s7DOc = tbContext.oc()) != null && (listKi = interfaceC1618680s7DOc.ki(bool2)) != null) {
                arrayList.addAll(listKi);
            }
        } else {
            BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.b);
            if (bottomToolbarViewModelLIZ == null) {
                return arrayList;
            }
            arrayList.addAll(bottomToolbarViewModelLIZ.ki(bool2));
        }
        Boolean bool3 = (Boolean) this.b.get("data_room_channel_move_to_more", (String) bool);
        ToolbarButton toolbarButton = ToolbarButton.ROOM_CHANNEL;
        boolean zContains = arrayList.contains(toolbarButton);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.b, 0L, 2);
        boolean z2 = false;
        if (roomContextLIZLLL != null) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.b, 0L, 2);
            if (roomContextLIZLLL2 != null && (interfaceC1162204ZtLJJJJZI = roomContextLIZLLL2.LJJJJZI()) != null) {
                zBooleanValue = interfaceC1162204ZtLJJJJZI.getValue().booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (ChatChannelUtils.LIZ(roomContextLIZLLL) == ContainerType.MultiTab) {
                z = true;
            } else {
                z = false;
            }
            if (zBooleanValue && !z) {
                z2 = true;
            }
        }
        if ((bool3.booleanValue() || zContains) && z2) {
            arrayList.remove(toolbarButton);
            arrayList.add(toolbarButton);
        } else {
            arrayList.remove(toolbarButton);
        }
        arrayList.remove(ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE);
        arrayList.remove(ToolbarButton.SHARE);
        if (ToolbarDynamicConfig.useNewLoad(this.d)) {
            Iterator<InterfaceC1817606xP> it = this.h.iterator();
            while (it.hasNext()) {
                InterfaceC1817606xP next2 = it.next();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next2.LIZIZ((InterfaceC1792606tN) next)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC1792606tN interfaceC1792606tN = (InterfaceC1792606tN) next;
                if (interfaceC1792606tN != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("change ");
                    sb.append(interfaceC1792606tN.debugName());
                    ALogger.i("MorePanelDataManager", StringBuilderCache.release(sb));
                    arrayList.remove(interfaceC1792606tN);
                    arrayList.add(next2.LIZ(interfaceC1792606tN));
                }
            }
            return arrayList;
        }
        if (((Boolean) this.b.get("data_vs_message_board_move_to_more", (String) bool)).booleanValue()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            if (this.i == null) {
                C1673706aC c1673706aC = ExtendedToolbarButton.g;
                ToolbarButton toolbarButton2 = ToolbarButton.VS_MESSAGE_BOARD;
                c1673706aC.getClass();
                C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton2);
                C1806206vZ c1806206vZ = new C1806206vZ(c1673606aBLIZ);
                c1806206vZ.j = 1;
                c1806206vZ.c = c1673606aBLIZ.i.getDrawableFolded();
                String strLJI = c1673606aBLIZ.LJI();
                Intrinsics.checkNotNullExpressionValue(strLJI, "showContent(...)");
                c1806206vZ.LJI(strLJI);
                this.i = c1806206vZ;
            }
            C1806206vZ c1806206vZ2 = this.i;
            if (c1806206vZ2 != null) {
                arrayList2.remove(c1806206vZ2);
                arrayList2.add(c1806206vZ2);
            }
            return arrayList2;
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1817106xK(C1792506tM env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.h = new ArrayList<>();
    }
}
