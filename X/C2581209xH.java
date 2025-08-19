package X;

import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatListResponseData;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.RecommendChatResponseData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.comment.highlight.GetHighlightResponse;
import com.bytedance.android.livesdk.interactivity.comment.highlight.HighlightData;
import com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ShareData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareResponseData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.ChatOptionResponse;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.GetChatOptionPanelStatusResponse;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2581209xH extends AbstractC21246917ya {
    public static final C09SN LJ;
    public static final C2581209xH LJFF = new C2581209xH();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2581809xN.class, C2582009xP.class, C2581609xL.class, C2581409xJ.class, C2582309xS.class, C2443709b6.class, FrequentChatListResponseData.class, C2470309fO.class, GetHighlightResponse.class, HighlightData.class, ChatOptionResponse.class, GetChatOptionPanelStatusResponse.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.interaction.GetRecommendContentResponse.ResponseData", "webcast.api.interaction.ItemShareResponse.ResponseData", "webcast.api.interaction.ItemShareListResponse.ResponseData", "webcast.api.interaction.ItemShareListResponse.ShareData", "webcast.api.interaction.ItemShareListResponse.ItemInfo", "webcast.api.interaction.AddFrequentlyChatContentResponse.ResponseData", "webcast.api.interaction.GetFrequentlyChatContentResponse.ResponseData", "webcast.api.interaction.GetFrequentlyChatContentResponse.ContentMeta", "webcast.ugm.api.webcast_replay_biz.GetHighlightResponse.ResponseData", "webcast.ugm.api.webcast_replay_biz.HighlightUrl", "webcast.api.interaction.ChatOptionResponse.ResponseData", "webcast.api.interaction.GetChatOptionPanelStatusResponse"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09SN] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09SN
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2581209xH.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        RecommendChatResponseData__ProtoDecoder.Companion.getClass();
        ItemShareResponseData__ProtoDecoder.Companion.getClass();
        ItemShareListResponseData__ProtoDecoder.Companion.getClass();
        ItemShareListResponseData_ShareData__ProtoDecoder.Companion.getClass();
        ItemShareListResponseData_ItemInfo__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2581809xN.class, RecommendChatResponseData__ProtoDecoder.META), TuplesKt.to(C2582009xP.class, ItemShareResponseData__ProtoDecoder.META), TuplesKt.to(C2581609xL.class, ItemShareListResponseData__ProtoDecoder.META), TuplesKt.to(C2581409xJ.class, ItemShareListResponseData_ShareData__ProtoDecoder.META), TuplesKt.to(C2582309xS.class, ItemShareListResponseData_ItemInfo__ProtoDecoder.META), TuplesKt.to(C2443709b6.class, C2443709b6.c), TuplesKt.to(FrequentChatListResponseData.class, FrequentChatListResponseData.d), TuplesKt.to(C2470309fO.class, C2470309fO.d), TuplesKt.to(GetHighlightResponse.class, GetHighlightResponse.c), TuplesKt.to(HighlightData.class, HighlightData.j), TuplesKt.to(ChatOptionResponse.class, ChatOptionResponse.g), TuplesKt.to(GetChatOptionPanelStatusResponse.class, GetChatOptionPanelStatusResponse.d));
    }
}
