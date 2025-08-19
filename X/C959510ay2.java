package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ay2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959510ay2 {

    @SerializedName("user_mask_v2_video_preload_size")
    public final long LIZ;

    @SerializedName("user_mask_v2_hit_disable_video_resize")
    public final boolean LIZIZ;

    @SerializedName("half_popup_support_drag")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959510ay2) {
            return CheckNpe.checkEqual(((C959510ay2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonFallback:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C959510ay2() {
        this(307200L, true, true);
    }

    public C959510ay2(long j, boolean z, boolean z2) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
