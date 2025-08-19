package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ay1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959500ay1 {

    @SerializedName("fallback_buffer")
    public final int LIZ;

    @SerializedName("disable_clean_mode_fallback")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959500ay1) {
            return CheckNpe.checkEqual(((C959500ay1) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdMixCardFallbackConfigModel:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C959500ay1() {
        this(1, false);
    }

    public C959500ay1(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
