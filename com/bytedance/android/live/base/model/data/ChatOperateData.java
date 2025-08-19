package com.bytedance.android.live.base.model.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class ChatOperateData {

    @SerializedName("like_status")
    public int likeStatus;

    public interface IChatOperateHolder {
        ChatOperateData getChatOperateData();

        void setChatOperateData(ChatOperateData chatOperateData);
    }
}
