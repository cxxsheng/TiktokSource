package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto;

import com.bytedance.android.live.api.ICommentRoleConfig;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentMedal;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes51.dex */
public class ShowChatResponse {

    @SerializedName("background_image")
    public IImageModel background;

    @SerializedName("color_value")
    public List<String> colorValueForDamu;

    @SerializedName("comment_role")
    public ICommentRoleConfig commentRoleConfig;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("display_text")
    public IText displayText;

    @SerializedName("effect_type")
    public int effectType;

    @SerializedName("fullscreen_text_color")
    public String fullScreenTextColor;

    @SerializedName("id")
    public long id;

    @SerializedName("landscape_area_common")
    public ILandscapeAreaCommonApi landscapeAreaCommon;

    @SerializedName("medal")
    public CommentMedal medal;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("user")
    public IBaseUser user;

    public IImageModel getBackground() {
        return this.background;
    }

    public List<String> getColorValueForDamu() {
        return this.colorValueForDamu;
    }

    public String getContent() {
        return this.content;
    }

    public IText getDisplayText() {
        return this.displayText;
    }

    public String getFullScreenTextColor() {
        return this.fullScreenTextColor;
    }

    public long getId() {
        return this.id;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public IBaseUser getUser() {
        return this.user;
    }

    public long convertShowCommentEffectType() {
        return ReplayMsgShowCommentEffectType.TYPE_NOT_SET.value;
    }

    public void setBackground(IImageModel iImageModel) {
        this.background = iImageModel;
    }

    public void setColorValueForDamu(List<String> list) {
        this.colorValueForDamu = list;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDisplayText(IText iText) {
        this.displayText = iText;
    }

    public void setFullScreenTextColor(String str) {
        this.fullScreenTextColor = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public void setUser(IBaseUser iBaseUser) {
        this.user = iBaseUser;
    }
}
