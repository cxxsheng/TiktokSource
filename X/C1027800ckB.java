package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ckB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027800ckB {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2, String str3, String str4, String str5) {
        String strRelease;
        String strRelease2;
        if (str == null || str2 == null) {
            return null;
        }
        String strRelease3 = "";
        if (!C1027390cjW.LIZ(str3)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('_');
            sb.append(str3);
            strRelease = StringBuilderCache.release(sb);
        }
        if (!C1027390cjW.LIZ(str4)) {
            strRelease2 = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            sb2.append(str4);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        if (C1027390cjW.LIZ(str5)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('_');
            sb3.append(str5);
            strRelease3 = StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append('_');
        sb4.append(str2);
        sb4.append(strRelease);
        sb4.append(strRelease2);
        sb4.append(strRelease3);
        return StringBuilderCache.release(sb4);
    }
}
