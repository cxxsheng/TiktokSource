package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0SbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728610SbI extends AbstractC728630SbK {
    public C728610SbI(int i, int i2) {
        super(i, i2);
    }

    public final String LIZ(int i, String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("text_sticker_");
        sb2.append(i);
        sb2.append(System.currentTimeMillis());
        sb2.append(".png");
        return StringBuilderCache.release(sb2);
    }
}
