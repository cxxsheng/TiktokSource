package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09I5, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09I5<R> {
    public static final /* synthetic */ int LIZ = 0;

    public String toString() {
        if (this instanceof C09I9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Success[data=");
            sb.append(((C09I9) this).LIZIZ);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }
        if (this instanceof C09IA) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error[exception=");
            sb2.append(((C09IA) this).LIZIZ);
            sb2.append(']');
            return StringBuilderCache.release(sb2);
        }
        if (Intrinsics.areEqual(this, C09I6.LIZIZ)) {
            return "Loading";
        }
        throw new NoWhenBranchMatchedException();
    }
}
