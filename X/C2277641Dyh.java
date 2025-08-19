package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1Dyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277641Dyh {

    @SerializedName("media_type")
    public int LIZ = 5;

    @SerializedName("media_url")
    public String LIZIZ;

    @SerializedName("width")
    public long LIZJ;

    @SerializedName("height")
    public long LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJ;

    @SerializedName("resource_id")
    public String LJFF;

    @SerializedName("song_id")
    public long LJI;

    @SerializedName("volume")
    public Double LJII;
    public boolean LJIIIIZZ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final Double LJ() {
        return this.LJII;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public final void LJI(long j) {
        this.LJI = j;
    }

    public final void LJII(Double d) {
        this.LJII = d;
    }
}
