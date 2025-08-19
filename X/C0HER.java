package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HER, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HER {
    public static final String[] LIZ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "_size", "width", "height", "relative_path", "_data", "datetaken", "orientation"};
    public static final String[] LIZIZ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "_size", "width", "height", "_data", "datetaken", "orientation"};
    public static final String[] LIZJ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "duration", "_size", "width", "height", "relative_path", "_data", "datetaken", "resolution", "orientation"};
    public static final String[] LIZLLL = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "duration", "_size", "width", "height", "_data", "datetaken", "resolution"};

    public static Cursor LIZ(Uri uri, Context context, int i, String[] strArr, String[] strArr2) {
        if (Build.VERSION.SDK_INT >= 29) {
            Bundle bundle = new Bundle();
            bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_modified"});
            bundle.putInt("android:query-arg-sort-direction", 1);
            bundle.putInt("android:query-arg-limit", i);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(context.getContentResolver(), uri, strArr, bundle, null);
        }
        ContentResolver contentResolver = context.getContentResolver();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("date_modified desc limit ");
        sb.append(i);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, strArr2, null, null, StringBuilderCache.release(sb));
    }
}
