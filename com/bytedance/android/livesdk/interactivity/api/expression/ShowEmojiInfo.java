package com.bytedance.android.livesdk.interactivity.api.expression;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

@ProtoMessage("webcast.api.show.ShowEmojiInfo")
/* loaded from: classes51.dex */
public class ShowEmojiInfo implements Serializable {
    public static final long serialVersionUID = -4765097929532159131L;

    @SerializedName("emoji_id")
    public long emojiId;

    @SerializedName("image")
    public ImageModel image;
    public transient boolean loadedBefore;

    @SerializedName("name")
    public String name;
}
