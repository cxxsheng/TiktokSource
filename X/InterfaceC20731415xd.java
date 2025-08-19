package X;

import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.15xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20731415xd {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;

    static {
        String storageDir = UGFileUtilsKt.getStorageDir("/share", true);
        LIZ = storageDir;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(storageDir);
        sb.append("tmp/");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(storageDir);
        sb2.append("pic/");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(storageDir);
        sb3.append("out/");
        LIZLLL = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(storageDir);
        sb4.append("openPlatform/");
        LJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(storageDir);
        sb5.append("water/");
        LJFF = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(storageDir);
        sb6.append("multiImage/");
        LJI = StringBuilderCache.release(sb6);
    }
}
