package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770550U4k {
    public final Function0<String> LIZ;
    public final Function0<String> LIZIZ;
    public final Function0<String> LIZJ;
    public final Function0<Size> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C770550U4k) {
            return CheckNpe.checkEqual(((C770550U4k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingLocalCompileInput:%s,%s,%s,%s", LIZ());
    }

    public C770550U4k(Function0<String> basePath, Function0<String> blendPath, Function0<String> saveDirPath, Function0<Size> outputSize) {
        Intrinsics.checkNotNullParameter(basePath, "basePath");
        Intrinsics.checkNotNullParameter(blendPath, "blendPath");
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        Intrinsics.checkNotNullParameter(outputSize, "outputSize");
        this.LIZ = basePath;
        this.LIZIZ = blendPath;
        this.LIZJ = saveDirPath;
        this.LIZLLL = outputSize;
    }
}
