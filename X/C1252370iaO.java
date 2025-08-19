package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.0iaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252370iaO {
    public Long[] LIZ;
    public final String LIZIZ;

    public C1252370iaO(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(Long[] lArr) {
        Arrays.sort(lArr);
        this.LIZ = lArr;
    }

    public final String LIZ(long j) {
        long jLongValue;
        Long[] lArr = this.LIZ;
        if (lArr == null) {
            return "";
        }
        int length = lArr.length;
        int i = 0;
        long jLongValue2 = Long.MIN_VALUE;
        while (true) {
            if (i < length) {
                Long l = lArr[i];
                if (j >= l.longValue()) {
                    jLongValue2 = l.longValue();
                    i++;
                } else {
                    jLongValue = l.longValue() - 1;
                    break;
                }
            } else {
                jLongValue = Long.MAX_VALUE;
                break;
            }
        }
        String strRelease = "[";
        if (jLongValue2 != Long.MIN_VALUE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(jLongValue2);
            sb.append(this.LIZIZ);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(" - ");
        String strRelease2 = StringBuilderCache.release(sb2);
        if (jLongValue != Long.MAX_VALUE) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(jLongValue);
            sb3.append(this.LIZIZ);
            strRelease2 = StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append("]");
        return StringBuilderCache.release(sb4);
    }

    public final void LIZIZ(long j, long j2) {
        int i = ((int) ((j - 0) / j2)) + 1;
        Long[] lArr = new Long[i];
        int i2 = 0;
        while (true) {
            int i3 = i - 1;
            if (i2 < i3) {
                lArr[i2] = Long.valueOf((i2 * j2) + 0);
                i2++;
            } else {
                lArr[i3] = Long.valueOf(j);
                LIZJ(lArr);
                return;
            }
        }
    }
}
