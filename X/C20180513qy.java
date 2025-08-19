package X;

import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20180513qy {
    public final FrameLayout LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECPlayerHost:%s", this.LIZ);
    }

    public C20180513qy(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20180513qy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20180513qy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
