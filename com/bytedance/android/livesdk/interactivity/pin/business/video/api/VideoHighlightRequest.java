package com.bytedance.android.livesdk.interactivity.pin.business.video.api;

import X.C1595200rVL;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* loaded from: classes27.dex */
public final class VideoHighlightRequest {
    public static final C1595200rVL Companion = new Object() { // from class: X.0rVL
    };

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("commenter_id")
    public String commenterId = "";

    @SerializedName("item_id")
    public long itemId;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("nick_name")
    public String nickname;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("video_pin_id")
    public long videoPinId;

    public final HashMap<String, String> toRequestFieldMap() {
        HashMap<String, String> map = new HashMap<>();
        String str = this.scene;
        if (str != null) {
            map.put(Scene.SCENE_SERVICE, str);
        }
        map.put("action_type", String.valueOf(this.actionType));
        map.put("room_id", String.valueOf(this.roomId));
        map.put("item_id", String.valueOf(this.itemId));
        map.put("msg_id", String.valueOf(this.msgId));
        String str2 = this.nickname;
        if (str2 != null) {
            map.put("nick_name", str2);
        }
        map.put("commenter_id", this.commenterId);
        map.put("video_pin_id", String.valueOf(this.videoPinId));
        return map;
    }
}
