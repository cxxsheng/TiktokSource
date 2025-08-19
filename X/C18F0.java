package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18F0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18F0 {

    @SerializedName("positive_text")
    public final String LIZ;

    @SerializedName("negative_text")
    public final String LIZIZ;

    @SerializedName("click_status")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18F0) {
            return CheckNpe.checkEqual(((C18F0) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HistoryChatFeedbackTag:%s,%s,%s", LIZLLL());
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public static C18F0 LIZ(C18F0 c18f0, int i) {
        String positiveText = c18f0.LIZ;
        String negativeText = c18f0.LIZIZ;
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        return new C18F0(positiveText, negativeText, i);
    }

    public C18F0(String positiveText, String negativeText, int i) {
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        this.LIZ = positiveText;
        this.LIZIZ = negativeText;
        this.LIZJ = i;
    }
}
