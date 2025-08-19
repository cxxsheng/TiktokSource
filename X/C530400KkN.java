package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0KkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530400KkN {
    public static Uri LIZ(Context context, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(".fileprovider");
            return FileProvider.getUriForFile(context, StringBuilderCache.release(sb), file);
        }
        return Uri.fromFile(file);
    }
}
