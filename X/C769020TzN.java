package X;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769020TzN {
    public final RectF LIZ;
    public final RectF LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C769020TzN) {
            return CheckNpe.checkEqual(((C769020TzN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorCropTouchLayer$MagicMoveCropData:%s,%s", LIZ());
    }

    public C769020TzN(RectF start, RectF end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.LIZ = start;
        this.LIZIZ = end;
    }
}
