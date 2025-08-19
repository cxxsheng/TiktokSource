package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GT0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GT0 extends AbstractC2336941GSz {
    public final Rect LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DragViewAction$BackViewLayoutChangeAction:%s", this.LIZ);
    }

    public C1GT0(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = rect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GT0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1GT0) obj).LIZ}, new Object[]{this.LIZ});
    }
}
