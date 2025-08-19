package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0I88, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I88 {
    public static Uri LIZ(Context context, File file) {
        if (context != null && Build.VERSION.SDK_INT >= 24 && context.getApplicationInfo().targetSdkVersion >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(".fileprovider");
            return FileProvider.getUriForFile(context, StringBuilderCache.release(sb), file);
        }
        return Uri.fromFile(file);
    }
}
