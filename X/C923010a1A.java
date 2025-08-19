package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a1A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923010a1A {
    public final ViewGroup LIZ;
    public final FrameLayout LIZIZ;
    public final FrameLayout LIZJ;
    public final FrameLayout LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C923010a1A) {
            return CheckNpe.checkEqual(((C923010a1A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GoldTaskPlatformExtendAreaView$TwoLineStyleViews:%s,%s,%s,%s", LIZ());
    }

    public C923010a1A(ViewGroup contentRoot, FrameLayout line1, FrameLayout line2, FrameLayout rightButton) {
        Intrinsics.checkNotNullParameter(contentRoot, "contentRoot");
        Intrinsics.checkNotNullParameter(line1, "line1");
        Intrinsics.checkNotNullParameter(line2, "line2");
        Intrinsics.checkNotNullParameter(rightButton, "rightButton");
        this.LIZ = contentRoot;
        this.LIZIZ = line1;
        this.LIZJ = line2;
        this.LIZLLL = rightButton;
    }
}
