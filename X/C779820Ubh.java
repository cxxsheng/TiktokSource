package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.NovelConst;

/* renamed from: X.0Ubh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779820Ubh {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://novel_business?novel_page_type=novel_webview&url=https%3A%2F%2F");
        sb.append(NovelConst.INSTANCE.getHOST());
        sb.append("%2Ffeoffline%2Fnovel_phoenix%2Fdouyin%2Foffline-channel-v1.html&add_common=1");
        LIZ = StringBuilderCache.release(sb);
    }
}
