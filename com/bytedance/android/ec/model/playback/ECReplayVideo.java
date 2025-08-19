package com.bytedance.android.ec.model.playback;

import X.C620610OFs;
import com.bytedance.android.ec.model.video.ECBaseVideo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes7.dex */
public final class ECReplayVideo extends ECBaseVideo {
    public static final C620610OFs Companion = new Object() { // from class: X.0OFs
    };
    public static final long serialVersionUID = 1;

    @SerializedName("fragment_id")
    public final String fragmentId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
