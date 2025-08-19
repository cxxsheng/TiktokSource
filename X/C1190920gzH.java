package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileAwemeListFragment;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190920gzH {
    public final Class<? extends VisitorProfileAwemeListFragment> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1190920gzH) {
            return CheckNpe.checkEqual(((C1190920gzH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisitorProfileTabConfig:%s,%s", LIZ());
    }

    public C1190920gzH(Class<? extends VisitorProfileAwemeListFragment> tabFragmentClass, String tabName) {
        Intrinsics.checkNotNullParameter(tabFragmentClass, "tabFragmentClass");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabFragmentClass;
        this.LIZIZ = tabName;
    }
}
