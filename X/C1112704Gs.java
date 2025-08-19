package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1112704Gs {
    public final Drawable LIZ;
    public final Drawable LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1112704Gs) {
            return CheckNpe.checkEqual(((C1112704Gs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThemedDrawables:%s,%s", LIZ());
    }

    public C1112704Gs(Drawable dayDrawable, Drawable nightDrawable) {
        Intrinsics.checkNotNullParameter(dayDrawable, "dayDrawable");
        Intrinsics.checkNotNullParameter(nightDrawable, "nightDrawable");
        this.LIZ = dayDrawable;
        this.LIZIZ = nightDrawable;
    }
}
