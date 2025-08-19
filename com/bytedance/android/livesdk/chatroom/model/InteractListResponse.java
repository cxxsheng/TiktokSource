package com.bytedance.android.livesdk.chatroom.model;

import X.C261320A5v;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.api.linkmic_audience.InteractListResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class InteractListResponse extends FlexModelBase<IInteractListResponse> implements IInteractListResponse {

    @SerializedName("cur_interact_type")
    public List<Integer> curInteractType;

    @SerializedName("exclusive_list")
    public Map<Long, ExclusiveList> exclusiveList;

    @SerializedName("interact_items")
    public List<LinkmicInteractItem> interact_items;

    @SerializedName("playing_list")
    public List<Long> playingList;

    @SerializedName("room_mode_item_list")
    public List<C261320A5v> roomModeItemList;

    @ProtoMessage("webcast.api.linkmic_audience.InteractListResponse.ExclusiveList")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ExclusiveList extends FlexModelBase<IExclusiveList> implements IExclusiveList {

        @SerializedName("playmodes")
        public List<Long> playModes;

        @Override // com.bytedance.android.livesdk.chatroom.model.IExclusiveList
        public List<Long> getPlayModes() {
            return this.playModes;
        }

        public ExclusiveList() {
            super(IExclusiveList.class);
        }
    }

    @ProtoMessage("webcast.api.linkmic_audience.LinkmicInteractItem")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkmicInteractItem extends FlexModelBase<ILinkmicInteractItem> implements ILinkmicInteractItem {

        @SerializedName("arrival_version")
        public long arrivalVersion;

        @SerializedName("desc")
        public String desc;

        @SerializedName("data_type")
        public int gameDataType;

        @SerializedName("icon")
        public ImageModel icon;

        @SerializedName("interact_info")
        public OpenPlatformInteractInfo interactInfo;

        @SerializedName("new_arrival")
        public boolean newArrival;

        @SerializedName("playmode")
        public long playModeId;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        @SerializedName("type")
        public int type;

        @SerializedName("arrival_type")
        public int updateArrival;

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public String getDesc() {
            return this.desc;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public int getGameDataType() {
            return this.gameDataType;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public IImageModel getIcon() {
            return this.icon;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public OpenPlatformInteractInfo getInteractInfo() {
            return this.interactInfo;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public boolean getNewArrival() {
            return this.newArrival;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public long getPlayModeId() {
            return this.playModeId;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public String getTitle() {
            return this.title;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public int getType() {
            return this.type;
        }

        public LinkmicInteractItem() {
            super(ILinkmicInteractItem.class);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public void setGameDataType(int i) {
            this.gameDataType = i;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public void setPlayModeId(long j) {
            this.playModeId = j;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public void setType(int i) {
            this.type = i;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem
        public void setInteractInfo(IOpenPlatformInteractInfo iOpenPlatformInteractInfo) {
            this.interactInfo = (OpenPlatformInteractInfo) ModelXCastToKt.getFlexOriginInstance(iOpenPlatformInteractInfo);
        }
    }

    @ProtoMessage("webcast.api.linkmic_audience.LinkmicInteractItem.OpenPlatformInteractInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class OpenPlatformInteractInfo extends FlexModelBase<IOpenPlatformInteractInfo> implements IOpenPlatformInteractInfo {

        @SerializedName(Constants.APP_ID)
        public String appId;

        @SerializedName("interact_type")
        public int interactType;

        @SerializedName("interactive_screen_cast")
        public boolean interactiveScreenCast;

        @Override // com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo
        public String getAppId() {
            return this.appId;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo
        public int getInteractType() {
            return this.interactType;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo
        public boolean isInteractiveScreenCast() {
            return this.interactiveScreenCast;
        }

        public OpenPlatformInteractInfo() {
            super(IOpenPlatformInteractInfo.class);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo
        public void setAppId(String str) {
            this.appId = str;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo
        public void setInteractType(int i) {
            this.interactType = i;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo
        public void setInteractiveScreenCast(boolean z) {
            this.interactiveScreenCast = z;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractListResponse
    public List<Integer> getCurInteractType() {
        return this.curInteractType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractListResponse
    public List<ILinkmicInteractItem> getInteractItems() {
        return this.interact_items;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractListResponse
    public List<Long> getPlayingList() {
        return this.playingList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractListResponse
    public List<C261320A5v> getRoomModeItemList() {
        return this.roomModeItemList;
    }

    public InteractListResponse() {
        super(IInteractListResponse.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractListResponse
    public Map<Long, ExclusiveList> getExclusiveList() {
        return KotlinTypeUtilsKt.LIZIZ(this.exclusiveList);
    }
}
