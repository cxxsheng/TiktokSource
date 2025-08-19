package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18p4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21442718p4 {

    @SerializedName("domain")
    public final String LIZ;

    @SerializedName("slice_retry_count")
    public final int LIZIZ;

    @SerializedName("file_retry_count")
    public final int LIZJ;

    @SerializedName("rw_timeout")
    public final int LIZLLL;

    @SerializedName("slice_threshold")
    public final int LJ;

    @SerializedName("slice_size")
    public final int LJFF;

    @SerializedName("socket_num")
    public final int LJI;

    @SerializedName("max_fail_times")
    public final int LJII;

    @SerializedName("alive_max_fail_time")
    public final int LJIIIIZZ;

    @SerializedName("tran_time_out")
    public final int LJIIIZ;

    @SerializedName("tcp_open_timeout_ms")
    public final int LJIIJ;

    @SerializedName("https_enable")
    public final int LJIIJJI;

    @SerializedName("main_network_type")
    public final int LJIIL;

    @SerializedName("backup_network_type")
    public final int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21442718p4)) {
            return false;
        }
        C21442718p4 c21442718p4 = (C21442718p4) obj;
        return Intrinsics.areEqual(this.LIZ, c21442718p4.LIZ) && this.LIZIZ == c21442718p4.LIZIZ && this.LIZJ == c21442718p4.LIZJ && this.LIZLLL == c21442718p4.LIZLLL && this.LJ == c21442718p4.LJ && this.LJFF == c21442718p4.LJFF && this.LJI == c21442718p4.LJI && this.LJII == c21442718p4.LJII && this.LJIIIIZZ == c21442718p4.LJIIIIZZ && this.LJIIIZ == c21442718p4.LJIIIZ && this.LJIIJ == c21442718p4.LJIIJ && this.LJIIJJI == c21442718p4.LJIIJJI && this.LJIIL == c21442718p4.LJIIL && this.LJIILIIL == c21442718p4.LJIILIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL;
    }

    public final String toString() {
        return "BDObjectConfig(domain=" + this.LIZ + ", sliceRetryCount=" + this.LIZIZ + ", fileRetryCount=" + this.LIZJ + ", rwTimeout=" + this.LIZLLL + ", sliceThreshold=" + this.LJ + ", sliceSize=" + this.LJFF + ", socketNum=" + this.LJI + ", maxFailTimes=" + this.LJII + ", aliveMaxFailTime=" + this.LJIIIIZZ + ", tranTimeOut=" + this.LJIIIZ + ", tcpOpenTimeout=" + this.LJIIJ + ", httpsEnable=" + this.LJIIJJI + ", mainNetworkType=" + this.LJIIL + ", backupNetworkType=" + this.LJIILIIL + ')';
    }

    public final int LIZ() {
        return this.LJIILIIL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LJIIL;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJ;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final int LJIIJJI() {
        return this.LJIIIZ;
    }

    public C21442718p4() {
        this("vas-lf-x.douyin.com", 2, 1, 40, 1048576, 524288, 2, 30, 6, 40, 10000, 1, 1, 0);
    }

    public C21442718p4(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = i9;
        this.LJIIJ = i10;
        this.LJIIJJI = i11;
        this.LJIIL = i12;
        this.LJIILIIL = i13;
    }
}
