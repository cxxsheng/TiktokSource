package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0870, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0870 {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0870) {
            return CheckNpe.checkEqual(((AnonymousClass0870) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowSubTitleEvent:%s,%s,%s", LIZ());
    }

    public AnonymousClass0870(long j, String title, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = j;
        this.LIZIZ = title;
        this.LIZJ = z;
    }
}
