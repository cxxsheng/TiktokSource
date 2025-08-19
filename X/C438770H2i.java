package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0H2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438770H2i {
    public static Uri LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        sb.append(context.getPackageName());
        sb.append(".frankie");
        return Uri.parse(StringBuilderCache.release(sb));
    }
}
