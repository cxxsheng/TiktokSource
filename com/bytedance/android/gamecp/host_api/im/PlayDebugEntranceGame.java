package com.bytedance.android.gamecp.host_api.im;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes23.dex */
public final class PlayDebugEntranceGame {

    @SerializedName("game_id")
    public String LIZ = "";

    @SerializedName("game_name")
    public String gameName = "";

    @SerializedName("play_panel_url_list")
    public List<PlayPanelUrl> panelUrl = new ArrayList();
}
