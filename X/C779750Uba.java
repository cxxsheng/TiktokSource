package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Uba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779750Uba {

    @SerializedName("enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779750Uba) {
            return CheckNpe.checkEqual(((C779750Uba) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchCardQuestionnaireSettings$SearchCardAddQuestionnaire:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C779750Uba() {
        this(true);
    }

    public C779750Uba(boolean z) {
        this.LIZ = z;
    }
}
