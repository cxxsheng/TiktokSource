package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aRX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939360aRX {

    @SerializedName("live_feed_preload_style_one")
    public int LIZ;

    @SerializedName("live_feed_preload_style_two")
    public int LIZIZ;

    @SerializedName("live_feed_preload_in_room")
    public int LIZJ;

    @SerializedName("live_feed_preload_new_feed")
    public int LIZLLL = 2;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return (this.LIZIZ - 1) * 2;
    }
}
