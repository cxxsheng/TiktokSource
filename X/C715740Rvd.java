package X;

import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715740Rvd {
    public final ViewPager LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C715740Rvd) {
            return CheckNpe.checkEqual(((C715740Rvd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniPreviewPageTabsStates:%s,%s", LIZ());
    }

    public C715740Rvd(ViewPager container, boolean z) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        this.LIZIZ = z;
    }
}
