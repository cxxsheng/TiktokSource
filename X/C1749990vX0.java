package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749990vX0 {
    public static int LIZIZ(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static long LIZJ(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final String LIZLLL(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public static final String LJ(Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public static void LIZ(IMModuleTag tag, String info, String str, Long l, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" ## ");
        sb.append(info);
        String strRelease = StringBuilderCache.release(sb);
        C1737540vCv.LIZ();
        if (l != null) {
            long jLongValue = l.longValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("time: ");
            sb2.append(jLongValue);
            sb2.append(" , ");
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (strRelease2 != null) {
                strRelease = strRelease2;
            }
        }
        IMLog2.LJIIJ(tag, strRelease, null);
    }
}
