package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0FHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391660FHd {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        String strRepeat = StringsKt__StringsJVMKt.repeat("H", 10);
        LIZ = strRepeat;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strRepeat);
        sb.append('\n');
        sb.append(strRepeat);
        LIZIZ = StringBuilderCache.release(sb);
    }
}
