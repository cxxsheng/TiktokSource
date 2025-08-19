package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218001Bkh {

    @SerializedName("is_first_transcode")
    public int LIZ;

    @SerializedName("is_pre_transcode")
    public int LIZIZ;

    @SerializedName("click_time")
    public long LIZJ;

    @SerializedName("page_init")
    public long LIZLLL;

    @SerializedName("page_start")
    public long LJ;

    @SerializedName("start_transcode")
    public long LJFF;

    @SerializedName("transcode_done")
    public long LJI;

    @SerializedName("open_transcode_page")
    public long LJII;

    @SerializedName("transcode_page_opened")
    public long LJIIIIZZ;

    @SerializedName("transcode_page_finished")
    public long LJIIIZ;

    public final void LJFF() {
        this.LIZ = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2218001Bkh)) {
            return false;
        }
        C2218001Bkh c2218001Bkh = (C2218001Bkh) obj;
        return this.LIZ == c2218001Bkh.LIZ && this.LIZIZ == c2218001Bkh.LIZIZ && this.LIZJ == c2218001Bkh.LIZJ && this.LIZLLL == c2218001Bkh.LIZLLL && this.LJ == c2218001Bkh.LJ && this.LJFF == c2218001Bkh.LJFF && this.LJI == c2218001Bkh.LJI && this.LJII == c2218001Bkh.LJII && this.LJIIIIZZ == c2218001Bkh.LJIIIIZZ && this.LJIIIZ == c2218001Bkh.LJIIIZ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJFF;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJI;
        int i6 = (i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJII;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.LJIIIIZZ;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.LJIIIZ;
        return i8 + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final long LIZJ() {
        return this.LJIIIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final String toString() {
        String json = GsonUtil.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C2218001Bkh() {
        this(1, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L);
    }

    public final void LJ(long j) {
        this.LIZJ = j;
    }

    public final void LJI(long j) {
        this.LJII = j;
    }

    public final void LJII(long j) {
        this.LIZLLL = j;
    }

    public final void LJIIIIZZ(long j) {
        this.LJ = j;
    }

    public final void LJIIIZ(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIJ(long j) {
        this.LJFF = j;
    }

    public final void LJIIJJI(long j) {
        this.LJI = j;
    }

    public final void LJIIL(long j) {
        this.LJIIIZ = j;
    }

    public final void LJIILIIL(long j) {
        this.LJIIIIZZ = j;
    }

    public C2218001Bkh(int i, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = j6;
        this.LJIIIIZZ = j7;
        this.LJIIIZ = j8;
    }
}
