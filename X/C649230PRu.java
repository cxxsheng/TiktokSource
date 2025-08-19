package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649230PRu {
    public final int LIZ;
    public final int LIZIZ;

    public C649230PRu() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C649230PRu) {
            return CheckNpe.checkEqual(((C649230PRu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PauseResumeIcons:%s,%s", LIZ());
    }

    public /* synthetic */ C649230PRu(int i) {
        this(R.drawable.__res_0x7f086dce, R.drawable.__res_0x7f086dcf);
    }

    public C649230PRu(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
