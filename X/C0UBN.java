package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UBN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBN {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UBN) {
            return CheckNpe.checkEqual(((C0UBN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OutputPaths:%s,%s", LIZ());
    }

    public C0UBN(String imgPath, String editDataPath) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(editDataPath, "editDataPath");
        this.LIZ = imgPath;
        this.LIZIZ = editDataPath;
    }
}
