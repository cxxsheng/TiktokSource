package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0b1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961780b1h {

    @SerializedName("live_info_interval")
    public int LIZ;

    @SerializedName("game_equip_interval")
    public int LIZIZ;

    @SerializedName("game_money_interval")
    public int LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleStickerConfig(liveInfoInterval=");
        sb.append(this.LIZ);
        sb.append(", gameEquipInterval=");
        sb.append(this.LIZIZ);
        sb.append(", gameMoneyInterval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
