package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1375105Jq {
    public final boolean LIZ;
    public final String LIZIZ;
    public final C1375005Jp LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1375105Jq) {
            return CheckNpe.checkEqual(((C1375105Jq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniPreviewBottomBarStates:%s,%s,%s", LIZ());
    }

    public C1375105Jq(boolean z, String coverText, C1375005Jp publishBtnParams) {
        Intrinsics.checkNotNullParameter(coverText, "coverText");
        Intrinsics.checkNotNullParameter(publishBtnParams, "publishBtnParams");
        this.LIZ = z;
        this.LIZIZ = coverText;
        this.LIZJ = publishBtnParams;
    }
}
