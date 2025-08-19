package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0R4W, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R4W extends C0R4V {
    public static final C0R4W LIZ = new C0R4W();
    public static int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDownFinish { countDownMode = ");
        sb.append(LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }
}
