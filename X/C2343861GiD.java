package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343861GiD {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://aweme.snssdk.com");
        sb.append("/xigua/video/app/creator/delete/video/");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = LIZ("/xigua/video/app/user/set_top/v1/");
        LIZJ = LIZ("/xigua/video/app/user/unset_top/v1/");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://aweme.snssdk.com");
        sb2.append("/xigua/video/app/creator/hide/video/");
        LIZLLL = StringBuilderCache.release(sb2);
        LJ = LIZ("/xigua/video/app/creator/publish/now/video/");
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://aweme.snssdk.com");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
