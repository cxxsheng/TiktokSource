package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420430GTu extends AbstractC420440GTv {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C420430GTu() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420430GTu) {
            return CheckNpe.checkEqual(((C420430GTu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskSplitModel:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C420430GTu(int i) {
        this(20, 1, 1);
    }

    public C420430GTu(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
