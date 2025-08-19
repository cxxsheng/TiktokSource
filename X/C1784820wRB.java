package X;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784820wRB {
    public static final int LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    static {
        int i = Build.VERSION.SDK_INT;
        LIZ = i;
        String str = Build.DEVICE;
        LIZIZ = str;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        LIZJ = str3;
        LIZLLL = Build.HARDWARE;
        LJ = Build.BRAND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(i);
        StringBuilderCache.release(sb);
    }
}
