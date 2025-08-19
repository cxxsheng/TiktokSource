package X;

import android.os.Build;
import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0ivg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265570ivg {
    public static void LIZ(int i, File file) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append("/anr_config.txt");
        C1265780iw1 c1265780iw1 = new C1265780iw1(StringBuilderCache.release(sb));
        c1265780iw1.LJIIIZ();
        c1265780iw1.LJII("oom_adj");
        c1265780iw1.LIZIZ(i);
        c1265780iw1.LJIIIIZZ();
        c1265780iw1.LJII("enable_upload_bg_anr");
        c1265780iw1.LJFF(false);
        c1265780iw1.LJIIIIZZ();
        c1265780iw1.LJII("enable_new_anr");
        c1265780iw1.LJFF(C1264740iuL.LIZIZ);
        if (Build.VERSION.SDK_INT >= 24) {
            long startElapsedRealtime = C1264990iuk.LIZ().LJ - Process.getStartElapsedRealtime();
            c1265780iw1.LJIIIIZZ();
            c1265780iw1.LJII("init_sub_launch_time");
            c1265780iw1.LIZJ(startElapsedRealtime);
        }
        c1265780iw1.LJIIJ();
        c1265780iw1.LJI();
    }
}
