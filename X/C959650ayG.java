package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959650ayG {

    @SerializedName("multi_animation")
    public final boolean LIZ;

    @SerializedName("all_unread_animation")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959650ayG) {
            return CheckNpe.checkEqual(((C959650ayG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnimationSmallEmojiConfig:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C959650ayG() {
        this(false, false);
    }

    public C959650ayG(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
