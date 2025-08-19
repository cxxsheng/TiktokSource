package X;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974180bLh {
    public final LruCache<String, Bitmap> LIZ = new LruCache<>(1000);
    public final List<String> LIZIZ = new ArrayList();
    public volatile boolean LIZJ = true;

    public final Bitmap LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZJ) {
            return this.LIZ.get(key);
        }
        return null;
    }

    public static String LIZIZ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append('#');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
