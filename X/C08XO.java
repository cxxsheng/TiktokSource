package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08XO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08XO {
    public final String LIZ;
    public final int LIZIZ;
    public final Drawable LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08XO) {
            return CheckNpe.checkEqual(((C08XO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChangeButtonModel:%s,%s,%s,%s", LIZ());
    }

    public C08XO(int i, Drawable bgDrawable, String text, String scheme) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(bgDrawable, "bgDrawable");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = bgDrawable;
        this.LIZLLL = scheme;
    }
}
