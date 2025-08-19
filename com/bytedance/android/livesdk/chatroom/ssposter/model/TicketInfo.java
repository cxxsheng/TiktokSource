package com.bytedance.android.livesdk.chatroom.ssposter.model;

import X.C1617780s5l;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes27.dex */
public final class TicketInfo {
    public static final C1617780s5l Companion = new Object() { // from class: X.0s5l
    };

    @SerializedName("backup_img_list")
    public List<? extends ImageModel> backUpImageList;

    @SerializedName("content_id")
    public Long contentId;

    @SerializedName("schema")
    public String schema;

    @SerializedName("share_scene")
    public String shareScene;

    @SerializedName("stage_id")
    public Long stageId;

    @SerializedName("template")
    public Long template;

    @SerializedName("pic_img_list")
    public List<? extends ImageModel> ticketImgList;

    public final List<ImageModel> getBackUpImageList() {
        return this.backUpImageList;
    }

    public final Long getContentId() {
        return this.contentId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShareScene() {
        return this.shareScene;
    }

    public final Long getStageId() {
        return this.stageId;
    }

    public final Long getTemplate() {
        return this.template;
    }

    public final List<ImageModel> getTicketImgList() {
        return this.ticketImgList;
    }

    public final void setBackUpImageList(List<? extends ImageModel> list) {
        this.backUpImageList = list;
    }

    public final void setContentId(Long l) {
        this.contentId = l;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShareScene(String str) {
        this.shareScene = str;
    }

    public final void setStageId(Long l) {
        this.stageId = l;
    }

    public final void setTemplate(Long l) {
        this.template = l;
    }

    public final void setTicketImgList(List<? extends ImageModel> list) {
        this.ticketImgList = list;
    }
}
