package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770530U4i {
    public final Function0<String> LIZ;
    public final Function0<String> LIZIZ;
    public final Function0<Size> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C770530U4i) {
            return CheckNpe.checkEqual(((C770530U4i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingCompressResourceInput:%s,%s,%s", LIZ());
    }

    public C770530U4i(Function0<String> originPath, Function0<String> saveDirPath, Function0<Size> limitSize) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        Intrinsics.checkNotNullParameter(limitSize, "limitSize");
        this.LIZ = originPath;
        this.LIZIZ = saveDirPath;
        this.LIZJ = limitSize;
    }
}
