package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405660Fof {

    @SerializedName("not_agree_times")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405660Fof) {
            return CheckNpe.checkEqual(((C405660Fof) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimesNotAgree$Companion$TimesNotAgreeInfoModel:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C405660Fof() {
        this(0);
    }

    public C405660Fof(int i) {
        this.LIZ = i;
    }
}
