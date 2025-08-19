package com.bytedance.android.live.liveinteract.plantform.api;

import X.AbstractC19783912Ly;
import X.C0A2M;
import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LayoutConfigResponseData;
import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyListData;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingUserList;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILockPositionData;
import com.bytedance.android.livesdk.chatroom.model.IWaitingListResult;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.OrderSingGenStreamInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.CheckChatMatchPermissionResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleOpenResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetMVListResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetMVTabListResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.KickOutResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.bytedance.android.livesdk.message.linker.ILinkerChangePlayModeContent;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.rank.model.LinkerRankListResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes52.dex */
public interface LinkApi {
    public static final /* synthetic */ int LIZ = 0;

    @GET("/webcast/linkmic_audience/apply_stash/")
    Single<AbstractC19783912Ly> applyStash(@Query("room_id") long j, @Query("action") int i, @Query("apply_type") int i2);

    @GET("/webcast/linkmic_profit/audio_subtitle_open/")
    Observable<C12M5<IAudioSubtitleOpenResponse>> audioSubtitleOpen(@Query("room_id") long j, @Query("subtitle_style") int i, @Query("x") float f, @Query("y") float f2, @Query("subtitle_type") int i2);

    @GET("/webcast/linkmic_profit/bind_mv_to_item/")
    Observable<AbstractC19783912Ly> bindMvToItem(@Query("room_id") long j, @Query("video_id") String str, @Query("item_id") String str2, @Query("mv_type") int i);

    @GET("/webcast/linkmic_audience/change_play_mode/")
    Single<C941030aUE<ILinkerChangePlayModeContent>> changePlayMode(@Query("room_id") long j, @Query("linker_id") long j2, @Query(Scene.SCENE_SERVICE) int i, @Query("play_mode") int i2, @Query("type") int i3);

    @GET("/webcast/linkmic_audience/check_chat_match_permission/")
    Observable<C12M5<CheckChatMatchPermissionResponse>> checkOpenChatRoomPermission();

    @GET("/webcast/linkmic_profit/close_mv/")
    Observable<AbstractC19783912Ly> closePlayingMv(@Query("room_id") long j, @Query("item_id") String str, @Query("video_id") String str2, @Query("close_source") String str3);

    @GET("/webcast/linkmic_profit/contribute_show/")
    Observable<ContributeShowResponse> contributeShow(@Query("room_id") long j, @Query("target_user_id") long j2, @Query("target_open_id") String str, @Query("play_id") long j3, @Query("show_type") long j4);

    @GET("/webcast/linkmic_audience/get_play_mode_info/")
    Single<C12M5<IPlayModeInfoResponse>> fetchPlayModeInfo(@Query("room_id") long j, @Query("use_play_mode_info") boolean z);

    @GET("/webcast/linkmic_audience/finish/")
    Single<C12M5<LinkFinishResult>> finishV1(@Query("room_id") long j, @Query("layout") int i, @Query("request_source") String str);

    @GET("/webcast/ktv/get_ktv_component_setting/")
    Observable<C12M5<KtvComponentSetting>> getAudienceSingEnableSetting(@Query("room_id") long j);

