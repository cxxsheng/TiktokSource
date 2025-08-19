package com.bytedance.android.gamecp.host_api.im;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class InteractionPlayOpenCloudGameMessage implements IMMessage {

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("launch_cloud_game")
    public boolean launchCloudGame = true;

    @SerializedName("toast")
    public String toast = "";
}
