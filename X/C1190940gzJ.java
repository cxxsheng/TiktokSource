package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileAwemeListFragment;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190940gzJ {
    public final VisitorProfileAwemeListFragment LIZ;
    public final C1190920gzH LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1190940gzJ) {
            return CheckNpe.checkEqual(((C1190940gzJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisitorProfileTabModel:%s,%s", LIZ());
    }

    public C1190940gzJ(VisitorProfileAwemeListFragment fragment, C1190920gzH tabConfig) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        this.LIZ = fragment;
        this.LIZIZ = tabConfig;
    }
}
