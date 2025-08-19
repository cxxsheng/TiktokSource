package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Ztx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918540Ztx {

    @SerializedName("audio_stream_offset")
    public long LIZ;

    @SerializedName("audio_stream_end_time")
    public long LIZIZ;

    @SerializedName("broadcast_offset")
    public long LIZJ;

    @SerializedName("broadcast_end_time")
    public long LIZLLL;

    @SerializedName("language")
    public String LJ;

    @SerializedName("language_details")
    public String LJFF;

    @SerializedName("region")
    public String LJI;

    @SerializedName("source")
    public int LJII;

    @SerializedName("volume")
    public String LJIIIIZZ;

    @SerializedName("word_info")
    public List<C918650Zu8> LJIIIZ;

    @SerializedName("err_message")
    public C918760ZuJ LJIIJ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final void LJII() {
        this.LJ = "zh";
    }

    public final void LJIIIZ() {
        this.LJII = 101;
    }

    public final void LIZJ(long j) {
        this.LIZIZ = j;
    }

    public final void LIZLLL(long j) {
        this.LIZ = j;
    }

    public final void LJ(long j) {
        this.LIZLLL = j;
    }

    public final void LJFF(long j) {
        this.LIZJ = j;
    }

    public final void LJI(C918760ZuJ c918760ZuJ) {
        this.LJIIJ = c918760ZuJ;
    }

    public final void LJIIIIZZ(String str) {
        this.LJFF = str;
    }

    public final void LJIIJ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIJJI(List<C918650Zu8> list) {
        this.LJIIIZ = list;
    }
}
