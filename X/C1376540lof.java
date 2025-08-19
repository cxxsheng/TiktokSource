package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376540lof {
    public final String LIZ;
    public final Size LIZIZ;

    public C1376540lof() {
        this((Size) null, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376540lof) {
            return CheckNpe.checkEqual(((C1376540lof) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskConfig$CompressConfig:%s,%s", LIZ());
    }

    public C1376540lof(String compressDirPath, Size compressLimitSize) {
        Intrinsics.checkNotNullParameter(compressDirPath, "compressDirPath");
        Intrinsics.checkNotNullParameter(compressLimitSize, "compressLimitSize");
        this.LIZ = compressDirPath;
        this.LIZIZ = compressLimitSize;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1376540lof(Size size, int i) {
        String str;
        if ((i & 1) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(str, (i & 2) != 0 ? new Size(-1, -1) : size);
    }
}
