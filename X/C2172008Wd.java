package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.08Wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2172008Wd {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2, C2172108We c2172108We) {
        String strRelease;
        int i = C2171908Wc.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(c2172108We.LIZ());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(c2172108We.LIZIZ());
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(c2172108We.LIZJ());
            strRelease = StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("&enter_from=");
        sb4.append(str2);
        return StringBuilderCache.release(sb4);
    }
}
