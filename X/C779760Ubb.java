package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ubb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779760Ubb {

    @SerializedName("enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779760Ubb) {
            return CheckNpe.checkEqual(((C779760Ubb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchCardQuestionnaireV2Settings$SearchCardAddQuestionnaireV2:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C779760Ubb() {
        this(true);
    }

    public C779760Ubb(boolean z) {
        this.LIZ = z;
    }
}
