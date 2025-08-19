package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0To9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762060To9 {
    public final Rect LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C762060To9) {
            return CheckNpe.checkEqual(((C762060To9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocationChangeInfo:%s,%s", LIZ());
    }

    public C762060To9(Rect rect, boolean z) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = rect;
        this.LIZIZ = z;
    }
}
