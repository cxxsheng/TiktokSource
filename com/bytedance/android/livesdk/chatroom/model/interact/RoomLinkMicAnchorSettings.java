package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes51.dex */
public class RoomLinkMicAnchorSettings {

    @SerializedName("settings")
    public List<ILinkmicSetting> settings;

    public List<ILinkmicSetting> getSettings() {
        return this.settings;
    }
}
