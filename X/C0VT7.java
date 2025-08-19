package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.account.TTAccountInit;

/* renamed from: X.0VT7, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VT7 {
    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(TTAccountInit.getConfig().host());
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
