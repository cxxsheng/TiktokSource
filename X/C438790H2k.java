package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0H2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438790H2k {
    public static Uri LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        sb.append(context.getPackageName());
        sb.append(".reparo");
        return Uri.parse(StringBuilderCache.release(sb));
    }
}
