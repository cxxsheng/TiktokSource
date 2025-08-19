package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06r3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1778206r3 {
    public final View LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1778206r3) {
            return CheckNpe.checkEqual(((C1778206r3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollViewInfo:%s,%s,%s", LIZ());
    }

    public C1778206r3(View scrollView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.LIZ = scrollView;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
