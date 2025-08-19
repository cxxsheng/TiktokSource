package X;

import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Array;

/* renamed from: X.19jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21664019jf {
    public static final long[][] LJIIJ = {new long[]{60000, 0, 12}, new long[]{120000, 5, 1}, new long[]{240000, 5, 1}, new long[]{480000, 4, 1}, new long[]{960000, 2, 1}};
    public final String LIZ;
    public final C21665019jp LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public int LJFF;
    public long LJI;
    public long LJII;
    public long[][] LJIIIIZZ;
    public final C21670419kh LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mPrefix=");
        sb.append(this.LIZ);
        sb.append(", mTableIndex=");
        sb.append(this.LIZJ);
        sb.append(", mHasSendCount=");
        sb.append(this.LIZLLL);
        sb.append(", mHasSendPackCount=");
        sb.append(this.LJ);
        sb.append(", mContinueSuccSendCount=");
        sb.append(this.LJFF);
        sb.append(", mLastSendTime=");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public C21664019jf(String str, C21665019jp c21665019jp, C21670419kh c21670419kh) {
        this.LIZIZ = c21665019jp;
        this.LIZ = str;
        this.LJIIIZ = c21670419kh;
        this.LIZJ = 0;
        SharedPreferences sharedPreferences = c21665019jp.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("downgrade_time");
        if (System.currentTimeMillis() - sharedPreferences.getLong(StringBuilderCache.release(sb), 0L) < 10800000) {
            SharedPreferences sharedPreferences2 = c21665019jp.LJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("downgrade_index");
            this.LIZJ = sharedPreferences2.getInt(StringBuilderCache.release(sb2), 0);
        } else {
            SharedPreferences.Editor editorEdit = c21665019jp.LJ.edit();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("downgrade_time");
            SharedPreferences.Editor editorRemove = editorEdit.remove(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("downgrade_index");
            editorRemove.remove(StringBuilderCache.release(sb4)).apply();
        }
        long[][] jArr = LJIIJ;
        this.LJIIIIZZ = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 5, jArr[0].length);
        int i = 0;
        do {
            long[] jArr2 = jArr[i];
            System.arraycopy(jArr2, 0, this.LJIIIIZZ[i], 0, jArr2.length);
            i++;
        } while (i < 5);
        C21670419kh c21670419kh2 = this.LJIIIZ;
        if (c21670419kh2 != null) {
            int i2 = c21670419kh2.LIZ;
            if (i2 == 0) {
                this.LJIIIIZZ[0][2] = 2147483647L;
            } else if (-1 != i2) {
                this.LJIIIIZZ[0][2] = 60;
            }
            long j = c21670419kh2.LIZLLL;
            if (j > 0) {
                int i3 = 1;
                while (true) {
                    long[][] jArr3 = this.LJIIIIZZ;
                    if (i3 < jArr3.length) {
                        if (i3 == 1) {
                            jArr3[i3][0] = 2 * j;
                        } else {
                            jArr3[i3][0] = jArr3[i3 - 1][0] * 2;
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
