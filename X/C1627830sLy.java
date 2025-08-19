package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627830sLy {
    public final View LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1627830sLy) {
            return CheckNpe.checkEqual(((C1627830sLy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IRevIconModel$EntryView:%s,%s,%s", LIZ());
    }

    public C1627830sLy(View view, long j, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = j;
        this.LIZJ = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1627830sLy(View view, long j, int i) {
        boolean z;
        j = (i & 2) != 0 ? 1000L : j;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(view, j, z);
    }
}
