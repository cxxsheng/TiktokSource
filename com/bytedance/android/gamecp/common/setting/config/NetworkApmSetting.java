package com.bytedance.android.gamecp.common.setting.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes35.dex */
public final class NetworkApmSetting {

    @SerializedName("enable_all")
    public boolean LIZ;

    @SerializedName("interval")
    public long LIZIZ = 30000;

    @SerializedName("strategy")
    public int LIZJ = 1;

    @SerializedName("max_network_log")
    public int LIZLLL = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("min_network_log")
    public int LJ = 3;

    @SerializedName("ignore_path")
    public List<String> LJFF = new ArrayList() { // from class: com.bytedance.android.gamecp.common.setting.config.NetworkApmSetting.1
        {
            add("/webcast/im/fetch/");
            add("/webcast/room/ping/audience/");
        }
    };

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final List<String> LIZ() {
        List<String> list = this.LJFF;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
