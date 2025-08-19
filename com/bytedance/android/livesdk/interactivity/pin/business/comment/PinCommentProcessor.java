package com.bytedance.android.livesdk.interactivity.pin.business.comment;

import X.C0AOS;
import X.C1585780rG9;
import X.C1594770rUe;
import X.C1594800rUh;
import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595160rVH;
import X.C1595290rVU;
import X.C1595300rVV;
import X.C2496909jg;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595370rVc;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.ChatHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.PinCommentApi;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinCommentProcessor extends BasePinProcessor {
    public PinCommentProcessor() {
        super("PinCommentProcessor", PinType.Comment);
    }

    @Override // X.InterfaceC1595400rVf
    public final Integer LJIILJJIL() {
        return 2;
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595370rVc LJIIJJI(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.commentData;
    }

    @Override // X.InterfaceC1595400rVf
    public final boolean LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return LJIJ(item);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final InterfaceC1595330rVY LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PinCommentPSHighlightView(context);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.pin.container.BasePinProcessor, X.InterfaceC1595400rVf
    public final String LJIIIZ(AnswerReviewMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(message.h);
    }

    @Override // X.InterfaceC1595400rVf
    public final InterfaceC1595330rVY LJIILL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1594800rUh(context);
    }

    @Override // X.InterfaceC1595400rVf
    public final String LIZ(HighlightItem item) {
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        C2496909jg c2496909jg = item.commentData;
        if (c2496909jg == null || (string = Long.valueOf(c2496909jg.g).toString()) == null) {
            return "0";
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595300rVV> LJIIIIZZ(C1595140rVF<?> unpinEvent) {
        Intrinsics.checkNotNullParameter(unpinEvent, "unpinEvent");
        RoomContext roomContextLJIIZILJ = LJIIZILJ();
        if (roomContextLJIIZILJ == null || !(unpinEvent instanceof C1594770rUe)) {
            return null;
        }
        C2496909jg c2496909jg = (C2496909jg) unpinEvent.LIZIZ;
        ChatHighlightRequest chatHighlightRequest = new ChatHighlightRequest();
        String str = c2496909jg.a;
        if (str == null) {
            str = "comment_highlight";
        }
        chatHighlightRequest.scene = str;
        chatHighlightRequest.actionType = 2;
        chatHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        String str2 = c2496909jg.c;
        if (str2 == null) {
            str2 = "";
        }
        chatHighlightRequest.content = str2;
        chatHighlightRequest.msgId = c2496909jg.g;
        String strLIZ = c2496909jg.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getCommenterId(...)");
        chatHighlightRequest.setCommenterId(strLIZ);
        chatHighlightRequest.commenterNickname = c2496909jg.d;
        chatHighlightRequest.chatId = c2496909jg.b;
        chatHighlightRequest.preId = c2496909jg.h;
        PinCommentApi.LIZ.getClass();
        return C1595160rVH.LIZ().pin(chatHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(280), 35));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1595400rVf
    public final Observable<C1595290rVU> LJFF(C1595150rVG<?> pinEvent) {
        String str;
        Intrinsics.checkNotNullParameter(pinEvent, "pinEvent");
        RoomContext roomContextLJIIZILJ = LJIIZILJ();
        if (roomContextLJIIZILJ == null || !(pinEvent instanceof C1585780rG9)) {
            return null;
        }
        C0AOS c0aos = (C0AOS) pinEvent.LIZIZ;
        ChatHighlightRequest chatHighlightRequest = new ChatHighlightRequest();
        String str2 = c0aos.LJIIIIZZ;
        if (str2 != null && str2.length() != 0) {
            str = c0aos.LJIIIIZZ;
        } else {
            str = "comment_highlight";
        }
        chatHighlightRequest.scene = str;
        chatHighlightRequest.actionType = 1;
        chatHighlightRequest.preId = c0aos.LIZIZ;
        chatHighlightRequest.roomId = roomContextLJIIZILJ.getRoom().getValue().getRoomId();
        String str3 = c0aos.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        chatHighlightRequest.content = str3;
        chatHighlightRequest.msgId = c0aos.LIZJ;
        String strLIZ = c0aos.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getCommenterId(...)");
        chatHighlightRequest.setCommenterId(strLIZ);
        chatHighlightRequest.commenterNickname = c0aos.LIZLLL;
        chatHighlightRequest.chatId = c0aos.LIZIZ;
        chatHighlightRequest.contentType = c0aos.LJIIIZ;
        PinCommentApi.LIZ.getClass();
        return C1595160rVH.LIZ().pin(chatHighlightRequest.toRequestFieldMap()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(279), 35));
    }
}
