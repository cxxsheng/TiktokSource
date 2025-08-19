package com.bytedance.android.livesdk.chatroom.model;

import X.C2361561HPr;
import X.C830870Wbq;
import X.C961780b1h;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class GameBattleInfoStickerInfo {

    @SerializedName("role_info")
    public RoleInfo LIZ;

    @SerializedName("live_info")
    public C830870Wbq LIZIZ;

    @SerializedName("battle_info")
    public C2361561HPr LIZJ;

    @SerializedName("battle_sticker_config")
    public C961780b1h LIZLLL;

    public final C2361561HPr LIZ() {
        return this.LIZJ;
    }

    public final C961780b1h LIZIZ() {
        return this.LIZLLL;
    }

    public final C830870Wbq LIZJ() {
        return this.LIZIZ;
    }

    public final RoleInfo getRoleInfo() {
        return this.LIZ;
    }
}
