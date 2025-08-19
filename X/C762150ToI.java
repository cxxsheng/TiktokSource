package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ToI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762150ToI {
    public final Bitmap LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C762150ToI) {
            return CheckNpe.checkEqual(((C762150ToI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartAnimationInfo:%s,%s,%s,%s", LIZ());
    }

    public C762150ToI(Bitmap content, float f, int i, int i2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
    }
}
