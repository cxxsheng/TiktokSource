package X;

import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.XRStickerOpServiceWrapper;
import com.bytedance.android.xr.interaction.model.OpSendState;
import com.bytedance.android.xr.interaction.model.OperationRequest;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.interaction.model.ReplyMessage;
import com.bytedance.android.xr.interaction.model.XRStickerActionType;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.android.xr.interaction.model.XRStickerReplyReason;
import com.bytedance.android.xr.interaction.model.XRStickerReplyResult;
import com.bytedance.android.xr.interaction.model.XRStickerState;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0xQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822870xQY implements InterfaceC1823070xQs {
    public boolean LIZ;
    public RunnableC1822860xQX LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1823070xQs
    public final void LJ() {
        this.LIZ = true;
    }

    @Override // X.InterfaceC1823070xQs
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZIZ(InterfaceC1822790xQQ operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        LJI(operator, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0xQX, java.lang.Runnable] */
    @Override // X.InterfaceC1823070xQs
    public final void LJFF(final InterfaceC1822790xQQ operator) {
        Map<Long, Pair<String, Integer>> map;
        Intrinsics.checkNotNullParameter(operator, "operator");
        C1822990xQk c1822990xQkLIZLLL = operator.LIZLLL();
        C1823170xR2 operation = operator.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        C1822970xQi c1822970xQi = (C1822970xQi) operation;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deal sticker: ");
        sb.append(c1822970xQi.LJIILL);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerLoadingProcessor", StringBuilderCache.release(sb), 1);
        if (c1822970xQi.LJIIJJI == XRStickerActionType.USE.getValue()) {
            LJII(operator, c1822970xQi.LJIILL, XRStickerState.LOADING);
        } else {
            LJII(operator, c1822970xQi.LJIILL, XRStickerState.UN_CHECKED);
        }
        Long l = c1822990xQkLIZLLL.LJII;
        if (l != null) {
            long jLongValue = l.longValue();
            if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null && (map = C1823090xQu.LJFF) != null) {
                map.put(Long.valueOf(jLongValue), TuplesKt.to(c1822970xQi.LJIILL, Integer.valueOf(c1822970xQi.LJIIJJI)));
            }
        }
        this.LIZJ = true;
        ?? r3 = new Runnable() { // from class: X.0xQX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, NumberFormatException {
                ServerRoom serverRoom;
                ServerRoom serverRoom2;
                String roomId;
                long j;
                String str;
                Long lValueOf;
                ServerRoomParticipant serverRoomParticipantLJFF;
                C0G77 configure;
                String str2;
                C1823080xQt c1823080xQtLIZJ;
                ServerRoom serverRoom3;
                String roomId2;
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerLoadingProcessor", "timeOut 15s and loadingTimeoutRunnable", 1);
                C1822870xQY c1822870xQY = this.a;
                InterfaceC1822790xQQ interfaceC1822790xQQ = operator;
                c1822870xQY.getClass();
                C1822350xPi c1822350xPiLJ = interfaceC1822790xQQ.LJ();
                C1822990xQk c1822990xQkLIZLLL2 = interfaceC1822790xQQ.LIZLLL();
                C1823170xR2 operation2 = interfaceC1822790xQQ.getOperation();
                Intrinsics.checkNotNull(operation2, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
                C1822970xQi c1822970xQi2 = (C1822970xQi) operation2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadingTimeOut sticker: ");
                sb2.append(c1822970xQi2.LJIILL);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerLoadingProcessor", StringBuilderCache.release(sb2), 1);
                long j2 = -1;
                if (c1822970xQi2.LJIIJJI == XRStickerActionType.USE.getValue() && c1822990xQkLIZLLL2.LIZ != null && XRStickerOpServiceWrapper.LIZ != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    XrRoomInfo xrRoomInfo = c1822350xPiLJ.LIZ;
                    if (xrRoomInfo != null && (serverRoom3 = xrRoomInfo.LIZJ) != null && (roomId2 = serverRoom3.getRoomId()) != null) {
                        j = Long.parseLong(roomId2);
                    } else {
                        j = -1;
                    }
                    String str3 = c1822970xQi2.LJIILL;
                    String str4 = "";
                    if (c1822990xQkLIZLLL2.LIZ == null || C1823090xQu.LIZ == null || (c1823080xQtLIZJ = C1823090xQu.LIZJ(str3)) == null || (str = c1823080xQtLIZJ.LIZIZ) == null) {
                        str = "";
                    }
                    InterfaceC700130RRo interfaceC700130RRo = c1822990xQkLIZLLL2.LIZLLL;
                    if (interfaceC700130RRo != null && (configure = interfaceC700130RRo.getConfigure()) != null && (str2 = configure.LIZ) != null) {
                        str4 = str2;
                    }
                    XrRoomInfo xrRoomInfo2 = c1822350xPiLJ.LIZ;
                    if (xrRoomInfo2 != null && (serverRoomParticipantLJFF = xrRoomInfo2.LJFF()) != null) {
                        lValueOf = Long.valueOf(serverRoomParticipantLJFF.getUserImUid());
                    } else {
                        lValueOf = null;
                    }
                    XRStickerOpServiceWrapper.LIZJ(jCurrentTimeMillis, j, str3, str, str4, CollectionsKt__CollectionsKt.listOfNotNull(lValueOf), XRStickerActionType.CANCEL.getValue(), null);
                }
                XrRoomInfo xrRoomInfo3 = c1822350xPiLJ.LIZ;
                if (xrRoomInfo3 != null) {
                    serverRoom = xrRoomInfo3.LIZJ;
                } else {
                    serverRoom = null;
                }
                C1822630xQA.LIZIZ(c1822970xQi2, serverRoom, null, false, Integer.valueOf(XRStickerReplyReason.TIMEOUT.getValue()));
                XrRoomInfo xrRoomInfo4 = c1822350xPiLJ.LIZ;
                if (xrRoomInfo4 != null && (serverRoom2 = xrRoomInfo4.LIZJ) != null && (roomId = serverRoom2.getRoomId()) != null) {
                    j2 = Long.parseLong(roomId);
                }
                C1822740xQL.LIZIZ(new OperationRequest(j2, c1822970xQi2.LIZIZ, 1, XRStickerBusinessMethod.OTHER.getValue(), CollectionsKt__CollectionsKt.emptyList(), ""), OpSendState.TIMEOUT, null, 12);
                c1822870xQY.LJI(interfaceC1822790xQQ, true, null);
            }
        };
        XQContext.INSTANCE.getMainHandler().postDelayed(r3, 15000L);
        this.LIZIZ = r3;
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) {
        Intrinsics.checkNotNullParameter(operator, "operator");
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZJ(InterfaceC1822790xQQ operator, Reply replyNotify) throws JSONException {
        XRStickerState xRStickerState;
        Object objFromJson;
        ReplyMessage replyMessage;
        C1823080xQt c1823080xQtLIZJ;
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(replyNotify, "replyNotify");
        C1822350xPi c1822350xPiLJ = operator.LJ();
        C1822990xQk c1822990xQkLIZLLL = operator.LIZLLL();
        C1823170xR2 operation = operator.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        C1822970xQi c1822970xQi = (C1822970xQi) operation;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleReply reply_seq_id: ");
        sb.append(replyNotify.getReplySequenceId());
        sb.append(", reply_result: ");
        sb.append(replyNotify.getReplyResult());
        sb.append(", currentSeqId: ");
        sb.append(operator.getOperation().LIZIZ);
        ServerRoom serverRoom = null;
        boolean z = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerLoadingProcessor", StringBuilderCache.release(sb), 1);
        if (replyNotify.getReplySequenceId() == operator.getOperation().LIZIZ && !operator.LIZIZ()) {
            int i = c1822970xQi.LJIIJJI;
            XRStickerActionType xRStickerActionType = XRStickerActionType.USE;
            if (i == xRStickerActionType.getValue() && replyNotify.getReplyResult() == XRStickerReplyResult.APPLY.getValue()) {
                xRStickerState = XRStickerState.CHECKED;
            } else if (c1822970xQi.LJIIJJI == XRStickerActionType.CANCEL.getValue() && replyNotify.getReplyResult() == XRStickerReplyResult.APPLY.getValue()) {
                xRStickerState = XRStickerState.UN_CHECKED;
            } else {
                xRStickerState = null;
            }
            if (c1822970xQi.LJIIJJI == xRStickerActionType.getValue() && replyNotify.getReplyResult() == XRStickerReplyResult.APPLY.getValue()) {
                XrRoomInfo xrRoomInfo = c1822350xPiLJ.LIZ;
                String str = c1822970xQi.LJIILL;
                C1814980xDp c1814980xDp = C1814980xDp.LIZ;
                if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null) {
                    c1823080xQtLIZJ = C1823090xQu.LIZJ(str);
                } else {
                    c1823080xQtLIZJ = null;
                }
                C1814980xDp.LJII(c1814980xDp, xrRoomInfo, c1823080xQtLIZJ, true, c1822970xQi.LJIIZILJ.LIZJ);
            }
            try {
                objFromJson = new Gson().fromJson(replyNotify.getData(), ReplyMessage.class);
                replyMessage = (ReplyMessage) objFromJson;
                if (Intrinsics.areEqual(c1822970xQi.LJIILL, GeckoXAdapter.INVALID_BUCKET_ID) && replyMessage.getCheckPanelResult() != null) {
                    C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                    XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ != null) {
                        xrRoomInfoLIZJ.LJIIL = replyMessage.getCheckPanelResult();
                    }
                    XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ2 != null) {
                        xrRoomInfoLIZJ2.LJIILIIL = Boolean.TRUE;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.int1.cha5.pro13.sti49", "hrep2", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (Intrinsics.areEqual(c1822970xQi.LJIILL, GeckoXAdapter.INVALID_BUCKET_ID)) {
                return;
            }
            Integer failReason = replyMessage.getFailReason();
            int value = XRStickerReplyReason.UNSUPPORTED.getValue();
            if (failReason != null && failReason.intValue() == value) {
                XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb7b, ToastType.TYPE_INSTANT, null, 9);
            } else {
                XRStickerReplyReason.FAIL.getValue();
                if (failReason != null) {
                    failReason.intValue();
                }
            }
            ReplyMessage replyMessage2 = (ReplyMessage) objFromJson;
            XrRoomInfo xrRoomInfo2 = c1822350xPiLJ.LIZ;
            if (xrRoomInfo2 != null) {
                serverRoom = xrRoomInfo2.LIZJ;
            }
            Boolean boolValueOf = Boolean.valueOf(c1822970xQi.LJIIZILJ.LIZIZ);
            if (replyNotify.getReplyResult() != XRStickerReplyResult.APPLY.getValue()) {
                z = false;
            }
            C1822630xQA.LIZIZ(c1822970xQi, serverRoom, boolValueOf, z, replyMessage2.getFailReason());
            LJI(operator, false, xRStickerState);
        }
    }

    public final void LJII(InterfaceC1822790xQQ interfaceC1822790xQQ, String str, XRStickerState xRStickerState) {
        C1823080xQt c1823080xQt;
        Map<String, C1823080xQt> map;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            C1822990xQk c1822990xQkLIZLLL = interfaceC1822790xQQ.LIZLLL();
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateStickerViewDelegate sticker: ");
            sb.append(str);
            sb.append(", state: ");
            sb.append(xRStickerState);
            Map<String, InterfaceC1823150xR0> mapInvoke = null;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerLoadingProcessor", StringBuilderCache.release(sb), 1);
            if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null && (map = C1823090xQu.LIZJ) != null) {
                c1823080xQt = (C1823080xQt) ((LinkedHashMap) map).get(str);
            } else {
                c1823080xQt = null;
            }
            Function0<? extends Map<String, InterfaceC1823150xR0>> function0 = c1822990xQkLIZLLL.LJFF;
            if (function0 != null) {
                mapInvoke = function0.invoke();
            }
            if (c1823080xQt != null && mapInvoke != null) {
                Iterator<Map.Entry<String, InterfaceC1823150xR0>> it = mapInvoke.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().Ee(c1823080xQt.LIZLLL, c1823080xQt.LIZJ, xRStickerState);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.InterfaceC1822790xQQ r19, boolean r20, com.bytedance.android.xr.interaction.model.XRStickerState r21) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1822870xQY.LJI(X.0xQQ, boolean, com.bytedance.android.xr.interaction.model.XRStickerState):void");
    }
}