    @GET("/webcast/review/get_latest_ban_record/")
    Single<C12M5<ILatestBanRecord>> getLatestBanRecord(@Query("ban_type") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_layout_config/")
    Single<C12M5<LayoutConfigResponseData>> getLayouConfig(@Query("room_id") long j);

    @GET("/webcast/ranklist/linker/")
    Observable<C941030aUE<LinkerRankListResponse>> getLinkerRankList(@Query("room_id") long j, @Query("sec_anchor_id") String str, @Query("sec_linker_user_id") String str2, @Query("anchor_open_id") String str3, @Query("linker_open_id") String str4, @Query(Scene.SCENE_SERVICE) long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_linkmic_info_with_rtc_info/")
    Observable<C12M5<ILinkmicInfoWithRtcInfoData>> getLinkmicInfoWithRtcInfo(@Query("room_id") Long l);

    @GET("/webcast/linkmic_profit/get_mv_list/")
    Observable<C12M5<IGetMVListResponse>> getMvList(@Query("room_id") long j, @Query("tab_id") String str, @Query("item_id") String str2);

    @GET("/webcast/linkmic_profit/get_mv_tab_list/")
    Observable<C12M5<IGetMVTabListResponse>> getMvTab(@Query("room_id") long j);

    @GET("/webcast/linkmic_audience/prepare_apply_list/")
    Single<C941030aUE<PrepareApplyListData>> getPrepareApplyList(@Query("room_id") long j, @Query("cursor") String str, @Query("count") int i);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_settings/")
    Single<C12M5<IAudienceSetting>> getSetting(@Query("room_id") long j, @Query("sec_owner_id") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_settings/")
    Single<C12M5<IAudienceSetting>> getSetting(@Query("room_id") long j, @Query("sec_owner_id") String str, @Query("owner_id") Long l, @Query("owner_open_id") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list_emojis/")
    Observable<C12M5<ITalkRoomEmojiListResponse>> getTalkRoomEmojiList(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) int i, @Query("type") int i2, @Query("category") int i3, @Query("to_user_id") String str);

    @GET("/webcast/linkmic_audience/get_waiting_user_info/")
    Single<C12M5<WaitingUserList>> getUserWaitingInfo(@Query("room_id") long j, @Query("user_ids") String str, @Query("waiting_list_type") int i);

    @GET("/webcast/linkmic_audience/waiting_list/")
    Single<C12M5<IWaitingListResult>> getWaitingList(@Query("room_id") long j, @Query("cursor") String str, @Query("count") long j2, @Query("type") int i, @Query("source") int i2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/join_channel/")
    Single<C12M5<IJoinChannelResultBridge>> joinChannelV1(@Query("room_id") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/kick_out/")
    Single<C12M5<KickOutResponse>> kickOut(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_user_open_id") String str2, @Query("sec_to_user_id") String str3, @Query("request_source") String str4);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/leave/")
    Single<C12M5<ILeaveChannelResponse>> leave(@Query("room_id") long j, @Query("request_source") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/lock_position/")
    Single<C12M5<ILockPositionData>> lockPostion(@Query("room_id") long j, @Query("position") int i, @Query("lock_status") int i2);

    @FormUrlEncoded
    @POST("/webcast/linkmic_profit/order_sing_update_hamlet_avatar/")
    Observable<C12M5<Object>> notifyAvatarChange(@Field("room_id") long j, @Field("avatar_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/linkmic_profit/order_sing_gen_stream_info/")
    Observable<C12M5<OrderSingGenStreamInfoResponse>> orderSingGenStreamInfo(@Field("room_id") Long l, @Field("rtc_infos") String str);

    @GET("/webcast/linkmic_profit/order_sing_turn_on/")
    Observable<AbstractC19783912Ly> orderSingTurnOn(@Query("room_id") long j, @Query("gift_id_list_str") String str, @Query("order_sing_auto_enlarge") int i, @Query("auto_play_mv") boolean z, @Query("audition_gift_id_list_str") String str2, @Query("show_gift_info") boolean z2, @Query("gift_id") int i2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/permit/")
    Single<C12M5<PermitResponse>> permit(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_user_open_id") String str2, @Query("sec_to_user_id") String str3);

    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/send_signaling/")
    Single<AbstractC19783912Ly> sendSignalV1(@Field("room_id") long j, @Field(MiPushMessage.KEY_CONTENT) String str, @Field("to_user_ids") long[] jArr, @Field("to_user_open_ids") List<String> list, @Field(MiPushMessage.KEY_EXTRA) String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/send_emoji/")
    Observable<C12M5<C0A2M>> sendTalkRoomEmoji(@Query("room_id") long j, @Query("emoji_id") long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/send_emoji/")
    Observable<C12M5<C0A2M>> sendTalkRoomEmoji(@Query("room_id") long j, @Query("emoji_id") long j2, @Query("emoji_action") long j3);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/send_emoji/")
    Observable<C12M5<C0A2M>> sendTalkRoomInteractEmoji(@Query("room_id") long j, @Query("emoji_id") long j2, @Query(Scene.SCENE_SERVICE) int i, @Query("type") int i2, @Query("to_user_id") String str, @Query("to_user_open_id") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/set_position_attribute/")
    Single<AbstractC19783912Ly> setPositionAttribute(@Query("room_id") long j, @Query("position") int i, @Query("position_name") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/silence/")
    Single<C12M5<ISilenceResponseBridge>> silence(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_user_open_id") String str, @Query("silence_type") int i, @Query("resume_last_silence") boolean z);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/silence/")
    Single<C12M5<ISilenceResponseBridge>> silence(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_user_open_id") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/silence/")
    Single<C12M5<ISilenceResponseBridge>> silence(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_user_open_id") String str2, @Query("silence_type") int i);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/silence/")
    Single<C12M5<ISilenceResponseBridge>> silenceLinkRoom(@Query("room_id") long j, @Query("to_room_id") long j2, @Query("silence_type") int i);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/switch_scene/")
    Single<C12M5<ISwitchSceneResponse>> switchScene(@Query("room_id") long j, @Query("linker_id") long j2, @Query("from_scene") int i, @Query("to_scene") int i2, @Query("to_ui_layout") int i3, @Query(MiPushCommandMessage.KEY_REASON) String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/switch_scene/")
    Single<C12M5<ISwitchSceneResponse>> switchScene(@Query("room_id") long j, @Query("linker_id") long j2, @Query("from_scene") int i, @Query("to_scene") int i2, @Query("to_ui_layout") int i3, @Query(MiPushCommandMessage.KEY_REASON) String str, @Query("passive_start") boolean z);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/unsilence/")
    Single<C12M5<IUnSilenceResponseBridge>> unSilence(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_user_open_id") String str, @Query("enforced") boolean z);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/unsilence/")
    Single<C12M5<IUnSilenceResponseBridge>> unSilence(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_user_open_id") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/unsilence/")
    Single<C12M5<IUnSilenceResponseBridge>> unSilenceLinkRoom(@Query("room_id") long j, @Query("to_room_id") long j2, @Query("un_silence_type") int i);

    @GET("/webcast/linkmic_profit/update_audio_subtitle_settings/")
    Observable<AbstractC19783912Ly> updateAudioSubtitleSetting(@Query("room_id") long j, @Query(MiPushMessage.KEY_CONTENT) String str, @Query("update_type") int i);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_enlarge_stage_settings/")
    Single<AbstractC19783912Ly> updateEnlargeStageSettings(@Query("room_id") long j, @Query("open") boolean z, @Query("temporary_operation") boolean z2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_position/")
    Single<C12M5<ILinkerUpdatePositionResult>> updateLinkerPosition(@Query("room_id") long j, @Query("channel_id") long j2, @Query("to_position") long j3, @Query(Scene.SCENE_SERVICE) long j4);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/ktv/update_mc/")
    Single<AbstractC19783912Ly> updateMcStatus(@Field("room_id") long j, @Field("to_user_id") long j2, @Query("to_open_id") String str, @Field("update_type") int i);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_settings/")
    Single<AbstractC19783912Ly> updateSetting(@Query("room_id") long j, @QueryMap Map<String, Object> map);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_settings/")
    Single<AbstractC19783912Ly> updateSettingV2(@Query("room_id") long j, @QueryMap Map<String, Object> map, @Query("source") int i);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/xplay_init_callback/")
    Observable<C12M5<Object>> xplayInitCallback(@Field("room_id") long j, @Field("status") int i);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/xplay_init_callback/")
    Observable<C12M5<Object>> xplayInitCallback(@Field("room_id") long j, @Field("status") int i, @Field("callback_scene") int i2, @Field(MiPushMessage.KEY_EXTRA) String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OrderSingAutoEnlarge {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OrderSingAutoEnlarge[] $VALUES;
        public static final OrderSingAutoEnlarge ORDER_SING_AUTO_ENLARGE_OFF;
        public static final OrderSingAutoEnlarge ORDER_SING_AUTO_ENLARGE_OPEN;
        public static final OrderSingAutoEnlarge ORDER_SING_AUTO_ENLARGE_UNKNOWN;
        public final int value;

        public static EnumEntries<OrderSingAutoEnlarge> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static OrderSingAutoEnlarge[] values() {
            return (OrderSingAutoEnlarge[]) $VALUES.clone();
        }

        static {
            OrderSingAutoEnlarge orderSingAutoEnlarge = new OrderSingAutoEnlarge("ORDER_SING_AUTO_ENLARGE_UNKNOWN", 0, 0);
            ORDER_SING_AUTO_ENLARGE_UNKNOWN = orderSingAutoEnlarge;
            OrderSingAutoEnlarge orderSingAutoEnlarge2 = new OrderSingAutoEnlarge("ORDER_SING_AUTO_ENLARGE_OPEN", 1, 1);
            ORDER_SING_AUTO_ENLARGE_OPEN = orderSingAutoEnlarge2;
            OrderSingAutoEnlarge orderSingAutoEnlarge3 = new OrderSingAutoEnlarge("ORDER_SING_AUTO_ENLARGE_OFF", 2, 2);
            ORDER_SING_AUTO_ENLARGE_OFF = orderSingAutoEnlarge3;
            OrderSingAutoEnlarge[] orderSingAutoEnlargeArr = {orderSingAutoEnlarge, orderSingAutoEnlarge2, orderSingAutoEnlarge3};
            $VALUES = orderSingAutoEnlargeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(orderSingAutoEnlargeArr);
        }

        public static OrderSingAutoEnlarge valueOf(String str) {
            return (OrderSingAutoEnlarge) Enum.valueOf(OrderSingAutoEnlarge.class, str);
        }

        public OrderSingAutoEnlarge(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class XplayInitCallbackScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XplayInitCallbackScene[] $VALUES;
        public static final XplayInitCallbackScene SCENE_AVATAR;
        public static final XplayInitCallbackScene SCENE_DANMU;
        public static final XplayInitCallbackScene SCENE_DEFAULT;
        public final int value;

        public static EnumEntries<XplayInitCallbackScene> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XplayInitCallbackScene[] values() {
            return (XplayInitCallbackScene[]) $VALUES.clone();
        }

        static {
            XplayInitCallbackScene xplayInitCallbackScene = new XplayInitCallbackScene("SCENE_DEFAULT", 0, 0);
            SCENE_DEFAULT = xplayInitCallbackScene;
            XplayInitCallbackScene xplayInitCallbackScene2 = new XplayInitCallbackScene("SCENE_AVATAR", 1, 1);
            SCENE_AVATAR = xplayInitCallbackScene2;
            XplayInitCallbackScene xplayInitCallbackScene3 = new XplayInitCallbackScene("SCENE_DANMU", 2, 2);
            SCENE_DANMU = xplayInitCallbackScene3;
            XplayInitCallbackScene[] xplayInitCallbackSceneArr = {xplayInitCallbackScene, xplayInitCallbackScene2, xplayInitCallbackScene3};
            $VALUES = xplayInitCallbackSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xplayInitCallbackSceneArr);
        }

        public static XplayInitCallbackScene valueOf(String str) {
            return (XplayInitCallbackScene) Enum.valueOf(XplayInitCallbackScene.class, str);
        }

        public XplayInitCallbackScene(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class XplayInitCallbackStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XplayInitCallbackStatus[] $VALUES;
        public static final XplayInitCallbackStatus STATUS_EXIT;
        public static final XplayInitCallbackStatus STATUS_FAIL;
        public static final XplayInitCallbackStatus STATUS_SUCCESS;
        public final int value;

        public static EnumEntries<XplayInitCallbackStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XplayInitCallbackStatus[] values() {
            return (XplayInitCallbackStatus[]) $VALUES.clone();
        }

        static {
            XplayInitCallbackStatus xplayInitCallbackStatus = new XplayInitCallbackStatus("STATUS_SUCCESS", 0, 0);
            STATUS_SUCCESS = xplayInitCallbackStatus;
            XplayInitCallbackStatus xplayInitCallbackStatus2 = new XplayInitCallbackStatus("STATUS_FAIL", 1, 1);
            STATUS_FAIL = xplayInitCallbackStatus2;
            XplayInitCallbackStatus xplayInitCallbackStatus3 = new XplayInitCallbackStatus("STATUS_EXIT", 2, 2);
            STATUS_EXIT = xplayInitCallbackStatus3;
            XplayInitCallbackStatus[] xplayInitCallbackStatusArr = {xplayInitCallbackStatus, xplayInitCallbackStatus2, xplayInitCallbackStatus3};
            $VALUES = xplayInitCallbackStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xplayInitCallbackStatusArr);
        }

        public static XplayInitCallbackStatus valueOf(String str) {
            return (XplayInitCallbackStatus) Enum.valueOf(XplayInitCallbackStatus.class, str);
        }

        public XplayInitCallbackStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ApplyStashType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ApplyStashType[] $VALUES;
        public static final ApplyStashType APPLY_WINDOW;
        public static final ApplyStashType ONLINE_WINDOW;

        public static EnumEntries<ApplyStashType> getEntries() {
            return $ENTRIES;
        }

        public static ApplyStashType[] values() {
            return (ApplyStashType[]) $VALUES.clone();
        }

        static {
            ApplyStashType applyStashType = new ApplyStashType("APPLY_WINDOW", 0);
            APPLY_WINDOW = applyStashType;
            ApplyStashType applyStashType2 = new ApplyStashType("ONLINE_WINDOW", 1);
            ONLINE_WINDOW = applyStashType2;
            ApplyStashType[] applyStashTypeArr = {applyStashType, applyStashType2};
            $VALUES = applyStashTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(applyStashTypeArr);
        }

        public static ApplyStashType valueOf(String str) {
            return (ApplyStashType) Enum.valueOf(ApplyStashType.class, str);
        }

        public ApplyStashType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UpdateMcAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateMcAction[] $VALUES;
        public static final UpdateMcAction NONE;
        public static final UpdateMcAction SET_KTV_HOST;
        public static final UpdateMcAction UNSET_KTV_HOST;

        public static EnumEntries<UpdateMcAction> getEntries() {
            return $ENTRIES;
        }

        public static UpdateMcAction[] values() {
            return (UpdateMcAction[]) $VALUES.clone();
        }

        static {
            UpdateMcAction updateMcAction = new UpdateMcAction("NONE", 0);
            NONE = updateMcAction;
            UpdateMcAction updateMcAction2 = new UpdateMcAction("SET_KTV_HOST", 1);
            SET_KTV_HOST = updateMcAction2;
            UpdateMcAction updateMcAction3 = new UpdateMcAction("UNSET_KTV_HOST", 2);
            UNSET_KTV_HOST = updateMcAction3;
            UpdateMcAction[] updateMcActionArr = {updateMcAction, updateMcAction2, updateMcAction3};
            $VALUES = updateMcActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateMcActionArr);
        }

        public static UpdateMcAction valueOf(String str) {
            return (UpdateMcAction) Enum.valueOf(UpdateMcAction.class, str);
        }

        public UpdateMcAction(String str, int i) {
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.plantform.api.LinkApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Single updateEnlargeStageSettings$default(LinkApi linkApi, long j, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z2 = false;
                }
                return linkApi.updateEnlargeStageSettings(j, z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateEnlargeStageSettings");
        }

        public static /* synthetic */ Observable getTalkRoomEmojiList$default(LinkApi linkApi, long j, int i, int i2, int i3, String str, int i4, Object obj) {
            if (obj == null) {
                if ((i4 & 16) != 0) {
                    str = "";
                }
                return linkApi.getTalkRoomEmojiList(j, i, i2, i3, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTalkRoomEmojiList");
        }

        public static /* synthetic */ Observable orderSingTurnOn$default(LinkApi linkApi, long j, String str, int i, boolean z, String str2, boolean z2, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 64) != 0) {
                    i2 = 0;
                }
                return linkApi.orderSingTurnOn(j, str, i, z, str2, z2, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: orderSingTurnOn");
        }
    }
}
