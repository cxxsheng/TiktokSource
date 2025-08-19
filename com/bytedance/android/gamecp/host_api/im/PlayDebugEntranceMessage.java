package com.bytedance.android.gamecp.host_api.im;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes51.dex */
public final class PlayDebugEntranceMessage implements IMMessage {

    @SerializedName("game_list")
    public List<PlayDebugEntranceGame> gameList = new ArrayList();
}
