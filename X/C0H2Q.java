package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0H2Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2Q {
    public static void LIZ(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("webx_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("webx_");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }
}
