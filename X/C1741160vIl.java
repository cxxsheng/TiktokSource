package X;

import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0vIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741160vIl {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileUtils.getFilesDirPath(C1740710vI2.LIZJ()));
        sb.append("/clonex_multi_emojis/");
        sb.append(C1740940vIP.LIZLLL());
        sb.append('/');
        return StringBuilderCache.release(sb);
    }
}
