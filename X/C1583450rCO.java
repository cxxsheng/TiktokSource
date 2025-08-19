package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalDanmakuItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalDanmakuItemList;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalEggItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalSyncData;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.EcomRedPacket;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.EggItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalSyncData;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.SpecialDanmakuPlay;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.PreviewHistoryResponseData;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelChatResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelInfo;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetSecretChatMsgResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChannelChatResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChatInfo;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChatMeta;
import com.bytedance.android.livesdk.interactivity.api.comment.data.AudioChatResult;
import com.bytedance.android.livesdk.interactivity.api.comment.data.InputPanelComponentSyncData;
import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.comment.data.PanelComponentItem;
import com.bytedance.android.livesdk.interactivity.api.comment.data.VideoCommentShareResponse;
import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationRequest;
import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationRequest__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationResponseData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationResult__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmojiResponse;
import com.bytedance.android.livesdk.interactivity.api.entity.RiskAdviseSyncData;
import com.bytedance.android.livesdk.interactivity.api.entity.RiskAdviseSyncData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.like.model.DoubleLikeDetail__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.like.model.DoubleLikeSyncData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AIClone;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AICloneConvItem;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AIClone__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudienceMsgOptPanelStub;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudienceMsgOptPanel__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.ChatEmojiGuideInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.ChatImageGuideInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FrequentChatInfo__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FusionEmojiBanList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FusionEmojiBanList__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.HighlightConfig__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.IInteractionInfoMessage;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.ImageGuideConf;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunction__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InteractionInfoResult;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MsgOptPanel;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MsgOptPanel__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OperateItem__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OptItem;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OptItem__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.RecommendShortcutEmoji;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.HistoryMentionChatResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.MentionUserData;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.MentionUserResponse;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.EmojiDetail;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FastChatInfo;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatSyncData;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.QuickChatSyncData__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0rCO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583450rCO extends AbstractC21246917ya {
    public static final C2418709Ta LJ = new AbstractC21247017yb(0) { // from class: X.09Ta
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C1583450rCO.LJFF;
        }
    };
    public static final C1583450rCO LJFF = new C1583450rCO();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1597420rYv.class, C1583890rD6.class, C260300A1x.class, InputFunction.class, AIClone.class, OptItem.class, FusionEmojiBanList.class, C1583490rCS.class, C1583550rCY.class, InputFunctionList.class, MsgOptPanel.class, C1583600rCd.class, C1583910rD8.class, C1581080r8Z.class, C1582990rBe.class, WordAssociationRequest.class, IntercomChangeSyncData.class, RiskAdviseSyncData.class, C1576720r1X.class, IInteractionInfoMessage.class, CarnivalDanmakuItem.class, CarnivalDanmakuItemList.class, CarnivalEggItem.class, ChatCarnivalMessage.class, ChatCarnivalSyncData.class, ChatItem.class, EcomRedPacket.class, EggItem.class, GeneralCarnivalMessage.class, GeneralCarnivalSyncData.class, SpecialDanmakuPlay.class, PreviewHistoryResponseData.class, ChannelChatResponse.class, ChannelInfo.class, GetSecretChatMsgResponse.class, SecretChannelChatResponse.class, SecretChatInfo.class, SecretChatMeta.class, AudioChatResult.class, InputPanelComponentSyncData.class, PanelComponentItem.class, VideoCommentShareResponse.class, FusionEmoji.class, FusionEmojiResponse.class, C1579840r6Z.class, AICloneConvItem.class, ChatEmojiGuideInfo.class, C2579609x1.class, ChatImageGuideInfo.class, ImageGuideConf.class, InteractionInfoResult.class, AudienceMsgOptPanelStub.class, LikeIconInfo.class, LikeIconList.class, MatchChatInfo.class, RecommendShortcutEmoji.class, C2467109es.class, MentionUserResponse.class, MentionUserData.class, FixedChatSyncData.class, FastChatInfo.class, C2569609vP.class, FixedChatInfo.class, EmojiDetail.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.DoubleLikeDetailV2", "webcast.im.DoubleLikeSyncData", "webcast.api.interaction.GetChatMentionMsgResponse.ResponseData", "webcast.data.ChatInputPanel.CarrierItem", "webcast.data.AIClone", "webcast.data.MsgOptPanel.OptItem", "webcast.data.FusionEmojiBanList", "webcast.data.MsgOptPanel", "webcast.data.HighlightConfig", "webcast.data.ChatInputPanel", "webcast.data.FrequentlyChatInfo", "webcast.data.AudienceMsgOptPanel.OptItem", "webcast.api.interaction.AssociationResult", "webcast.api.interaction.WordAssociationResponse.ResponseData", "webcast.api.interaction.WordAssociationRequest", "webcast.im.IntercomChangeSyncData", "webcast.im.RiskAdviseSyncData", "webcast.im.FastChatSyncData", "webcast.im.InteractionInfoMessage", "webcast.im.GeneralCarnivalMessage.CarnivalDanmakuItem", "webcast.im.GeneralCarnivalMessage.CarnivalDanmakuItemList", "webcast.im.GeneralCarnivalMessage.CarnivalEggItem", "webcast.im.ChatCarnivalMessage", "webcast.im.ChatCarnivalSyncData", "webcast.im.ChatItem", "webcast.im.GeneralCarnivalMessage.SpecialDanmakuPlay.EcomRedPacket", "webcast.im.EggItem", "webcast.im.GeneralCarnivalMessage", "webcast.im.GeneralCarnivalSyncData", "webcast.im.GeneralCarnivalMessage.SpecialDanmakuPlay", "webcast.im.PreviewHistoryResponse.ResponseData", "webcast.api.room_channel.ChannelChatResponse.ResponseData", "webcast.api.room.SecretChatResponse.ChannelInfo", "webcast.api.interaction.GetSecretChatMsgResponse.ResponseData", "webcast.api.room.SecretChatResponse.ResponseData", "webcast.api.room.SecretChatResponse.SecretChatInfo", "webcast.api.interaction.SecretChatMeta", "webcast.api.room.AudioChatResponse.ResponseData", "webcast.im.InputPanelComponentSyncData", "webcast.im.PanelComponentItem", "webcast.api.room.VideoShareResponse.ResponseData", "webcast.data.FusionEmoji", "webcast.api.interaction.FusionEmojiResponse", "webcast.api.interaction.FusionEmojiResponse.ResponseData", "webcast.data.AICloneConvItem", "webcast.data.ChatEmojiGuideInfo", "webcast.data.ChatEmojiGuideInfo.EmojiGuideConf", "webcast.data.ChatImageGuideInfo", "webcast.data.ChatImageGuideInfo.ImageGuideConf", "webcast.api.room.RoomInteractionInfoResponse.ResponseData", "webcast.data.AudienceMsgOptPanel", "webcast.data.LikeIconInfo", "webcast.data.LikeIconInfo.IconList", "webcast.data.MatchChatInfo", "webcast.data.RecommendShortcutEmoji", "webcast.data.RecommendShortcutEmoji.EmojiItem", "webcast.api.interaction.GetChatMentionListResponse.ResponseData", "webcast.api.interaction.GetChatMentionListResponse.UserDataMeta", "webcast.im.FixedChatSyncData", "webcast.im.FastChatInfo", "webcast.im.FastChatInfo.FastChatDetail", "webcast.im.FixedChatInfo", "webcast.im.FixedChatInfo.EmojiDetail"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        DoubleLikeDetail__ProtoDecoder.Companion.getClass();
        DoubleLikeSyncData__ProtoDecoder.Companion.getClass();
        HistoryMentionChatResponse__ProtoDecoder.Companion.getClass();
        InputFunction__ProtoDecoder.Companion.getClass();
        AIClone__ProtoDecoder.Companion.getClass();
        OptItem__ProtoDecoder.Companion.getClass();
        FusionEmojiBanList__ProtoDecoder.Companion.getClass();
        AudienceMsgOptPanel__ProtoDecoder.Companion.getClass();
        HighlightConfig__ProtoDecoder.Companion.getClass();
        InputFunctionList__ProtoDecoder.Companion.getClass();
        MsgOptPanel__ProtoDecoder.Companion.getClass();
        FrequentChatInfo__ProtoDecoder.Companion.getClass();
        OperateItem__ProtoDecoder.Companion.getClass();
        WordAssociationResult__ProtoDecoder.Companion.getClass();
        WordAssociationResponseData__ProtoDecoder.Companion.getClass();
        WordAssociationRequest__ProtoDecoder.Companion.getClass();
        IntercomChangeSyncData__ProtoDecoder.Companion.getClass();
        RiskAdviseSyncData__ProtoDecoder.Companion.getClass();
        QuickChatSyncData__ProtoDecoder.Companion.getClass();
        IInteractionInfoMessage.Companion.getClass();
        InputPanelComponentSyncData.Companion.getClass();
        AICloneConvItem.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C1597420rYv.class, DoubleLikeDetail__ProtoDecoder.META), TuplesKt.to(C1583890rD6.class, DoubleLikeSyncData__ProtoDecoder.META), TuplesKt.to(C260300A1x.class, HistoryMentionChatResponse__ProtoDecoder.META), TuplesKt.to(InputFunction.class, InputFunction__ProtoDecoder.META), TuplesKt.to(AIClone.class, AIClone__ProtoDecoder.META), TuplesKt.to(OptItem.class, OptItem__ProtoDecoder.META), TuplesKt.to(FusionEmojiBanList.class, FusionEmojiBanList__ProtoDecoder.META), TuplesKt.to(C1583490rCS.class, AudienceMsgOptPanel__ProtoDecoder.META), TuplesKt.to(C1583550rCY.class, HighlightConfig__ProtoDecoder.META), TuplesKt.to(InputFunctionList.class, InputFunctionList__ProtoDecoder.META), TuplesKt.to(MsgOptPanel.class, MsgOptPanel__ProtoDecoder.META), TuplesKt.to(C1583600rCd.class, FrequentChatInfo__ProtoDecoder.META), TuplesKt.to(C1583910rD8.class, OperateItem__ProtoDecoder.META), TuplesKt.to(C1581080r8Z.class, WordAssociationResult__ProtoDecoder.META), TuplesKt.to(C1582990rBe.class, WordAssociationResponseData__ProtoDecoder.META), TuplesKt.to(WordAssociationRequest.class, WordAssociationRequest__ProtoDecoder.META), TuplesKt.to(IntercomChangeSyncData.class, IntercomChangeSyncData__ProtoDecoder.META), TuplesKt.to(RiskAdviseSyncData.class, RiskAdviseSyncData__ProtoDecoder.META), TuplesKt.to(C1576720r1X.class, QuickChatSyncData__ProtoDecoder.META), TuplesKt.to(IInteractionInfoMessage.class, IInteractionInfoMessage.Companion.LJI), TuplesKt.to(CarnivalDanmakuItem.class, CarnivalDanmakuItem.h), TuplesKt.to(CarnivalDanmakuItemList.class, CarnivalDanmakuItemList.c), TuplesKt.to(CarnivalEggItem.class, CarnivalEggItem.h), TuplesKt.to(ChatCarnivalMessage.class, ChatCarnivalMessage.D), TuplesKt.to(ChatCarnivalSyncData.class, ChatCarnivalSyncData.c), TuplesKt.to(ChatItem.class, ChatItem.i), TuplesKt.to(EcomRedPacket.class, EcomRedPacket.d), TuplesKt.to(EggItem.class, EggItem.g), TuplesKt.to(GeneralCarnivalMessage.class, GeneralCarnivalMessage.B), TuplesKt.to(GeneralCarnivalSyncData.class, GeneralCarnivalSyncData.c), TuplesKt.to(SpecialDanmakuPlay.class, SpecialDanmakuPlay.d), TuplesKt.to(PreviewHistoryResponseData.class, PreviewHistoryResponseData.c), TuplesKt.to(ChannelChatResponse.class, ChannelChatResponse.j), TuplesKt.to(ChannelInfo.class, ChannelInfo.e), TuplesKt.to(GetSecretChatMsgResponse.class, GetSecretChatMsgResponse.c), TuplesKt.to(SecretChannelChatResponse.class, SecretChannelChatResponse.d), TuplesKt.to(SecretChatInfo.class, SecretChatInfo.f), TuplesKt.to(SecretChatMeta.class, SecretChatMeta.h), TuplesKt.to(AudioChatResult.class, AudioChatResult.g), TuplesKt.to(InputPanelComponentSyncData.class, InputPanelComponentSyncData.META), TuplesKt.to(PanelComponentItem.class, PanelComponentItem.h), TuplesKt.to(VideoCommentShareResponse.class, VideoCommentShareResponse.k), TuplesKt.to(FusionEmoji.class, FusionEmoji.i), TuplesKt.to(FusionEmojiResponse.class, FusionEmojiResponse.c), TuplesKt.to(C1579840r6Z.class, C1579840r6Z.j), TuplesKt.to(AICloneConvItem.class, AICloneConvItem.META), TuplesKt.to(ChatEmojiGuideInfo.class, ChatEmojiGuideInfo.c), TuplesKt.to(C2579609x1.class, C2579609x1.f), TuplesKt.to(ChatImageGuideInfo.class, ChatImageGuideInfo.c), TuplesKt.to(ImageGuideConf.class, ImageGuideConf.h), TuplesKt.to(InteractionInfoResult.class, InteractionInfoResult.n), TuplesKt.to(AudienceMsgOptPanelStub.class, AudienceMsgOptPanelStub.c), TuplesKt.to(LikeIconInfo.class, LikeIconInfo.d), TuplesKt.to(LikeIconList.class, LikeIconList.c), TuplesKt.to(MatchChatInfo.class, MatchChatInfo.g), TuplesKt.to(RecommendShortcutEmoji.class, RecommendShortcutEmoji.c), TuplesKt.to(C2467109es.class, C2467109es.d), TuplesKt.to(MentionUserResponse.class, MentionUserResponse.d), TuplesKt.to(MentionUserData.class, MentionUserData.d), TuplesKt.to(FixedChatSyncData.class, FixedChatSyncData.e), TuplesKt.to(FastChatInfo.class, FastChatInfo.e), TuplesKt.to(C2569609vP.class, C2569609vP.d), TuplesKt.to(FixedChatInfo.class, FixedChatInfo.h), TuplesKt.to(EmojiDetail.class, EmojiDetail.d));
    }
}
