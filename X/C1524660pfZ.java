package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524660pfZ {
    public final C1524670pfa LIZ;
    public final byte[] LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SignSuiteV2(signAlgorithm=");
        sb.append(this.LIZ);
        sb.append(", signature=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1524660pfZ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.argus.bean.SignSuiteV2");
        C1524660pfZ c1524660pfZ = (C1524660pfZ) obj;
        if (Intrinsics.areEqual(this.LIZ, c1524660pfZ.LIZ) && Arrays.equals(this.LIZIZ, c1524660pfZ.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1524660pfZ(C1524670pfa signAlgorithm, byte[] signature) {
        Intrinsics.checkNotNullParameter(signAlgorithm, "signAlgorithm");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.LIZ = signAlgorithm;
        this.LIZIZ = signature;
    }
}
