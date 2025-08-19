package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803580VXl {
    @JvmStatic
    public static final void LIZ(String str, String str2) {
        LIZJ(3, str, str2, null);
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2) {
        LIZJ(4, str, str2, null);
    }

    public static void LIZJ(int i, String str, String str2, Throwable th) {
        if (i != 2) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(": ");
                        sb.append(str2);
                        C0VYC.LIZ("UCTwiceVerify", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(": ");
                    sb2.append(str2);
                    C0VYC.LIZJ("UCTwiceVerify", StringBuilderCache.release(sb2), th);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(": ");
                sb3.append(str2);
                C0VYC.LIZ.LIZ(5, "UCTwiceVerify", StringBuilderCache.release(sb3), th);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(": ");
            sb4.append(str2);
            C0VYC.LIZLLL("UCTwiceVerify", StringBuilderCache.release(sb4));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append(": ");
        sb5.append(str2);
        C0VYC.LIZ.LIZ(2, "UCTwiceVerify", StringBuilderCache.release(sb5), null);
    }
}
