package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_EQUAL_TALK_TARY_FIX;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.gamelive.PadGameAudienceHeightPublicScreenAdjustStrategy;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.unversalstate.VideoChorusHeightStateManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593730rSy implements InterfaceC1593390rSQ {
    public static final C1593730rSy LIZ = new C1593730rSy();

    static {
        C1593340rSL c1593340rSL = InterfaceC1593330rSK.LIZ;
        C1593660rSr c1593660rSr = C1593660rSr.LIZIZ;
        String simpleName = C1593660rSr.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        c1593340rSL.getClass();
        C1593340rSL.LIZ(simpleName, c1593660rSr);
        C1593670rSs c1593670rSs = new InterfaceC1593330rSK() { // from class: X.0rSs
            public static final float LIZJ = C1621630sBy.LIZIZ(118.0f);
            public static final float LIZLLL = C1621630sBy.LIZIZ(30.0f);
            public static final float LJ = C1621630sBy.LIZIZ(32.0f);
            public static final float LJFF;

            @Override // X.InterfaceC1593410rSS
            public final String LIZLLL() {
                return "PadPkHeightAdjust";
            }

            static {
                C1593700rSv c1593700rSv = C1593700rSv.LIZIZ;
                LJFF = C1593700rSv.LIZJ;
            }

            @Override // X.InterfaceC1593330rSK
            public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                if (roomStatus.LJJJJLI() && PadConfigUtils.LIZJ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1593330rSK
            public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                float f;
                Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                if (PadConfigUtils.LIZJ()) {
                    uiContext.isPortraitView();
                    if (!roomStatus.LJIIJJI() && !OrientationUtils.LJIIL()) {
                        int interactLayerHeight = uiContext.getInteractLayerHeight();
                        int iQM = uiContext.qM();
                        if (iQM > 0) {
                            RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
                            if (roomAuthStatus != null && roomAuthStatus.enableGift) {
                                f = LIZJ;
                            } else {
                                f = LIZLLL;
                            }
                            float f2 = ((interactLayerHeight - iQM) - f) - i2;
                            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pad height adjust, interactHeight is ");
                            sb.append(interactLayerHeight);
                            sb.append(", videoBottom is ");
                            sb.append(iQM);
                            sb.append(", videoGap is ");
                            sb.append(f);
                            sb.append(", currentMarginBottom is ");
                            sb.append(i2);
                            TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
                            return new C1593310rSI((int) f2, 0, 14);
                        }
                    }
                }
                if (PadConfigUtils.LIZJ() && !roomStatus.LJIIJJI() && OrientationUtils.LJIIL()) {
                    return new C1593310rSI((int) (ScreenUtils.getScreenHeight() * 0.28f), (int) (LJ + LJFF), 12);
                }
                if (!room.isMediaRoom() && uiContext.isPortraitView()) {
                    return new C1593310rSI((int) C1593660rSr.LJI, 0, 14);
                }
                return new C1593310rSI(i, 0, 14);
            }
        };
        String simpleName2 = C1593670rSs.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        C1593340rSL.LIZ(simpleName2, c1593670rSs);
        if (new SettingKey<Boolean>() { // from class: X.0Une
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            C1593570rSi c1593570rSi = new InterfaceC1593330rSK() { // from class: X.0rSi
                public static final int LIZJ = C1621630sBy.LIZJ(118.0f);
                public static final int LIZLLL;
                public static final int LJ;
                public static final int LJFF;
                public static final int LJI;
                public static final int LJII;

                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "PadEqualTalkAdjust";
                }

                static {
                    C1593700rSv c1593700rSv = C1593700rSv.LIZIZ;
                    LIZLLL = (int) C1593700rSv.LIZJ;
                    LJ = C1621630sBy.LIZJ(28.0f);
                    LJFF = C1621630sBy.LIZJ(110.0f);
                    LJI = C1621630sBy.LIZJ(88.0f);
                    LJII = C1621630sBy.LIZJ(12.0f);
                }

                @Override // X.InterfaceC1593330rSK
                public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    return roomStatus.LJJIIZ();
                }

                @Override // X.InterfaceC1593330rSK
                public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                    int i3;
                    InterfaceC1162204Zt<Room> room2;
                    Room value;
                    Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    int interactLayerHeight = uiContext.getInteractLayerHeight();
                    int iLIZIZ = C0Q3R.LIZIZ();
                    if (roomStatus.LJJJJZ()) {
                        iLIZIZ += LJII;
                    }
                    int i4 = LIZLLL;
                    int i5 = LJ;
                    int i6 = ((interactLayerHeight - iLIZIZ) - i4) - i5;
                    InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtCl1 = null;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value = room2.getValue()) != null && value.isLiveTypeAudio()) {
                        C1593530rSe.A.getClass();
                        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                        if (c1593530rSeLIZ != null) {
                            interfaceC1162204ZtCl1 = c1593530rSeLIZ.Zk1();
                        }
                    } else {
                        C1593530rSe.A.getClass();
                        C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                        if (c1593530rSeLIZ2 != null) {
                            interfaceC1162204ZtCl1 = c1593530rSeLIZ2.cl1();
                        }
                    }
                    int i7 = LIZJ;
                    if (i6 >= i7) {
                        if (interfaceC1162204ZtCl1 != null) {
                            if (LIVE_EQUAL_TALK_TARY_FIX.INSTANCE.getValue().booleanValue()) {
                                i3 = LJI;
                            } else {
                                i3 = LJFF;
                            }
                            interfaceC1162204ZtCl1.setValue(new C1598090ra0((i4 + i6) - i3, 2));
                        }
                    } else {
                        if (interfaceC1162204ZtCl1 != null) {
                            interfaceC1162204ZtCl1.setValue(new C1598090ra0(i4 + i7 + i5, 1));
                        }
                        i6 = i7;
                    }
                    return new C1593310rSI(i6, i4, 12);
                }
            };
            String simpleName3 = C1593570rSi.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
            C1593340rSL.LIZ(simpleName3, c1593570rSi);
        }
        if (C1593830rT8.LIZ.getValue().booleanValue()) {
            C1593590rSk c1593590rSk = C1593590rSk.LIZIZ;
            String simpleName4 = C1593590rSk.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
            C1593340rSL.LIZ(simpleName4, c1593590rSk);
        }
        if (C1593870rTC.LIZ.getValue().booleanValue()) {
            VideoChorusHeightStateManager videoChorusHeightStateManager = VideoChorusHeightStateManager.LIZIZ;
            String simpleName5 = VideoChorusHeightStateManager.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
            C1593340rSL.LIZ(simpleName5, videoChorusHeightStateManager);
        }
    }

    @Override // X.InterfaceC1593390rSQ
    public final List LIZ(LiveRoomEnvStateHolder userIdentityProvider, LiveRoomEnvStateHolder roomType) {
        Intrinsics.checkNotNullParameter(userIdentityProvider, "userIdentityProvider");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        if (userIdentityProvider.LJIIJJI()) {
            if (roomType.LJIJI()) {
                return CollectionsKt__CollectionsJVMKt.listOf(C1593550rSg.LIZIZ);
            }
            if (roomType.LJJJLL()) {
                if (PublicScreenStyleHelper.LJIILJJIL) {
                    return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1593470rSY() { // from class: X.0rSj
                        @Override // X.InterfaceC1593410rSS
                        public final String LIZLLL() {
                            return "PadVideoLiveAnchorHeightAdjustStrategy";
                        }

                        @Override // X.AbstractC1593470rSY
                        public final Integer LJ() {
                            C1593700rSv c1593700rSv = C1593700rSv.LIZIZ;
                            return Integer.valueOf((int) C1593700rSv.LIZJ);
                        }

                        @Override // X.AbstractC1593470rSY
                        public final int LJFF() {
                            return (int) (ScreenUtils.getScreenHeight() * 0.28f);
                        }

                        @Override // X.AbstractC1593470rSY
                        public final C1593310rSI LJI(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                            Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                            Intrinsics.checkNotNullParameter(room, "room");
                            Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                            return C1593700rSv.LIZIZ.LIZ(i, i2, uiContext, room, roomStatus);
                        }
                    });
                }
                return CollectionsKt__CollectionsJVMKt.listOf(C1593700rSv.LIZIZ);
            }
            return CollectionsKt__CollectionsJVMKt.listOf(C1593700rSv.LIZIZ);
        }
        if (roomType.LJJJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593360rSN() { // from class: X.0rSc
                public static final float LIZJ = C1621630sBy.LIZIZ(64.0f);
                public static final float LIZLLL = C1621630sBy.LIZIZ(4.0f);
                public static final float LJ = C1621630sBy.LIZIZ(40.0f);

                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "PadMatchRoomAudienceHeightAdjust";
                }

                @Override // X.InterfaceC1593360rSN
                public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    if (OrientationUtils.LJIIL()) {
                        return new C1593310rSI((int) (ScreenUtils.getScreenHeight() * 0.28f), (int) LIZJ, 12);
                    }
                    int interactLayerHeight = uiContext.getInteractLayerHeight();
                    if (uiContext.getVideoBottom() < (interactLayerHeight * 0.2d) + ((C1621630sBy.LJJI() / 4.0d) * 3)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return new C1593310rSI(C1480730oWi.LIZ(), 0, 14);
                    }
                    return new C1593310rSI((int) ((((interactLayerHeight - r9) - LIZLLL) - i2) - LJ), 0, 14);
                }
            });
        }
        if (roomType.LJJIJLIJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593360rSN() { // from class: X.0rSw
                public static final float LIZJ = C1621630sBy.LIZIZ(36.0f);

                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "PadMediaAudienceRoomHeightStrategy";
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00d7  */
                @Override // X.InterfaceC1593360rSN
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C1593310rSI LIZ(int r18, int r19, X.InterfaceC1593430rSU r20, com.bytedance.android.livesdkapi.depend.model.live.Room r21, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder r22) {
                    /*
                        Method dump skipped, instructions count: 367
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1593710rSw.LIZ(int, int, X.0rSU, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder):X.0rSI");
                }
            });
        }
        if (roomType.LJJIIZI()) {
            return CollectionsKt__CollectionsJVMKt.listOf(PadGameAudienceHeightPublicScreenAdjustStrategy.LIZIZ);
        }
        if (roomType.LJIJI()) {
            return CollectionsKt__CollectionsJVMKt.listOf(C1593550rSg.LIZIZ);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(C1593700rSv.LIZIZ);
    }

    @Override // X.InterfaceC1593390rSQ
    public final List LIZIZ(LiveRoomEnvStateHolder userIdentityProvider, LiveRoomEnvStateHolder roomType) {
        Intrinsics.checkNotNullParameter(userIdentityProvider, "userIdentityProvider");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        if (userIdentityProvider.LJIIJJI()) {
            if (roomType.LJIJI()) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1593370rSO[]{C1593780rT3.LIZIZ, C1593750rT0.LIZIZ});
            }
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593370rSO() { // from class: X.0rT4
                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "CommonAudienceWidthAdjust";
                }

                @Override // X.InterfaceC1593370rSO
                public final C1593350rSM LIZIZ(InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                    Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    return new C1593350rSM(-1, (int) (ScreenUtils.getScreenWidth() * 0.4f), 2);
                }
            });
        }
        if (roomType.LJJJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593370rSO() { // from class: X.0rSb
                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "PadMatchRoomAudienceWidthAdjust";
                }

                @Override // X.InterfaceC1593370rSO
                public final C1593350rSM LIZIZ(InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                    float screenWidth;
                    float f;
                    Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    if (OrientationUtils.LJIIL()) {
                        screenWidth = ScreenUtils.getScreenWidth();
                        f = 0.3f;
                    } else {
                        screenWidth = ScreenUtils.getScreenWidth();
                        f = 0.6f;
                    }
                    return new C1593350rSM((int) (screenWidth * f), 0, 6);
                }
            });
        }
        if (PadConfigUtils.LIZJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593370rSO() { // from class: X.0rSa
                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "PadOptCommonWidthAdjustStrategy";
                }

                @Override // X.InterfaceC1593370rSO
                public final C1593350rSM LIZIZ(InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                    float screenWidth;
                    float f;
                    Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    if (OrientationUtils.LJIIL()) {
                        screenWidth = ScreenUtils.getScreenWidth();
                        f = 0.4f;
                    } else {
                        screenWidth = ScreenUtils.getScreenWidth();
                        f = 0.6f;
                    }
                    return new C1593350rSM((int) (screenWidth * f), 0, 6);
                }
            });
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593370rSO() { // from class: X.0rT4
            @Override // X.InterfaceC1593410rSS
            public final String LIZLLL() {
                return "CommonAudienceWidthAdjust";
            }

            @Override // X.InterfaceC1593370rSO
            public final C1593350rSM LIZIZ(InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                return new C1593350rSM(-1, (int) (ScreenUtils.getScreenWidth() * 0.4f), 2);
            }
        });
    }
}
