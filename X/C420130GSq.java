package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420130GSq {
    public final Function0<String> LIZ;
    public final Function0<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420130GSq) {
            return CheckNpe.checkEqual(((C420130GSq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingDecodeBinaryInput:%s,%s", LIZ());
    }

    public C420130GSq(Function0<String> binaryData, Function0<String> saveDirPath) {
        Intrinsics.checkNotNullParameter(binaryData, "binaryData");
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        this.LIZ = binaryData;
        this.LIZIZ = saveDirPath;
    }
}
