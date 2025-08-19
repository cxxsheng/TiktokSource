package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.08M7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08M7 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        String strRelease;
        long j2 = 3600;
        long j3 = j / j2;
        long j4 = j % j2;
        long j5 = 60;
        long j6 = j4 / j5;
        long j7 = j % j5;
        StringBuilder sb = StringBuilderCache.get();
        String strRelease2 = "";
        if (j3 <= 0) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(j3);
            sb2.append(" 时");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (j6 > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            sb3.append(j6);
            sb3.append(" 分");
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        sb.append(' ');
        sb.append(j7);
        sb.append(" 秒");
        return StringBuilderCache.release(sb);
    }
}
