package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0in8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260270in8 {
    public static volatile boolean LIZIZ;
    public static File LIZJ;
    public static File LIZLLL;
    public static File LJ;
    public static File LJFF;
    public static final C1260270in8 LJI = new C1260270in8();
    public boolean LIZ;

    public static File LIZ() {
        File file = LJFF;
        if (file != null) {
            return file;
        }
        if (!LIZIZ) {
            File file2 = new File(C1264990iuk.LJFF(), "processTrack");
            LIZJ = file2;
            C1265480ivX.LIZJ(file2);
            File file3 = new File(LIZJ, String.valueOf(C1264990iuk.LIZIZ() / 86400000));
            LIZLLL = file3;
            C1265480ivX.LIZJ(file3);
            File file4 = new File(LIZLLL, C442860HIb.LIZJ());
            LJ = file4;
            C1265480ivX.LIZJ(file4);
            LIZIZ = true;
        }
        if (LJ != null) {
            File file5 = new File(LJ, String.valueOf(C1264990iuk.LIZIZ()));
            LJFF = file5;
            return file5;
        }
        return LJFF;
    }

    public static File LIZIZ(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strValueOf = String.valueOf(j / 86400000);
        String strValueOf2 = String.valueOf(j);
        File fileLJFF = C1264990iuk.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processTrack");
        String str2 = File.separator;
        sb.append(str2);
        sb.append(strValueOf);
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append(strValueOf2);
        return new File(fileLJFF, StringBuilderCache.release(sb));
    }
}
