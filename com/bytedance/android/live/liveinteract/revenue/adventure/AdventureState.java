package com.bytedance.android.live.liveinteract.revenue.adventure;

import com.bytedance.android.livesdk.chatroom.model.interact.IAdventurePlayModeInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class AdventureState implements Serializable {

    @SerializedName("adventure_info")
    public IAdventurePlayModeInfo adventureInfo;

    @SerializedName("status")
    public int status;
}
