package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460830HvS {
    public static final Uri LIZ(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        if (Build.VERSION.SDK_INT >= 24 && context.getApplicationInfo().targetSdkVersion >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(".fileprovider");
            Uri uriForFile = FileProvider.getUriForFile(context, StringBuilderCache.release(sb), file);
            Intrinsics.checkNotNull(uriForFile);
            return uriForFile;
        }
        Uri uriFromFile = Uri.fromFile(file);
        Intrinsics.checkNotNull(uriFromFile);
        return uriFromFile;
    }
}
