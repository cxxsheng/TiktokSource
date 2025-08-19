package com.bytedance.android.livesdk.chatroom.model;

import X.C1830410xci;
import X.C1HP5;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes48.dex */
public final class T01GameTemplate {

    @SerializedName("game_state")
    public int LIZ = -1;

    @SerializedName("role_info")
    public T01RoleInfo LIZIZ;

    @SerializedName("live_info_list")
    public List<C1830410xci> LIZJ;

    @SerializedName("display_config")
    public List<C1HP5> LIZLLL;

    public final List<C1HP5> LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final List<C1830410xci> LIZJ() {
        return this.LIZJ;
    }

    public final T01RoleInfo getRoleInfo() {
        return this.LIZIZ;
    }
}
