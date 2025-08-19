package X;

import android.os.Build;
import android.os.Bundle;

/* renamed from: X.0HE2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HE2 {
    public static final String[] LIZ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "_size", "width", "height", "relative_path", "_data", "datetaken", "orientation"};
    public static final String[] LIZIZ = {"_id", "_display_name", "date_modified", "date_added", "mime_type", "_size", "width", "height", "_data", "datetaken", "orientation"};

    public static Bundle LIZ() {
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 29) {
            bundle.putString("android:query-arg-sql-selection", null);
            bundle.putStringArray("android:query-arg-sql-selection-args", null);
            bundle.putString("android:query-arg-sql-sort-order", "_id DESC");
        }
        return bundle;
    }
}
