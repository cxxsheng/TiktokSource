package com.bytedance.android.livesdk.chatroom.msgboard;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes51.dex */
public class VSMsgBoardCommentListSyncData {

    @SerializedName("comments")
    public List<String> comments;

    @SerializedName("next_timestamp")
    public long nextTimeStamp;

    @SerializedName("total_comment_number")
    public int totalCommentNumber;
}
