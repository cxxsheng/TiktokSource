package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ffp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400180Ffp {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
