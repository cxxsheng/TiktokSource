package X;

import com.bytedance.gamecp.cloudgame_impl.helper.ProgressDataSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920350zxm {
    public final int LIZ;
    public final ProgressDataSource LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920350zxm) {
            return CheckNpe.checkEqual(((C1920350zxm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CGProgressData:%s,%s", LIZ());
    }

    public C1920350zxm(int i, ProgressDataSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = i;
        this.LIZIZ = source;
    }
}
