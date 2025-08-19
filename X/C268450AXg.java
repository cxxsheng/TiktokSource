package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0AXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268450AXg {

    @SerializedName("audio_id")
    public long LIZJ;

    @SerializedName("volume_lufs")
    public double LIZLLL;

    @SerializedName("volume_peak")
    public double LJ;

    @SerializedName("url")
    public String LIZ = "";

    @SerializedName("song_patten")
    public int LIZIZ = 2;

    @SerializedName("file_hash")
    public String LJFF = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url=");
        sb.append(this.LIZ);
        sb.append(",audio_id=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
