package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0Hud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460320Hud {
    public static final int LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tencent");
        String str = File.separator;
        sb.append(str);
        sb.append("msflogs");
        sb.append(str);
        sb.append("com");
        sb.append(str);
        sb.append("tencent");
        sb.append(str);
        sb.append("mobileqq");
        sb.append(str);
        StringBuilderCache.release(sb);
        LIZ = 1024;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C459670Hta.LIZ);
        sb2.append(str);
        sb2.append("logs");
        LIZIZ = StringBuilderCache.release(sb2);
    }
}
