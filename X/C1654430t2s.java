package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0t2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654430t2s {

    @SerializedName("enable_preload")
    public final boolean LIZ;

    @SerializedName("preload_when_download_complete")
    public final boolean LIZIZ;

    @SerializedName("preload_when_preload_next_video_done")
    public final boolean LIZJ;

    @SerializedName("preload_cover_cnt")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1654430t2s) {
            return CheckNpe.checkEqual(((C1654430t2s) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoCoverPreloadConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1654430t2s() {
        this(false, false, false, 0);
    }

    public C1654430t2s(boolean z, boolean z2, boolean z3, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
    }
}
