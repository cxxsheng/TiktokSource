package X;

import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Z8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Z8 {
    public final Text LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07Z8)) {
            return false;
        }
        C07Z8 c07z8 = (C07Z8) obj;
        return Intrinsics.areEqual(this.LIZ, c07z8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c07z8.LIZIZ);
    }

    public final int hashCode() {
        Text text = this.LIZ;
        return ((text == null ? 0 : text.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FluctuatedAreaData(text=");
        sb.append(this.LIZ);
        sb.append(", abnormalType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07Z8(Text text, String abnormalType) {
        Intrinsics.checkNotNullParameter(abnormalType, "abnormalType");
        this.LIZ = text;
        this.LIZIZ = abnormalType;
    }
}
