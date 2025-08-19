package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: X.16EK, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16EK {
    public final Method LIZ;
    public final C16EL[] LIZIZ;
    public final String[] LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MethodInfo{method=");
        sb.append(this.LIZ);
        sb.append(", args=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", events=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C16EK(Method method, C16EL[] c16elArr, String[] strArr) {
        this.LIZ = method;
        this.LIZIZ = c16elArr;
        this.LIZJ = strArr;
    }
}
