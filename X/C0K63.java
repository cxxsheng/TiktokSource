package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0K63, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K63 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(l);
        return StringBuilderCache.release(sb);
    }
}
