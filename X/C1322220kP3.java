package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kP3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322220kP3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C1322580kPd LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322220kP3) {
            return CheckNpe.checkEqual(((C1322220kP3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SliderTimeManagerDialogConfig:%s,%s,%s,%s", LIZ());
    }

    public C1322220kP3(String primaryTitle, String secondaryTitle, String positiveButtonText, C1322580kPd sliderConfig) {
        Intrinsics.checkNotNullParameter(primaryTitle, "primaryTitle");
        Intrinsics.checkNotNullParameter(secondaryTitle, "secondaryTitle");
        Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
        Intrinsics.checkNotNullParameter(sliderConfig, "sliderConfig");
        this.LIZ = primaryTitle;
        this.LIZIZ = secondaryTitle;
        this.LIZJ = positiveButtonText;
        this.LIZLLL = sliderConfig;
    }
}
