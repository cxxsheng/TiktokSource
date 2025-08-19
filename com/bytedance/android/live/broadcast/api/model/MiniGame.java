package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniGame implements Serializable {

    @SerializedName("game_id")
    public String gameId;

    @SerializedName("name")
    public String name;

    public final MiniGame copy(String str, String str2) {
        return new MiniGame(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniGame)) {
            return false;
        }
        MiniGame miniGame = (MiniGame) obj;
        return Intrinsics.areEqual(this.gameId, miniGame.gameId) && Intrinsics.areEqual(this.name, miniGame.name);
    }

    public int hashCode() {
        String str = this.gameId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGame(gameId=");
        sb.append(this.gameId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getName() {
        return this.name;
    }

    public MiniGame() {
        this(null, null);
    }

    public final void setGameId(String str) {
        this.gameId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public MiniGame(String str, String str2) {
        this.gameId = str;
        this.name = str2;
    }
}
