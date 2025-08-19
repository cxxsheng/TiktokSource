package X;

import android.content.Context;
import android.os.Environment;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0zFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1893050zFk {
    public String LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        sb.append("/Camera/");
        return StringBuilderCache.release(sb);
    }
}
