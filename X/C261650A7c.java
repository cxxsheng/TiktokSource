package X;

import com.bytedance.android.livesdk.interactivity.like.api.DiggIconResult__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.like.api.DiggResult__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.ChatHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.ChatHighlightResponseData;
import com.bytedance.android.livesdk.interactivity.pin.business.common.api.CommonPictureTextHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.common.api.CommonPictureTextHighlightResponse;
import com.bytedance.android.livesdk.interactivity.pin.business.im.api.ImHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.im.api.ImHighlightResponseData;
import com.bytedance.android.livesdk.interactivity.pin.business.microapp.api.MicroAppHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.microapp.api.MicroAppHighlightResponseData;
import com.bytedance.android.livesdk.interactivity.pin.business.qa.api.AnswerHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.qa.api.AnswerHighlightResponseData;
import com.bytedance.android.livesdk.interactivity.pin.business.video.api.VideoHighlightResponseData;
import com.bytedance.android.livesdk.interactivity.virtualinteract.model.CreateActorResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.virtualinteract.model.InteractionCommandResponse__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0A7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261650A7c extends AbstractC21246917ya {
    public static final C2418009St LJ;
    public static final C261650A7c LJFF = new C261650A7c();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C261750A7m.class, C261730A7k.class, C261770A7o.class, C261790A7q.class, ChatHighlightRequest.class, ChatHighlightResponseData.class, CommonPictureTextHighlightRequest.class, CommonPictureTextHighlightResponse.class, ImHighlightRequest.class, ImHighlightResponseData.class, MicroAppHighlightRequest.class, MicroAppHighlightResponseData.class, AnswerHighlightRequest.class, AnswerHighlightResponseData.class, VideoHighlightResponseData.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.room.LikeResponse.LikeResponseData", "webcast.api.room.GetLikeIconListResponse.ResponseData", "webcast.api.anchor.VirtualGameUserCommandResponse.Data", "webcast.api.anchor.VirtualGameCreateActorResponse.Data", "webcast.api.room.ChatHighlightRequest", "webcast.api.room.ChatHighlightResponse.Response", "webcast.api.room.CommonPictureTextHighlightRequest", "webcast.api.room.CommonPictureTextHighlightResponse.Response", "webcast.api.room.ImCommonHighlightRequest", "webcast.api.room.ImCommonHighlightResponse.Response", "webcast.api.room.MicroAppHighlightRequest", "webcast.api.room.MicroAppHighlightResponse.Response", "webcast.api.room.AnswerHighlightRequest", "webcast.api.room.AnswerHighlightResponse.Response", "webcast.api.room.VideoHighlightResponse.Response"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09St] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09St
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C261650A7c.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        DiggResult__ProtoDecoder.Companion.getClass();
        DiggIconResult__ProtoDecoder.Companion.getClass();
        InteractionCommandResponse__ProtoDecoder.Companion.getClass();
        CreateActorResponse__ProtoDecoder.Companion.getClass();
        ChatHighlightRequest.Companion.getClass();
        ChatHighlightResponseData.Companion.getClass();
        CommonPictureTextHighlightRequest.Companion.getClass();
        CommonPictureTextHighlightResponse.Companion.getClass();
        ImHighlightRequest.Companion.getClass();
        ImHighlightResponseData.Companion.getClass();
        MicroAppHighlightRequest.Companion.getClass();
        MicroAppHighlightResponseData.Companion.getClass();
        AnswerHighlightRequest.Companion.getClass();
        AnswerHighlightResponseData.Companion.getClass();
        VideoHighlightResponseData.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C261750A7m.class, DiggResult__ProtoDecoder.META), TuplesKt.to(C261730A7k.class, DiggIconResult__ProtoDecoder.META), TuplesKt.to(C261770A7o.class, InteractionCommandResponse__ProtoDecoder.META), TuplesKt.to(C261790A7q.class, CreateActorResponse__ProtoDecoder.META), TuplesKt.to(ChatHighlightRequest.class, ChatHighlightRequest.META), TuplesKt.to(ChatHighlightResponseData.class, ChatHighlightResponseData.META), TuplesKt.to(CommonPictureTextHighlightRequest.class, CommonPictureTextHighlightRequest.META), TuplesKt.to(CommonPictureTextHighlightResponse.class, CommonPictureTextHighlightResponse.META), TuplesKt.to(ImHighlightRequest.class, ImHighlightRequest.META), TuplesKt.to(ImHighlightResponseData.class, ImHighlightResponseData.META), TuplesKt.to(MicroAppHighlightRequest.class, MicroAppHighlightRequest.META), TuplesKt.to(MicroAppHighlightResponseData.class, MicroAppHighlightResponseData.META), TuplesKt.to(AnswerHighlightRequest.class, AnswerHighlightRequest.META), TuplesKt.to(AnswerHighlightResponseData.class, AnswerHighlightResponseData.META), TuplesKt.to(VideoHighlightResponseData.class, VideoHighlightResponseData.META));
    }
}
