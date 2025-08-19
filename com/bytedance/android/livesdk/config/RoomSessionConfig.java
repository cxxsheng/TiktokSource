package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public final class RoomSessionConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("black_path")
    public List<String> LIZIZ = new ArrayList();

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean LIZ(String str) {
        boolean z = false;
        if (!this.LIZ || str == null) {
            return false;
        }
        List<String> list = this.LIZIZ;
        if (list != null && list.contains(str)) {
            z = true;
        }
        return !z;
    }
}
