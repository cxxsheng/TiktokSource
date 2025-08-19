package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.common.CommonAudienceWidthAdjustStrategy;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.gamelive.GameAudienceHeightPublicScreenAdjustStrategy;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.unversalstate.VideoChorusHeightStateManager;
import com.bytedance.android.livesdk.interactivity.common.adjuster.logical.CommentLpHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593740rSz implements InterfaceC1593390rSQ {
    public static final C1593740rSz LIZ = new C1593740rSz();

    static {
        C1593340rSL c1593340rSL = InterfaceC1593330rSK.LIZ;
        C1593600rSl c1593600rSl = new InterfaceC1593330rSK() { // from class: X.0rSl
            public static final int LIZJ = UtilityKotlinExtentionsKt.LJIIJ(138);

            @Override // X.InterfaceC1593410rSS
            public final String LIZLLL() {
                return "MultiAnchorConnect";
            }

            @Override // X.InterfaceC1593330rSK
            public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                return roomStatus.p;
            }

            @Override // X.InterfaceC1593330rSK
            public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                int i3;
                int i4;
                int i5;
                InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtFl1;
                InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtFl12;
                InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtFl13;
                Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                int interactLayerHeight = (uiContext.getInteractLayerHeight() - (roomStatus.q + ((int) C1621630sBy.LIZIZ(46.0f)))) - i2;
                if (interactLayerHeight < ((int) C1621630sBy.LIZIZ(135.0f))) {
                    interactLayerHeight = (int) C1621630sBy.LIZIZ(135.0f);
                }
                if (C1593610rSm.LIZ()) {
                    C1593530rSe.A.getClass();
                    int i6 = C1593530rSe.G;
                    int interactLayerHeight2 = (uiContext.getInteractLayerHeight() - roomStatus.q) - i6;
                    int i7 = C1593530rSe.C;
                    int iLIZIZ = (interactLayerHeight2 - i7) + C1593530rSe.F;
                    if (roomStatus.LJJIL()) {
                        iLIZIZ = (int) C1621630sBy.LIZIZ(160.0f);
                    }
                    if (ArraysKt___ArraysKt.contains(C1593610rSm.LIZ, Integer.valueOf(C1593610rSm.LIZIZ()))) {
                        i3 = C1593530rSe.E;
                    } else {
                        i3 = C1593530rSe.D;
                    }
                    Integer[] numArr = C1593610rSm.LIZIZ;
                    if (ArraysKt___ArraysKt.contains(numArr, Integer.valueOf(C1593610rSm.LIZIZ()))) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    if (ArraysKt___ArraysKt.contains(numArr, Integer.valueOf(C1593610rSm.LIZIZ()))) {
                        i5 = (iLIZIZ + i6) - i3;
                    } else {
                        i5 = iLIZIZ + i6 + i7;
                    }
                    if (iLIZIZ >= LIZJ) {
                        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                        if (c1593530rSeLIZ != null && (interfaceC1162204ZtFl13 = c1593530rSeLIZ.fl1()) != null) {
                            interfaceC1162204ZtFl13.setValue(new C1598090ra0(i5, i4));
                        }
                    } else {
                        int i8 = C1563605xX.LIZIZ;
                        if (iLIZIZ > i8) {
                            C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                            if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtFl12 = c1593530rSeLIZ2.fl1()) != null) {
                                interfaceC1162204ZtFl12.setValue(new C1598090ra0(i6 + iLIZIZ + i7, 1));
                            }
                        } else {
                            C1593530rSe c1593530rSeLIZ3 = C061G.LIZ();
                            if (c1593530rSeLIZ3 != null && (interfaceC1162204ZtFl1 = c1593530rSeLIZ3.fl1()) != null) {
                                interfaceC1162204ZtFl1.setValue(new C1598090ra0(i6 + i8 + i7, 1));
                            }
                            iLIZIZ = i8;
                        }
                    }
                    return new C1593310rSI(iLIZIZ, i6, 12);
                }
                return new C1593310rSI(interactLayerHeight, 0, 14);
            }
        };
        String simpleName = C1593600rSl.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        c1593340rSL.getClass();
        C1593340rSL.LIZ(simpleName, c1593600rSl);
        C1593540rSf c1593540rSf = new InterfaceC1593330rSK() { // from class: X.0rSf
            public static final int LIZJ = UtilityKotlinExtentionsKt.LJIIJ(138);

            @Override // X.InterfaceC1593410rSS
            public final String LIZLLL() {
                return "PkHeightAdjust";
            }

            @Override // X.InterfaceC1593330rSK
            public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                return roomStatus.u;
            }

            @Override // X.InterfaceC1593330rSK
            public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtKl1;
                InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtKl12;
                InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtKl13;
                InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtKl14;
                Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                if (!room.isMediaRoom() && uiContext.isPortraitView()) {
                    if (!roomStatus.u) {
                        return new C1593310rSI(i, 0, 14);
                    }
                    C1587380rIj c1587380rIj = C1587380rIj.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on manage pk opt, env : request margin ");
                    sb.append(roomStatus.C);
                    sb.append(", video bottom ");
                    sb.append(uiContext.getVideoBottom());
                    c1587380rIj.LIZJ(StringBuilderCache.release(sb));
                    int i3 = roomStatus.v;
                    if (roomStatus.w) {
                        C1593530rSe.A.getClass();
                        int i4 = C1593530rSe.G;
                        int interactLayerHeight = (uiContext.getInteractLayerHeight() - i3) - i4;
                        int i5 = C1593530rSe.C;
                        int i6 = (interactLayerHeight - i5) + C1593530rSe.F;
                        int i7 = i6 + i4;
                        int i8 = i7 - C1593530rSe.E;
                        if (i6 >= LIZJ) {
                            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                            if (c1593530rSeLIZ != null && (interfaceC1162204ZtKl14 = c1593530rSeLIZ.kl1()) != null) {
                                interfaceC1162204ZtKl14.setValue(new C1598090ra0(i8, 2));
                            }
                        } else {
                            int i9 = C1563605xX.LIZIZ;
                            if (i6 > i9) {
                                C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                                if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtKl13 = c1593530rSeLIZ2.kl1()) != null) {
                                    interfaceC1162204ZtKl13.setValue(new C1598090ra0(i7 + i5, 1));
                                }
                            } else {
                                C1593530rSe c1593530rSeLIZ3 = C061G.LIZ();
                                if (c1593530rSeLIZ3 != null && (interfaceC1162204ZtKl12 = c1593530rSeLIZ3.kl1()) != null) {
                                    interfaceC1162204ZtKl12.setValue(new C1598090ra0(i4 + i9 + i5, 1));
                                }
                                i6 = i9;
                            }
                        }
                        return new C1593310rSI(i6, i4, 12);
                    }
                    int interactLayerHeight2 = (uiContext.getInteractLayerHeight() - i3) + UtilityKotlinExtentionsKt.LJIIJ(44);
                    C1593530rSe.A.getClass();
                    C1593530rSe c1593530rSeLIZ4 = C061G.LIZ();
                    if (c1593530rSeLIZ4 != null && (interfaceC1162204ZtKl1 = c1593530rSeLIZ4.kl1()) != null) {
                        interfaceC1162204ZtKl1.setValue(new C1598090ra0(interactLayerHeight2, 1));
                    }
                    return new C1593310rSI(((uiContext.getInteractLayerHeight() - i3) - C1593530rSe.C) - UtilityKotlinExtentionsKt.LJIIJ(38), 0, 14);
                }
                return new C1593310rSI(i, 0, 14);
            }
        };
        String simpleName2 = C1593540rSf.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        C1593340rSL.LIZ(simpleName2, c1593540rSf);
        C1593560rSh c1593560rSh = new InterfaceC1593330rSK() { // from class: X.0rSh
            public static final int LIZJ = C1621630sBy.LIZJ(118.0f);
            public static final int LIZLLL = C1621630sBy.LIZJ(48.0f);
            public static final int LJ = C1621630sBy.LIZJ(28.0f);
            public static final int LJFF = C1621630sBy.LIZJ(110.0f);
            public static final int LJI = C1621630sBy.LIZJ(88.0f);
            public static final int LJII = C1621630sBy.LIZJ(12.0f);

            @Override // X.InterfaceC1593410rSS
            public final String LIZLLL() {
                return "EqualTalkAdjust";
            }

            @Override // X.InterfaceC1593330rSK
            public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                return roomStatus.LJJIIZ();
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00f3  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0111  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x011c  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0122  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0154 A[PHI: r1
              0x0154: PHI (r1v9 int) = (r1v8 int), (r1v8 int), (r1v8 int), (r1v16 int) binds: [B:18:0x0076, B:20:0x007c, B:22:0x0082, B:24:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0157  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x015a  */
            @Override // X.InterfaceC1593330rSK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1593310rSI LIZ(int r14, int r15, X.InterfaceC1593430rSU r16, com.bytedance.android.livesdkapi.depend.model.live.Room r17, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder r18) {
                /*
                    Method dump skipped, instructions count: 415
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1593560rSh.LIZ(int, int, X.0rSU, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder):X.0rSI");
            }
        };
        String simpleName3 = C1593560rSh.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
        C1593340rSL.LIZ(simpleName3, c1593560rSh);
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
    public final List LIZIZ(LiveRoomEnvStateHolder userIdentityProvider, LiveRoomEnvStateHolder roomType) {
        Intrinsics.checkNotNullParameter(userIdentityProvider, "userIdentityProvider");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        if (userIdentityProvider.LJIIJJI()) {
            if (roomType.LJIJI()) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1593370rSO[]{C1593780rT3.LIZIZ, C1593750rT0.LIZIZ});
            }
            return CollectionsKt__CollectionsJVMKt.listOf(C1593750rT0.LIZIZ);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(CommonAudienceWidthAdjustStrategy.LIZIZ);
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
                    return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1593470rSY() { // from class: X.0rT2
                        public static boolean LIZLLL = true;

                        @Override // X.InterfaceC1593410rSS
                        public final String LIZLLL() {
                            return "VideoLiveAnchorHeightAdjustStrategy";
                        }

                        @Override // X.AbstractC1593470rSY
                        public final int LJFF() {
                            return C1480730oWi.LIZ();
                        }

                        @Override // X.AbstractC1593470rSY
                        public final Integer LJ() {
                            if (LIZLLL) {
                                return Integer.valueOf(PublicScreenStyleHelper.LIZ);
                            }
                            return null;
                        }

                        @Override // X.AbstractC1593470rSY
                        public final C1593310rSI LJI(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                            Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                            Intrinsics.checkNotNullParameter(room, "room");
                            Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                            return C1593760rT1.LIZIZ.LIZ(i, i2, uiContext, room, roomStatus);
                        }

                        @Override // X.AbstractC1593470rSY, X.InterfaceC1593360rSN
                        public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                            Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                            Intrinsics.checkNotNullParameter(room, "room");
                            Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                            Boolean value = C1593840rT9.LIZ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            LIZLLL = value.booleanValue();
                            return super.LIZ(i, i2, uiContext, room, roomStatus);
                        }
                    });
                }
                return CollectionsKt__CollectionsJVMKt.listOf(C1593760rT1.LIZIZ);
            }
            return CollectionsKt__CollectionsJVMKt.listOf(C1593760rT1.LIZIZ);
        }
        if (roomType.LJJJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593360rSN() { // from class: X.0rSd
                public static final float LIZJ = C1621630sBy.LIZIZ(4.0f);
                public static final float LIZLLL = C1621630sBy.LIZIZ(40.0f);

                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "MatchAudienceRoomHeightAdjustStrategy";
                }

                @Override // X.InterfaceC1593360rSN
                public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    if (!uiContext.isPortraitView()) {
                        C1587380rIj c1587380rIj = C1587380rIj.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MatchAudienceRoomHeightAdjustStrategy");
                        sb.append(" is Not Portrait View");
                        c1587380rIj.LIZJ(StringBuilderCache.release(sb));
                    } else {
                        int interactLayerHeight = uiContext.getInteractLayerHeight();
                        int videoBottom = uiContext.getVideoBottom();
                        C1587380rIj c1587380rIj2 = C1587380rIj.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MatchAudienceRoomHeightAdjustStrategy");
                        sb2.append(" ScreenHeight:");
                        sb2.append(C1621630sBy.LJJI());
                        sb2.append(" interactHeight:");
                        sb2.append(interactLayerHeight);
                        sb2.append(" videoBottom:");
                        sb2.append(videoBottom);
                        c1587380rIj2.LIZJ(StringBuilderCache.release(sb2));
                        if (videoBottom < (interactLayerHeight * 0.2d) + ((C1621630sBy.LJJI() / 4.0d) * 3)) {
                            float f = LIZJ;
                            float f2 = LIZLLL;
                            float f3 = (((interactLayerHeight - videoBottom) - f) - i2) - f2;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("MatchAudienceRoomHeightAdjustStrategy");
                            sb3.append(" publicScreenHeight:");
                            sb3.append(f3);
                            sb3.append(" videoGapWithoutGift:");
                            sb3.append(f);
                            sb3.append(" currentMarginBottom:");
                            sb3.append(i2);
                            sb3.append(" tabHeight:");
                            sb3.append(f2);
                            c1587380rIj2.LIZJ(StringBuilderCache.release(sb3));
                            C1593530rSe.A.getClass();
                            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                            if (c1593530rSeLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ.q.LIZ(c1593530rSeLIZ, C1593530rSe.B[15])) != null) {
                                interfaceC1162304Zu.setValue(new C1598090ra0((int) f3, 1));
                            }
                            return new C1593310rSI((int) f3, 0, 14);
                        }
                    }
                    return new C1593310rSI(C1480730oWi.LIZ(), 0, 14);
                }
            });
        }
        if (roomType.LLFZ() && !roomType.LJJJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593360rSN() { // from class: X.0rSt
                public static final float LIZJ;
                public static final float LIZLLL;
                public static final int LJ;

                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "VSAudienceRoomHeightAdjustStrategy";
                }

                static {
                    C1621630sBy.LIZIZ(114.0f);
                    LIZJ = C1621630sBy.LIZIZ(4.0f);
                    LIZLLL = C1621630sBy.LIZIZ(36.0f);
                    LJ = (int) C1621630sBy.LIZIZ(8.0f);
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x00d4  */
                @Override // X.InterfaceC1593360rSN
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C1593310rSI LIZ(int r18, int r19, X.InterfaceC1593430rSU r20, com.bytedance.android.livesdkapi.depend.model.live.Room r21, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder r22) {
                    /*
                        Method dump skipped, instructions count: 371
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1593680rSt.LIZ(int, int, X.0rSU, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder):X.0rSI");
                }
            });
        }
        if (roomType.LJJIJLIJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593360rSN() { // from class: X.0rSx
                public static final float LIZJ = C1621630sBy.LIZIZ(36.0f);

                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "MediaAudienceRoomHeightStrategy";
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
                @Override // X.InterfaceC1593360rSN
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C1593310rSI LIZ(int r17, int r18, X.InterfaceC1593430rSU r19, com.bytedance.android.livesdkapi.depend.model.live.Room r20, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder r21) {
                    /*
                        Method dump skipped, instructions count: 331
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1593720rSx.LIZ(int, int, X.0rSU, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder):X.0rSI");
                }
            });
        }
        if (roomType.LJIJI()) {
            return CollectionsKt__CollectionsJVMKt.listOf(C1593550rSg.LIZIZ);
        }
        if (roomType.LJJIIZI()) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1593360rSN[]{GameAudienceHeightPublicScreenAdjustStrategy.LIZIZ, new InterfaceC1593360rSN() { // from class: X.0rSu
                public static final C1592740rRN LIZJ = C1592740rRN.LJ;

                @Override // X.InterfaceC1593410rSS
                public final String LIZLLL() {
                    return "CommonAudienceHeightAdjust";
                }

                @Override // X.InterfaceC1593360rSN
                public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                    String str;
                    int iLIZ;
                    Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                    if (PublicScreenABHelper.LJII().LIZ) {
                        C1593310rSI c1593310rSILIZLLL = CommentLpHelper.LIZLLL(i2, uiContext, roomStatus);
                        if (c1593310rSILIZLLL != null) {
                            return c1593310rSILIZLLL;
                        }
                    } else {
                        if (C1593850rTA.LIZ.getValue().booleanValue()) {
                            int interactLayerHeight = uiContext.getInteractLayerHeight();
                            int videoBottom = uiContext.getVideoBottom();
                            if (videoBottom < (interactLayerHeight * 0.2d) + ((C1621630sBy.LJJI() / 4.0d) * 3) && uiContext.isPortraitView() && videoBottom > 0) {
                                return new C1593310rSI(((uiContext.getInteractLayerHeight() - uiContext.getVideoBottom()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd1)) - i2, 0, 14);
                            }
                        }
                        C1593310rSI c1593310rSILIZJ = CommentLpHelper.LIZJ(i2, uiContext, room);
                        if (c1593310rSILIZJ != null) {
                            return new C1593320rSJ(((uiContext.getInteractLayerHeight() - uiContext.getVideoBottom()) - i2) - C1593880rTD.LIZIZ, c1593310rSILIZJ.LIZ, 0, 0, null, 28);
                        }
                    }
                    if (C1593460rSX.LIZ(roomStatus, uiContext)) {
                        iLIZ = C1593460rSX.LIZJ(i2, uiContext, roomStatus, LIZJ);
                        str = "default";
                    } else {
                        str = roomStatus.A;
                        iLIZ = C1480730oWi.LIZ() + roomStatus.z;
                    }
                    return new C1593320rSJ(iLIZ + C1593880rTD.LIZ, iLIZ, 0, C1593460rSX.LIZLLL(), str, 4);
                }
            }});
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1593360rSN() { // from class: X.0rSu
            public static final C1592740rRN LIZJ = C1592740rRN.LJ;

            @Override // X.InterfaceC1593410rSS
            public final String LIZLLL() {
                return "CommonAudienceHeightAdjust";
            }

            @Override // X.InterfaceC1593360rSN
            public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
                String str;
                int iLIZ;
                Intrinsics.checkNotNullParameter(uiContext, "uiContext");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
                if (PublicScreenABHelper.LJII().LIZ) {
                    C1593310rSI c1593310rSILIZLLL = CommentLpHelper.LIZLLL(i2, uiContext, roomStatus);
                    if (c1593310rSILIZLLL != null) {
                        return c1593310rSILIZLLL;
                    }
                } else {
                    if (C1593850rTA.LIZ.getValue().booleanValue()) {
                        int interactLayerHeight = uiContext.getInteractLayerHeight();
                        int videoBottom = uiContext.getVideoBottom();
                        if (videoBottom < (interactLayerHeight * 0.2d) + ((C1621630sBy.LJJI() / 4.0d) * 3) && uiContext.isPortraitView() && videoBottom > 0) {
                            return new C1593310rSI(((uiContext.getInteractLayerHeight() - uiContext.getVideoBottom()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd1)) - i2, 0, 14);
                        }
                    }
                    C1593310rSI c1593310rSILIZJ = CommentLpHelper.LIZJ(i2, uiContext, room);
                    if (c1593310rSILIZJ != null) {
                        return new C1593320rSJ(((uiContext.getInteractLayerHeight() - uiContext.getVideoBottom()) - i2) - C1593880rTD.LIZIZ, c1593310rSILIZJ.LIZ, 0, 0, null, 28);
                    }
                }
                if (C1593460rSX.LIZ(roomStatus, uiContext)) {
                    iLIZ = C1593460rSX.LIZJ(i2, uiContext, roomStatus, LIZJ);
                    str = "default";
                } else {
                    str = roomStatus.A;
                    iLIZ = C1480730oWi.LIZ() + roomStatus.z;
                }
                return new C1593320rSJ(iLIZ + C1593880rTD.LIZ, iLIZ, 0, C1593460rSX.LIZLLL(), str, 4);
            }
        });
    }
}
