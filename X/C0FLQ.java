package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;

/* renamed from: X.0FLQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FLQ<T> {
    public final String LIZ;
    public final Function2<T, T, T> LIZIZ;
    public final boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccessibilityKey: ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0FLQ(String str) {
        this(str, AFLambdaS421S0000000_8.get$arr$(51));
    }

    public C0FLQ(String str, int i) {
        this(str);
        this.LIZJ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0FLQ(String str, Function2<? super T, ? super T, ? extends T> function2) {
        this.LIZ = str;
        this.LIZIZ = function2;
    }

    public C0FLQ(boolean z, String str, Function2 function2) {
        this(str, function2);
        this.LIZJ = z;
    }
}
