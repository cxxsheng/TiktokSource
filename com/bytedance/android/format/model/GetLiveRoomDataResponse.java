package com.bytedance.android.format.model;

import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public final class GetLiveRoomDataResponse implements Serializable {

    @SerializedName("chat_history")
    public HistoryChatData chatHistory;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("latest_slice_item_info")
    public FormatLiveRoom.SliceItemInfo sliceData;

    @SerializedName("user_data")
    public FormatLiveRoom.UserData userData;

    public static final class ChatDetail implements Serializable {

        @SerializedName("avatar_thumb")
        public ImageModel avatarThumb;

        @SerializedName("chat_type")
        public int chatType;

        @SerializedName("create_time_ms")
        public long createTimeMs;

        @SerializedName("msg_id")
        public String msgId;

        @SerializedName("resp_for_avatar_thumb")
        public ImageModel respForAvatarThumb;

        @SerializedName("resp_for_msg_id")
        public String respForMsgId;

        @SerializedName("resp_for_text")
        public String respForText;

        @SerializedName("resp_for_user_id")
        public long respForUserId;

        @SerializedName("text")
        public String text;

        @SerializedName("user_id")
        public long userId;

        @SerializedName("nick_name")
        public String nickName = "";

        @SerializedName("resp_for_nick_name")
        public String respForNickName = "";

        public final ImageModel getAvatarThumb() {
            return this.avatarThumb;
        }

        public final int getChatType() {
            return this.chatType;
        }

        public final long getCreateTimeMs() {
            return this.createTimeMs;
        }

        public final String getMsgId() {
            return this.msgId;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final ImageModel getRespForAvatarThumb() {
            return this.respForAvatarThumb;
        }

        public final String getRespForMsgId() {
            return this.respForMsgId;
        }

        public final String getRespForNickName() {
            return this.respForNickName;
        }

        public final String getRespForText() {
            return this.respForText;
        }

        public final long getRespForUserId() {
            return this.respForUserId;
        }

        public final String getText() {
            return this.text;
        }

        public final long getUserId() {
            return this.userId;
        }

        public final void setAvatarThumb(ImageModel imageModel) {
            this.avatarThumb = imageModel;
        }

        public final void setChatType(int i) {
            this.chatType = i;
        }

        public final void setCreateTimeMs(long j) {
            this.createTimeMs = j;
        }

        public final void setMsgId(String str) {
            this.msgId = str;
        }

        public final void setNickName(String str) {
            this.nickName = str;
        }

        public final void setRespForAvatarThumb(ImageModel imageModel) {
            this.respForAvatarThumb = imageModel;
        }

        public final void setRespForMsgId(String str) {
            this.respForMsgId = str;
        }

        public final void setRespForNickName(String str) {
            this.respForNickName = str;
        }

        public final void setRespForText(String str) {
            this.respForText = str;
        }

        public final void setRespForUserId(long j) {
            this.respForUserId = j;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public final void setUserId(long j) {
            this.userId = j;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ChatType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ChatType[] $VALUES;
        public static final ChatType AIReplyDefault;
        public static final ChatType AIReplyTargeted;
        public static final ChatType UserActive;
        public final int value;

        public static EnumEntries<ChatType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ChatType[] values() {
            return (ChatType[]) $VALUES.clone();
        }

        static {
            ChatType chatType = new ChatType("AIReplyDefault", 0, 0);
            AIReplyDefault = chatType;
            ChatType chatType2 = new ChatType("AIReplyTargeted", 1, 1);
            AIReplyTargeted = chatType2;
            ChatType chatType3 = new ChatType("UserActive", 2, 2);
            UserActive = chatType3;
            ChatType[] chatTypeArr = {chatType, chatType2, chatType3};
            $VALUES = chatTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(chatTypeArr);
        }

        public static ChatType valueOf(String str) {
            return (ChatType) Enum.valueOf(ChatType.class, str);
        }

        public ChatType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* loaded from: classes13.dex */
    public static final class HistoryChatData implements Serializable {

        @SerializedName("chat_detail")
        public ArrayList<ChatDetail> chatDetailList;

        @SerializedName("total")
        public long total;

        public final ArrayList<ChatDetail> getChatDetailList() {
            return this.chatDetailList;
        }

        public final long getTotal() {
            return this.total;
        }

        public final void setChatDetailList(ArrayList<ChatDetail> arrayList) {
            this.chatDetailList = arrayList;
        }

        public final void setTotal(long j) {
            this.total = j;
        }
    }

    public final HistoryChatData getChatHistory() {
        return this.chatHistory;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final FormatLiveRoom.SliceItemInfo getSliceData() {
        return this.sliceData;
    }

    public final FormatLiveRoom.UserData getUserData() {
        return this.userData;
    }

    public final void setChatHistory(HistoryChatData historyChatData) {
        this.chatHistory = historyChatData;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setSliceData(FormatLiveRoom.SliceItemInfo sliceItemInfo) {
        this.sliceData = sliceItemInfo;
    }

    public final void setUserData(FormatLiveRoom.UserData userData) {
        this.userData = userData;
    }
}
