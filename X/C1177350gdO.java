package X;

import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FloatingBgColor;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177350gdO implements C0ZDS {
    public final LinearLayout LIZ;
    public final FloatingBgColor LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1177350gdO) {
            return CheckNpe.checkEqual(((C1177350gdO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollBgColorHelper$ScrollColorData:%s,%s", LIZ());
    }

    public C1177350gdO(LinearLayout drawableContainer, FloatingBgColor color) {
        Intrinsics.checkNotNullParameter(drawableContainer, "drawableContainer");
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = drawableContainer;
        this.LIZIZ = color;
    }
}
