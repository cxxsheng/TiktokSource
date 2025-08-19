package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I8A, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C0I8A {
    public static final Uri LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0I89.LIZ);
        sb.append(".wallpaperplugincaller");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("content://");
        sb2.append(strRelease);
        sb2.append("/");
        sb2.append("START_WALL_PAPER");
        LIZ = Uri.parse(StringBuilderCache.release(sb2));
    }
}
