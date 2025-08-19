package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ibE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252890ibE extends AbstractC1253150ibe {
    public final String LIZIZ;

    public final int hashCode() {
        return Arrays.hashCode(new String[]{this.LIZIZ});
    }

    @Override // X.AbstractC1253150ibe
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(":{destPageClassName = ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1252890ibE(String str) {
        super("SpecificDestPageMonitorMode");
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1252890ibE) && Intrinsics.areEqual(((C1252890ibE) obj).LIZIZ, this.LIZIZ)) {
            return true;
        }
        return false;
    }
}
