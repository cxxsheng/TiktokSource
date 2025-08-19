package X;

import android.graphics.Paint;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04D4, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04D4 {
    public final float LIZ;
    public final String LIZIZ;
    public final Paint.Align LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04D4) {
            return CheckNpe.checkEqual(((C04D4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapePositionDebugView$LineInfo:%s,%s,%s", LIZ());
    }

    public C04D4(float f, String text, Paint.Align textAlign) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textAlign, "textAlign");
        this.LIZ = f;
        this.LIZIZ = text;
        this.LIZJ = textAlign;
    }
}
