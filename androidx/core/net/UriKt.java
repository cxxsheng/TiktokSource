package androidx.core.net;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UriKt {
    public static final Uri toUri(File file) {
        return Uri.fromFile(file);
    }

    public static final Uri toUri(String str) {
        return Uri.parse(str);
    }

    public static final File toFile(Uri uri) {
        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path != null) {
                return new File(path);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Uri path is null: ");
            sb.append(uri);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Uri lacks 'file' scheme: ");
        sb2.append(uri);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }
}
