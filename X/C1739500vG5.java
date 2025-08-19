package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739500vG5 {

    @SerializedName("show_toast_enable")
    public final boolean LIZ;

    @SerializedName("show_author_enable")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1739500vG5) {
            return CheckNpe.checkEqual(((C1739500vG5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HeyCanEmojiSettingData:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1739500vG5() {
        this(true, true);
    }

    public C1739500vG5(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
