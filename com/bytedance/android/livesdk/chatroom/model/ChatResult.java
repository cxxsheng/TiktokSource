package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdkapi.message.LandscapeAreaCommonIm;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.api.room.ChatResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ChatResult extends FlexModelBase<IChatResult> implements IChatResult {

    @SerializedName("background_image")
    public ImageModel background;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("display_text")
    public Text displayText;

    @SerializedName("fullscreen_text_color")
    public String fullScreenTextColor;

    @SerializedName("id")
    public long id;

    @SerializedName("identity_label")
    public ImageModel identityLabel;

    @SerializedName("landscape_area_common")
    public LandscapeAreaCommon landscapeAreaCommon;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("rtf_content_v2")
    public Text rtfContentV2;

    @SerializedName("show_identity")
    public int showIdentity;

    @SerializedName("user")
    public User user;

    @ProtoMessage("webcast.api.room.ChatResponse.LandscapeAreaCommon")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LandscapeAreaCommon extends FlexModelBase<IChatResult.ILandscapeAreaCommon> implements IChatResult.ILandscapeAreaCommon {

        @SerializedName("color_value")
        public List<String> colorList;

        @SerializedName("comment_type_tags")
        public List<Integer> commentTypeTag;

        @SerializedName("show_font_color")
        public boolean showFontColor;

        @SerializedName("show_head")
        public boolean showHead;

        @SerializedName("show_nickname")
        public boolean showNickName;

        @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult.ILandscapeAreaCommon
        public List<String> getColorList() {
            return this.colorList;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult.ILandscapeAreaCommon
        public List<Integer> getCommentTypeTag() {
            return this.commentTypeTag;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult.ILandscapeAreaCommon
        public boolean getShowFontColor() {
            return this.showFontColor;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult.ILandscapeAreaCommon
        public boolean getShowHead() {
            return this.showHead;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult.ILandscapeAreaCommon
        public boolean getShowNickName() {
            return this.showNickName;
        }

        public boolean isShowFontColor() {
            return this.showFontColor;
        }

        public boolean isShowHead() {
            return this.showHead;
        }

        public boolean isShowNickName() {
            return this.showNickName;
        }

        public LandscapeAreaCommon() {
            super(IChatResult.ILandscapeAreaCommon.class);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult.ILandscapeAreaCommon
        public LandscapeAreaCommonIm toCommon() {
            LandscapeAreaCommonIm landscapeAreaCommonIm = new LandscapeAreaCommonIm();
            landscapeAreaCommonIm.showHead = this.showHead;
            landscapeAreaCommonIm.showNickName = this.showNickName;
            landscapeAreaCommonIm.showFontColor = this.showFontColor;
            landscapeAreaCommonIm.colorList = this.colorList;
            landscapeAreaCommonIm.commentTypeTag = this.commentTypeTag;
            return landscapeAreaCommonIm;
        }

        public void setShowFontColor(boolean z) {
            this.showFontColor = z;
        }

        public void setShowHead(boolean z) {
            this.showHead = z;
        }

        public void setShowNickName(boolean z) {
            this.showNickName = z;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public ImageModel getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public Text getDisplayText() {
        return this.displayText;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public String getFullScreenTextColor() {
        return this.fullScreenTextColor;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public ImageModel getIdentityLabel() {
        return this.identityLabel;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public LandscapeAreaCommon getLandscapeAreaCommon() {
        return this.landscapeAreaCommon;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public long getMsgId() {
        return this.msgId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public Text getRtfContentV2() {
        return this.rtfContentV2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public int getShowIdentity() {
        return this.showIdentity;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IChatResult
    public User getUser() {
        return this.user;
    }

    public ChatResult() {
        super(IChatResult.class);
    }

    public void setBackground(ImageModel imageModel) {
        this.background = imageModel;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDisplayText(Text text) {
        this.displayText = text;
    }

    public void setFullScreenTextColor(String str) {
        this.fullScreenTextColor = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIdentityLabel(ImageModel imageModel) {
        this.identityLabel = imageModel;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public void setShowIdentity(int i) {
        this.showIdentity = i;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
