package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oP7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476020oP7 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final String LIZIZ;
    public C1476050oPA LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code = ");
        sb.append(this.LIZ);
        sb.append(", message = ");
        sb.append(this.LIZIZ);
        sb.append(", \ndata = {");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1476020oP7(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = i;
        this.LIZIZ = message;
    }
}
