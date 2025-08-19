package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZZ {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SZZ) {
            return CheckNpe.checkEqual(((C0SZZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VETextStickerPerformer$BitmapDescriptor:%s,%s,%s", LIZ());
    }

    public C0SZZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = 1;
        this.LIZJ = 1;
    }
}
