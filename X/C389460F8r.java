package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0F8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389460F8r {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C0F03 LIZ(Context context) {
        C0F04 c0f04LIZ;
        final float f = context.getResources().getConfiguration().fontScale;
        if (((Boolean) C0F06.LIZ.getValue()).booleanValue() || (c0f04LIZ = C883060Ydp.LIZ(f)) == null) {
            c0f04LIZ = new C0F04(f) { // from class: X.07x7
                public final float LIZ;

                public final Object[] LIZJ() {
                    return new Object[]{Float.valueOf(this.LIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C2070607x7) {
                        return CheckNpe.checkEqual(((C2070607x7) obj).LIZJ(), LIZJ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZJ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("LinearFontScaleConverter:%s", LIZJ());
                }

                @Override // X.C0F04
                public final float LIZ(float f2) {
                    return f2 * this.LIZ;
                }

                @Override // X.C0F04
                public final float LIZIZ(float f2) {
                    return f2 / this.LIZ;
                }

                {
                    this.LIZ = f;
                }
            };
        }
        return new C0F03(context.getResources().getDisplayMetrics().density, f, c0f04LIZ);
    }
}
