package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960040ayt {

    @SerializedName("normal_max_video_cache_size")
    public final int LIZ;

    @SerializedName("low_storage_max_video_cache_size")
    public final int LIZIZ;

    @SerializedName("low_storage_change_cache_enable")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960040ayt) {
            return CheckNpe.checkEqual(((C960040ayt) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoMainCacheFileSize:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C960040ayt() {
        this(-1, 50, false);
    }

    public C960040ayt(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
