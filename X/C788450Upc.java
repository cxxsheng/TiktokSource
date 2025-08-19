package X;

import com.bytedance.android.anniex.scene.next.base.PredictElementType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Upc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788450Upc<T> {
    public final PredictElementType LIZ;
    public final T LIZIZ;
    public final double LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Prediction(elementType=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", confidence=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        if (t2 != null) {
            iHashCode = t2.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C788450Upc)) {
            return false;
        }
        C788450Upc c788450Upc = (C788450Upc) obj;
        if (this.LIZ == c788450Upc.LIZ && Intrinsics.areEqual(this.LIZIZ, c788450Upc.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C788450Upc(PredictElementType elementType, T t2, double d) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.LIZ = elementType;
        this.LIZIZ = t2;
        this.LIZJ = d;
    }
}
