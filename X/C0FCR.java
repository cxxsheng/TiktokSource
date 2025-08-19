package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FCR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FCR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i == 0) {
            return "Blocking";
        }
        if (i == 1) {
            return "Optional";
        }
        if (i == 2) {
            return "Async";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid(value=");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
