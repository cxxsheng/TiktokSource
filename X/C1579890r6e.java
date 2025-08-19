package X;

import com.bytedance.android.livesdk.interactivity.api.asr.model.AnchorAudioResponse;
import com.bytedance.android.livesdk.interactivity.api.asr.model.SendAnchorAudioResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.ReplyRoomChannelMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelAccessMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelAssetMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelChatMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelDisbandMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelEmojiChatMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelGiftMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelInteractivityEmojiChatMessage;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelKickOutMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelRoleMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSecretCreateMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSecretStatusMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSocialGroupMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelStateMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSystemMessage__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.AccessChannelReplyResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.AccessChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelInviteMessageResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelSettingsSetResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.CreateChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.DisbandChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetChannelUserListResponse_UserInfo__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetChannelUserListResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.InviteChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.KickOutChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.QuitChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.syncdata.RoomChannelSettingsSyncData;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.syncdata.RoomChannelSettingsSyncData__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.model.GetCommentControlMessageResponse;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.model.UpdateCommentControlStatusResponse;
import com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse;
import com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.message.model.PlatformAdviseMessage;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.IntroGuideButton;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.LabelGroup;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.PoiInfo;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0r6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579890r6e extends AbstractC21246917ya {
    public static final C09TY LJ = new AbstractC21247017yb(0) { // from class: X.09TY
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C1579890r6e.LJFF;
        }
    };
    public static final C1579890r6e LJFF = new C1579890r6e();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{RoomChannelSettingsSyncData.class, C1579130r5Q.class, C1579370r5o.class, C1579530r64.class, C1579160r5T.class, C1579140r5R.class, C1579470r5y.class, C1579170r5U.class, C1580100r6z.class, C1580040r6t.class, C1579520r63.class, C1580190r78.class, C1579710r6M.class, C1580160r75.class, C1579150r5S.class, C1580000r6p.class, C1580070r6w.class, C1580030r6s.class, C1580090r6y.class, C1580140r73.class, C1580010r6q.class, C1578890r52.class, C1580020r6r.class, C1579400r5r.class, C1579830r6Y.class, C1578880r51.class, ShowEmojiListResponse.class, AnchorAudioResponse.class, C0A8H.class, SendAnchorAudioResponse.class, RoomChannelInteractivityEmojiChatMessage.class, GetCommentControlMessageResponse.class, C261880A7z.class, UpdateCommentControlStatusResponse.class, AnswerReviewMessage.class, PlatformAdviseMessage.class, C2443509b4.class, C2503909ko.class, IntroGuideButton.class, LabelGroup.class, PoiInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.RoomChannelSettingsSyncData", "webcast.im.RoomChannelSystemMessage", "webcast.im.RoomChannelAccessMessage", "webcast.im.RoomChannelSecretStatusMessage", "webcast.im.RoomSecretCreateMessage", "webcast.im.RoomChannelDisbandMessage", "webcast.im.RoomChannelGiftMessage", "webcast.im.RoomChannelKickOutMessage", "webcast.im.RoomChannelAssetMessage", "webcast.im.RoomChannelSaveGroupMessage", "webcast.im.RoomChannelRoleMessage", "webcast.im.RoomChannelChatMessage", "webcast.im.RoomChannelStateMessage", "webcast.im.RoomChannelEmojiChatMessage", "webcast.im.ReplyRoomChannelMessage", "webcast.api.room_channel.AccessChannelReplyResponse.ResponseData", "webcast.api.room_channel.ChannelInviteResponse.ResponseData", "webcast.api.room_channel.KickOutChannelResponse", "webcast.api.room_channel.GetChannelUserListResponse.ResponseData", "webcast.api.room_channel.GetChannelUserListResponse.UserInfo", "webcast.api.room_channel.ChannelInviteMessageResponse", "webcast.api.room_channel.QuitChannelResponse.ResponseData", "webcast.api.room_channel.ChannelSettingsSetResponse", "webcast.api.room_channel.CreateChannelResponse.ResponseData", "webcast.api.room_channel.AccessChannelResponse.ResponseData", "webcast.api.room_channel.DisbandChannelResponse.ResponseData", "webcast.api.show.ShowEmojiListResponse.ResponseData", "webcast.api.interaction.AnchorAudioResponse.ResponseData", "webcast.api.interaction.HistoryTextItem", "webcast.api.interaction.SendAnchorAudioResponse.ResponseData", "webcast.im.RoomChannelInteractiveEmojiChatMessage", "webcast.api.interaction.GetCommentControlMessageResponse.ResponseData", "webcast.api.interaction.GetCommentControlStatusResponse.ResponseData", "webcast.api.interaction.UpdateCommentControlStatusResponse.ResponseData", "webcast.im.AnswerReviewMessage", "webcast.im.PlatformAdviseMessage", "webcast.api.interaction.InteractionRelationResponse.ResponseData", "webcast.api.interaction.MarkUserResponse.ResponseData", "webcast.api.anchor.GetRoomIntroResponse.Data.IntroGuideButton", "webcast.api.anchor.GetRoomIntroResponse.Data.LabelGroup", "webcast.api.anchor.GetRoomIntroResponse.Data.PoiInfo"});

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
        RoomChannelSettingsSyncData__ProtoDecoder.Companion.getClass();
        RoomChannelSystemMessage__ProtoDecoder.Companion.getClass();
        RoomChannelAccessMessage__ProtoDecoder.Companion.getClass();
        RoomChannelSecretStatusMessage__ProtoDecoder.Companion.getClass();
        RoomChannelSecretCreateMessage__ProtoDecoder.Companion.getClass();
        RoomChannelDisbandMessage__ProtoDecoder.Companion.getClass();
        RoomChannelGiftMessage__ProtoDecoder.Companion.getClass();
        RoomChannelKickOutMessage__ProtoDecoder.Companion.getClass();
        RoomChannelAssetMessage__ProtoDecoder.Companion.getClass();
        RoomChannelSocialGroupMessage__ProtoDecoder.Companion.getClass();
        RoomChannelRoleMessage__ProtoDecoder.Companion.getClass();
        RoomChannelChatMessage__ProtoDecoder.Companion.getClass();
        RoomChannelStateMessage__ProtoDecoder.Companion.getClass();
        RoomChannelEmojiChatMessage__ProtoDecoder.Companion.getClass();
        ReplyRoomChannelMessage__ProtoDecoder.Companion.getClass();
        AccessChannelReplyResponse__ProtoDecoder.Companion.getClass();
        InviteChannelResponse__ProtoDecoder.Companion.getClass();
        KickOutChannelResponse__ProtoDecoder.Companion.getClass();
        GetChannelUserListResponse__ProtoDecoder.Companion.getClass();
        GetChannelUserListResponse_UserInfo__ProtoDecoder.Companion.getClass();
        ChannelInviteMessageResponse__ProtoDecoder.Companion.getClass();
        QuitChannelResponse__ProtoDecoder.Companion.getClass();
        ChannelSettingsSetResponse__ProtoDecoder.Companion.getClass();
        CreateChannelResponse__ProtoDecoder.Companion.getClass();
        AccessChannelResponse__ProtoDecoder.Companion.getClass();
        DisbandChannelResponse__ProtoDecoder.Companion.getClass();
        ShowEmojiListResponse__ProtoDecoder.Companion.getClass();
        IntroGuideButton.Companion.getClass();
        LabelGroup.Companion.getClass();
        PoiInfo.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(RoomChannelSettingsSyncData.class, RoomChannelSettingsSyncData__ProtoDecoder.META), TuplesKt.to(C1579130r5Q.class, RoomChannelSystemMessage__ProtoDecoder.META), TuplesKt.to(C1579370r5o.class, RoomChannelAccessMessage__ProtoDecoder.META), TuplesKt.to(C1579530r64.class, RoomChannelSecretStatusMessage__ProtoDecoder.META), TuplesKt.to(C1579160r5T.class, RoomChannelSecretCreateMessage__ProtoDecoder.META), TuplesKt.to(C1579140r5R.class, RoomChannelDisbandMessage__ProtoDecoder.META), TuplesKt.to(C1579470r5y.class, RoomChannelGiftMessage__ProtoDecoder.META), TuplesKt.to(C1579170r5U.class, RoomChannelKickOutMessage__ProtoDecoder.META), TuplesKt.to(C1580100r6z.class, RoomChannelAssetMessage__ProtoDecoder.META), TuplesKt.to(C1580040r6t.class, RoomChannelSocialGroupMessage__ProtoDecoder.META), TuplesKt.to(C1579520r63.class, RoomChannelRoleMessage__ProtoDecoder.META), TuplesKt.to(C1580190r78.class, RoomChannelChatMessage__ProtoDecoder.META), TuplesKt.to(C1579710r6M.class, RoomChannelStateMessage__ProtoDecoder.META), TuplesKt.to(C1580160r75.class, RoomChannelEmojiChatMessage__ProtoDecoder.META), TuplesKt.to(C1579150r5S.class, ReplyRoomChannelMessage__ProtoDecoder.META), TuplesKt.to(C1580000r6p.class, AccessChannelReplyResponse__ProtoDecoder.META), TuplesKt.to(C1580070r6w.class, InviteChannelResponse__ProtoDecoder.META), TuplesKt.to(C1580030r6s.class, KickOutChannelResponse__ProtoDecoder.META), TuplesKt.to(C1580090r6y.class, GetChannelUserListResponse__ProtoDecoder.META), TuplesKt.to(C1580140r73.class, GetChannelUserListResponse_UserInfo__ProtoDecoder.META), TuplesKt.to(C1580010r6q.class, ChannelInviteMessageResponse__ProtoDecoder.META), TuplesKt.to(C1578890r52.class, QuitChannelResponse__ProtoDecoder.META), TuplesKt.to(C1580020r6r.class, ChannelSettingsSetResponse__ProtoDecoder.META), TuplesKt.to(C1579400r5r.class, CreateChannelResponse__ProtoDecoder.META), TuplesKt.to(C1579830r6Y.class, AccessChannelResponse__ProtoDecoder.META), TuplesKt.to(C1578880r51.class, DisbandChannelResponse__ProtoDecoder.META), TuplesKt.to(ShowEmojiListResponse.class, ShowEmojiListResponse__ProtoDecoder.META), TuplesKt.to(AnchorAudioResponse.class, AnchorAudioResponse.g), TuplesKt.to(C0A8H.class, C0A8H.f), TuplesKt.to(SendAnchorAudioResponse.class, SendAnchorAudioResponse.g), TuplesKt.to(RoomChannelInteractivityEmojiChatMessage.class, RoomChannelInteractivityEmojiChatMessage.h), TuplesKt.to(GetCommentControlMessageResponse.class, GetCommentControlMessageResponse.c), TuplesKt.to(C261880A7z.class, C261880A7z.f), TuplesKt.to(UpdateCommentControlStatusResponse.class, UpdateCommentControlStatusResponse.c), TuplesKt.to(AnswerReviewMessage.class, AnswerReviewMessage.j), TuplesKt.to(PlatformAdviseMessage.class, PlatformAdviseMessage.g), TuplesKt.to(C2443509b4.class, C2443509b4.c), TuplesKt.to(C2503909ko.class, C2503909ko.b), TuplesKt.to(IntroGuideButton.class, IntroGuideButton.META), TuplesKt.to(LabelGroup.class, LabelGroup.META), TuplesKt.to(PoiInfo.class, PoiInfo.META));
    }
}
