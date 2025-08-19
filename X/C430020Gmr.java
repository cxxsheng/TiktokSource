package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430020Gmr {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C430020Gmr) {
            return CheckNpe.checkEqual(((C430020Gmr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCommentMaterialCopyResult:%s,%s,%s,%s", LIZ());
    }

    public C430020Gmr(String originPath, boolean z, int i, String path) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = originPath;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = path;
    }
}
