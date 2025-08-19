package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385810m3c {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1385810m3c) {
            return CheckNpe.checkEqual(((C1385810m3c) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniShowExitDialogParam:%s,%s,%s,%s", LIZ());
    }

    public C1385810m3c(String descriptorSource, int i, String showExitDialogButtonTitleList) {
        Intrinsics.checkNotNullParameter(descriptorSource, "descriptorSource");
        Intrinsics.checkNotNullParameter(showExitDialogButtonTitleList, "showExitDialogButtonTitleList");
        this.LIZ = descriptorSource;
        this.LIZIZ = "ShowExitDialog";
        this.LIZJ = i;
        this.LIZLLL = showExitDialogButtonTitleList;
    }
}
