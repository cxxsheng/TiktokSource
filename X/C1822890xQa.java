package X;

import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.XRStickerOpServiceWrapper;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.interaction.model.XRStickerActionFrom;
import com.bytedance.android.xr.interaction.model.XRStickerActionType;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.android.xr.interaction.model.XRStickerReplyReason;
import com.bytedance.android.xr.interaction.model.XRStickerReplyResult;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0xQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822890xQa implements InterfaceC1823070xQs {
    public boolean LIZ;
    public C0RSA LIZIZ;

    @Override // X.InterfaceC1823070xQs
    public final void LJ() {
        this.LIZ = true;
    }

    @Override // X.InterfaceC1823070xQs
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZIZ(InterfaceC1822790xQQ operator) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(operator, "operator");
        C1823170xR2 operation = operator.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        operator.LIZLLL();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shutdown effect: ");
        sb.append(((C1822970xQi) operation).LJIILL);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerSelectProcessor", StringBuilderCache.release(sb), 1);
        this.LIZIZ = null;
        LJI(operator, XRStickerReplyReason.FAIL);
    }

    @Override // X.InterfaceC1823070xQs
    public final void LJFF(final InterfaceC1822790xQQ operator) {
        final boolean z;
        final C1823080xQt c1823080xQt;
        Map<String, C1823080xQt> map;
        Intrinsics.checkNotNullParameter(operator, "operator");
        final C1822350xPi c1822350xPiLJ = operator.LJ();
        final C1822990xQk c1822990xQkLIZLLL = operator.LIZLLL();
        C1823170xR2 operation = operator.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        final C1822970xQi c1822970xQi = (C1822970xQi) operation;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deal sticker: ");
        sb.append(c1822970xQi.LJIILL);
        ServerRoom serverRoom = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerSelectProcessor", StringBuilderCache.release(sb), 1);
        C1818770xJw c1818770xJw = c1822990xQkLIZLLL.LIZ;
        if (c1822970xQi.LIZJ == XRStickerBusinessMethod.OTHER.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null && (map = C1823090xQu.LIZJ) != null) {
            c1823080xQt = (C1823080xQt) ((LinkedHashMap) map).get(c1822970xQi.LJIILL);
        } else {
            c1823080xQt = null;
        }
        C0RSA c0rsa = new C0RSA(c1822350xPiLJ, c1823080xQt, z, this, c1822990xQkLIZLLL, operator) { // from class: X.0xQh
            public final /* synthetic */ C1822350xPi LIZIZ;
            public final /* synthetic */ boolean LIZJ;
            public final /* synthetic */ C1822890xQa LIZLLL;
            public final /* synthetic */ C1822990xQk LJ;
            public final /* synthetic */ InterfaceC1822790xQQ LJFF;

            @Override // X.C0RSA
            public final void LIZ(C700320RSh session) {
                String effectId;
                Intrinsics.checkNotNullParameter(session, "session");
                Effect effect = session.LIZ;
                if (effect != null) {
                    effectId = effect.getEffectId();
                } else {
                    effectId = null;
                }
                if (Intrinsics.areEqual(effectId, this.LIZ.LJIILL) || session.LIZ == null) {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onStickerCancel effect: ");
                    sb2.append(this.LIZ.LJIILL);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerSelectProcessor", StringBuilderCache.release(sb2), 1);
                    this.LIZLLL.LIZIZ = null;
                    if (this.LJ.LIZ != null && C1823090xQu.LIZ != null) {
                        C1823090xQu.LJI = null;
                    }
                    this.LJFF.proceed();
                }
            }

            @Override // X.C0RSA
            public final void LIZIZ(C700330RSi session) throws JSONException {
                Intrinsics.checkNotNullParameter(session, "session");
                if (Intrinsics.areEqual(session.LIZ.getEffectId(), this.LIZ.LJIILL)) {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onStickerChosen effect: ");
                    sb2.append(this.LIZ.LJIILL);
                    C1823080xQt c1823080xQtLIZJ = null;
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerSelectProcessor", StringBuilderCache.release(sb2), 1);
                    C1814980xDp c1814980xDp = C1814980xDp.LIZ;
                    XrRoomInfo xrRoomInfo = this.LIZIZ.LIZ;
                    C1822970xQi c1822970xQi2 = this.LIZ;
                    String str = c1822970xQi2.LJIILL;
                    boolean z2 = this.LIZJ;
                    String str2 = c1822970xQi2.LJIIZILJ.LIZJ;
                    c1814980xDp.getClass();
                    C1814980xDp.LJIIIIZZ(xrRoomInfo, str, str2, z2);
                    this.LIZLLL.LIZIZ = null;
                    if (this.LJ.LIZ != null && C1823090xQu.LIZ != null) {
                        C1823090xQu.LJI = this.LIZ.LJIILL;
                    }
                    if (this.LIZ.LJIIIZ == XRStickerActionFrom.SELF.getValue()) {
                        XrRoomInfo xrRoomInfo2 = this.LIZIZ.LIZ;
                        if (this.LJ.LIZ != null && C1823090xQu.LIZ != null) {
                            c1823080xQtLIZJ = C1823090xQu.LIZJ(this.LIZ.LJIILL);
                        }
                        C1814980xDp.LJII(c1814980xDp, xrRoomInfo2, c1823080xQtLIZJ, false, this.LIZ.LJIIZILJ.LIZJ);
                    }
                    this.LJFF.proceed();
                }
            }

            {
                this.LIZJ = z;
                this.LIZLLL = this;
                this.LJ = c1822990xQkLIZLLL;
                this.LJFF = operator;
            }
        };
        this.LIZIZ = c0rsa;
        if (c1822990xQkLIZLLL.LJ == null && XrSuccessSetting.LIZIZ()) {
            if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null) {
                C1823090xQu.LJI = c1822970xQi.LJIILL;
            }
            operator.proceed();
        } else {
            InterfaceC691960QyN interfaceC691960QyN = c1822990xQkLIZLLL.LJ;
            if (interfaceC691960QyN != null) {
                interfaceC691960QyN.LJ(c0rsa);
            }
        }
        if (c1822970xQi.LJIIIZ == XRStickerActionFrom.SELF.getValue()) {
            XrRoomInfo xrRoomInfo = c1822350xPiLJ.LIZ;
            if (xrRoomInfo != null) {
                serverRoom = xrRoomInfo.LIZJ;
            }
            C1822630xQA.LIZ(c1822970xQi, serverRoom);
        }
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZJ(InterfaceC1822790xQQ interfaceC1822790xQQ, Reply reply) {
        C1823160xR1.LIZ(interfaceC1822790xQQ, reply);
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(operator, "operator");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleBusinessMessage effect: ");
        sb.append(c1823060xQr.LIZ.getEffectId());
        sb.append(", message: ");
        sb.append(c1823060xQr.LIZIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerSelectProcessor", StringBuilderCache.release(sb), 1);
        if (C0T7C.LIZ[c1823060xQr.LIZIZ.ordinal()] == 1) {
            LJI(operator, XRStickerReplyReason.UNSUPPORTED);
            this.LIZIZ = null;
            this.LIZ = true;
            operator.release();
        }
    }

    public final void LJI(InterfaceC1822790xQQ interfaceC1822790xQQ, XRStickerReplyReason xRStickerReplyReason) throws JSONException, NumberFormatException {
        ServerRoom serverRoom;
        String roomId;
        String str;
        String str2;
        C0G77 configure;
        String str3;
        C1823080xQt c1823080xQtLIZJ;
        XRStickerOpServiceWrapper xRStickerOpServiceWrapper;
        C1822990xQk c1822990xQkLIZLLL = interfaceC1822790xQQ.LIZLLL();
        C1822350xPi c1822350xPiLJ = interfaceC1822790xQQ.LJ();
        C1823170xR2 operation = interfaceC1822790xQQ.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        C1822970xQi c1822970xQi = (C1822970xQi) operation;
        if (c1822970xQi.LJIIIZ == XRStickerActionFrom.OTHER.getValue()) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failToUseSticker sticker: ");
            sb.append(c1822970xQi.LJIILL);
            sb.append(", replyReason: ");
            sb.append(xRStickerReplyReason);
            ServerRoom serverRoom2 = null;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerSelectProcessor", StringBuilderCache.release(sb), 1);
            XrRoomInfo xrRoomInfo = c1822350xPiLJ.LIZ;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null) {
                long j = Long.parseLong(roomId);
                String str4 = "";
                if (c1822990xQkLIZLLL.LIZ == null || C1823090xQu.LIZ == null || (str = C1823090xQu.LJI) == null) {
                    str = "";
                }
                Long l = c1822970xQi.LJIIL;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (c1822990xQkLIZLLL.LIZ != null && (xRStickerOpServiceWrapper = XRStickerOpServiceWrapper.LIZ) != null) {
                        XRStickerOpServiceWrapper.LIZ(xRStickerOpServiceWrapper, c1822970xQi.LIZIZ, j, c1822970xQi.LJIIJ, jLongValue, XRStickerReplyResult.REFUSE.getValue(), Integer.valueOf(xRStickerReplyReason.getValue()), c1822970xQi.LJIILLIIL, 64);
                    }
                    if (c1822990xQkLIZLLL.LIZ != null && XRStickerOpServiceWrapper.LIZ != null) {
                        long j2 = c1822970xQi.LIZIZ;
                        if (C1823090xQu.LIZ == null || (c1823080xQtLIZJ = C1823090xQu.LIZJ(str)) == null || (str2 = c1823080xQtLIZJ.LIZIZ) == null) {
                            str2 = "";
                        }
                        InterfaceC700130RRo interfaceC700130RRo = c1822990xQkLIZLLL.LIZLLL;
                        if (interfaceC700130RRo != null && (configure = interfaceC700130RRo.getConfigure()) != null && (str3 = configure.LIZ) != null) {
                            str4 = str3;
                        }
                        XRStickerOpServiceWrapper.LIZIZ(j2, j, str, str2, str4, CollectionsKt__CollectionsKt.emptyList(), XRStickerActionType.REPORT.getValue(), c1822970xQi.LJIIL);
                    }
                    if (c1822970xQi.LJIIIZ == XRStickerActionFrom.SELF.getValue()) {
                        XrRoomInfo xrRoomInfo2 = c1822350xPiLJ.LIZ;
                        if (xrRoomInfo2 != null) {
                            serverRoom2 = xrRoomInfo2.LIZJ;
                        }
                        C1822630xQA.LIZIZ(c1822970xQi, serverRoom2, Boolean.valueOf(c1822970xQi.LJIIZILJ.LIZIZ), false, Integer.valueOf(xRStickerReplyReason.getValue()));
                    }
                }
            } else {
                return;
            }
        }
        this.LIZ = true;
        interfaceC1822790xQQ.release();
    }
}
