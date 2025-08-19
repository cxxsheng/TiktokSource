package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593550rSg implements InterfaceC1593360rSN {
    public static final C1593550rSg LIZIZ = new C1593550rSg();
    public static final int LIZJ = UtilityKotlinExtentionsKt.LJIIJ(168);
    public static final int LIZLLL = UtilityKotlinExtentionsKt.LJIIJ(138);
    public static final int LJ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d32);

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "AudioHeightPublicScreenOptimizeStrategy";
    }

    static {
        C1621630sBy.LIZJ(32.0f);
    }

    public final int LJ(int i, int i2) {
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtZk12;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtZk13;
        C1593530rSe.A.getClass();
        int i3 = C1593530rSe.G;
        int i4 = C1593530rSe.C;
        int i5 = ((i2 - i) - i3) - i4;
        if (i5 >= LIZJ) {
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null && (interfaceC1162204ZtZk13 = c1593530rSeLIZ.Zk1()) != null) {
                interfaceC1162204ZtZk13.setValue(new C1598090ra0((i3 + i5) - C1593530rSe.D, 2));
            }
        } else {
            int i6 = LIZLLL;
            if (i5 > i6) {
                C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtZk12 = c1593530rSeLIZ2.Zk1()) != null) {
                    interfaceC1162204ZtZk12.setValue(new C1598090ra0(i3 + i5 + i4, 1));
                    return i5;
                }
            } else {
                C1593530rSe c1593530rSeLIZ3 = C061G.LIZ();
                if (c1593530rSeLIZ3 != null && (interfaceC1162204ZtZk1 = c1593530rSeLIZ3.Zk1()) != null) {
                    interfaceC1162204ZtZk1.setValue(new C1598090ra0(i3 + i6 + i4, 1));
                }
                return i6;
            }
        }
        return i5;
    }

    @Override // X.InterfaceC1593360rSN
    public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        int i3;
        int i4;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtZk1;
        int audioTalkSeatBottomPos;
        int iLJ;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtZk12;
        InterfaceC309000Bx9 interfaceC309000Bx9GuestBattleContext;
        int i5;
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        int interactLayerHeight;
        int i6;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn12;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtZk13;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn13;
        InterfaceC312270C5u value3;
        C312290C5w c312290C5wLJJIII3;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn14;
        InterfaceC312270C5u value4;
        C312290C5w c312290C5wLJJIII4;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (PadConfigUtils.LIZ()) {
            i3 = (int) C1593700rSv.LIZJ;
        } else {
            C1593530rSe.A.getClass();
            i3 = C1593530rSe.G;
        }
        MiddlewareRoomContext middlewareRoomContext2 = (MiddlewareRoomContext) C183P.LJ(RoomContext.class, RoomContext.class);
        if (middlewareRoomContext2 != null && (interfaceC1702406epIn14 = middlewareRoomContext2.in1()) != null && (value4 = interfaceC1702406epIn14.getValue()) != null && (c312290C5wLJJIII4 = value4.LJJIII()) != null) {
            i4 = c312290C5wLJJIII4.LIZ;
        } else {
            i4 = 0;
        }
        boolean z = true;
        if (i4 != 0) {
            Integer numValueOf = null;
            if (i4 != 5) {
                if (i4 != 9) {
                    return new C1593310rSI(0, 0, 15);
                }
                MiddlewareRoomContext middlewareRoomContext3 = (MiddlewareRoomContext) C183P.LJ(RoomContext.class, RoomContext.class);
                if (middlewareRoomContext3 != null && (interfaceC1702406epIn13 = middlewareRoomContext3.in1()) != null && (value3 = interfaceC1702406epIn13.getValue()) != null && (c312290C5wLJJIII3 = value3.LJJIII()) != null) {
                    numValueOf = Integer.valueOf(c312290C5wLJJIII3.LIZIZ);
                }
                if (numValueOf == null || numValueOf.intValue() != 61) {
                    z = false;
                }
                iLJ = LJ(C0Q3R.LIZ(z), uiContext.getInteractLayerHeight());
                if (numValueOf != null && numValueOf.intValue() == 61 && new SSettingKey<Boolean>() { // from class: X.0Op1
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    C1593530rSe.A.getClass();
                    C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                    if (c1593530rSeLIZ != null && (interfaceC1162204ZtZk13 = c1593530rSeLIZ.Zk1()) != null) {
                        interfaceC1162204ZtZk13.setValue(new C1598090ra0((C1593530rSe.G + iLJ) - C1593530rSe.D, 2));
                    }
                }
            } else {
                MiddlewareRoomContext middlewareRoomContext4 = (MiddlewareRoomContext) C183P.LJ(RoomContext.class, RoomContext.class);
                if (middlewareRoomContext4 != null && (interfaceC1702406epIn12 = middlewareRoomContext4.in1()) != null && (value2 = interfaceC1702406epIn12.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null && c312290C5wLJJIII2.LIZIZ == 29) {
                    iLJ = LJ - ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkRadioBottomOffset(room);
                } else {
                    if (new SSettingKey<Boolean>() { // from class: X.0OpR
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue() && (middlewareRoomContext = (MiddlewareRoomContext) C183P.LJ(RoomContext.class, RoomContext.class)) != null && (interfaceC1702406epIn1 = middlewareRoomContext.in1()) != null && (value = interfaceC1702406epIn1.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZIZ == 28) {
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null && iInteractService.currentIsCPositionUser()) {
                            interactLayerHeight = uiContext.getInteractLayerHeight();
                            i6 = LIZJ;
                        } else {
                            int interactLayerHeight2 = uiContext.getInteractLayerHeight() - LJ;
                            C1593530rSe.A.getClass();
                            interactLayerHeight = interactLayerHeight2 - C1593530rSe.G;
                            i6 = C1593530rSe.C;
                        }
                        audioTalkSeatBottomPos = interactLayerHeight - i6;
                    } else {
                        audioTalkSeatBottomPos = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkSeatBottomPos(room);
                    }
                    if (new SSettingKey<Boolean>() { // from class: X.0OmP
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue().booleanValue()) {
                        int interactLayerHeight3 = uiContext.getInteractLayerHeight() - audioTalkSeatBottomPos;
                        C1593530rSe.A.getClass();
                        int i7 = C1593530rSe.G;
                        iLJ = (interactLayerHeight3 - i7) - C1593530rSe.C;
                        int i8 = LIZJ;
                        if (iLJ < i8) {
                            iLJ = i8;
                        }
                        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService2 != null && (interfaceC309000Bx9GuestBattleContext = iInteractService2.guestBattleContext()) != null && interfaceC309000Bx9GuestBattleContext.vH() && iLJ < (i5 = LIZLLL)) {
                            iLJ = i5;
                        }
                        C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                        if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtZk12 = c1593530rSeLIZ2.Zk1()) != null) {
                            interfaceC1162204ZtZk12.setValue(new C1598090ra0((i7 + iLJ) - C1593530rSe.D, 2));
                        }
                    } else {
                        iLJ = LJ(audioTalkSeatBottomPos, uiContext.getInteractLayerHeight());
                    }
                }
                roomStatus.LJJLIIIJ(iLJ);
            }
            return new C1593310rSI(iLJ, i3, 12);
        }
        int audioTalkRadioBottomOffset = LJ - ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkRadioBottomOffset(room);
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ3 = C061G.LIZ();
        if (c1593530rSeLIZ3 != null && (interfaceC1162204ZtZk1 = c1593530rSeLIZ3.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(new C1598090ra0(C1593530rSe.G + audioTalkRadioBottomOffset + C1593530rSe.C, 1));
        }
        if (C1527805rl.LIZ.getValue().booleanValue() && FoldScreenUtils.LJFF() && FoldScreenUtils.LIZ() == 0) {
            Integer value5 = new SSettingKey<Integer>() { // from class: X.04Ur
            }.getValue();
            Intrinsics.checkNotNull(value5);
            audioTalkRadioBottomOffset -= UtilityKotlinExtentionsKt.LJIIJ(value5.intValue());
        }
        return new C1593320rSJ(audioTalkRadioBottomOffset + C1593880rTD.LIZ, audioTalkRadioBottomOffset, i3, 0, null, 24);
    }
}
