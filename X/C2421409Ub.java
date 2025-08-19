package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.replay.paid.api.PublicPaidLiveTicketResponseData;
import com.bytedance.android.livesdk.interactivity.interactive.VSMessageBoardCommentLikeResponseData;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2421409Ub extends AbstractC21246917ya {
    public static final C09SM LJ;
    public static final C2421409Ub LJFF = new C2421409Ub();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ShowChatResponse.class, VSMessageBoardCommentLikeResponseData.class, PublicPaidLiveTicketResponseData.class, C09V5.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.show.ShowChatResponse.ResponseData", "webcast.api.activity.InteractThumbupResponse.Data", "webcast.api.room.PublicPaidLiveTicketResponse.Data", "webcast.api.room.TicketDetail"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09SM] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09SM
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2421409Ub.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        ShowChatResponse__ProtoDecoder.Companion.getClass();
        VSMessageBoardCommentLikeResponseData.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ShowChatResponse.class, ShowChatResponse__ProtoDecoder.META), TuplesKt.to(VSMessageBoardCommentLikeResponseData.class, VSMessageBoardCommentLikeResponseData.META), TuplesKt.to(PublicPaidLiveTicketResponseData.class, PublicPaidLiveTicketResponseData.e), TuplesKt.to(C09V5.class, C09V5.d));
    }
}
