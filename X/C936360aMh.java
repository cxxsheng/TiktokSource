package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936360aMh {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("multi_room_switch")
    public boolean LIZIZ;

    @SerializedName("live_switch_with_open")
    public boolean LIZJ;

    @SerializedName("live_multi_room_switch")
    public boolean LIZLLL;

    @SerializedName("live_room_toast")
    public boolean LJ;

    @SerializedName("live_scene_dialog")
    public boolean LJFF;

    @SerializedName("pool_network_time")
    public int LJI;

    @SerializedName("enable_multi_path")
    public boolean LJII;

    @SerializedName("enable_trigger_notify")
    public boolean LJIIIIZZ;

    @SerializedName("enable_preview_multi_path")
    public boolean LJIIIZ;

    @SerializedName("enable_live_permission_push")
    public boolean LJIIJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIIJ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZIZ;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCellularConfig[enable:");
        sb.append(this.LIZ);
        sb.append(",multi_room_switch:");
        sb.append(this.LIZIZ);
        sb.append(",live_multi_room_switch:");
        sb.append(this.LIZLLL);
        sb.append(",live_room_toast:");
        sb.append(this.LJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
