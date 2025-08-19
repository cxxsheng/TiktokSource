package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.random.Random;

/* renamed from: X.0LgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553460LgT {
    public static long LIZ = 1;
    public static long LIZIZ = 1;
    public static long LIZJ = 1;
    public static long LIZLLL = 1;
    public static int LJ;
    public static boolean LJFF;

    @JvmStatic
    public static final void LIZLLL() {
        LIZ = 0L;
        LIZIZ = 0L;
        LIZJ = 0L;
        LIZLLL = 0L;
        LJ = 0;
        LJFF = false;
    }

    @JvmStatic
    public static final void LIZJ() {
        if (LIZ > 0) {
            return;
        }
        LIZ = System.currentTimeMillis();
        IMLog.LIZIZ("media_choose_boost", "开始打开相册");
    }

    @JvmStatic
    public static final void LIZ() {
        if (LIZLLL > 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layout结束时间：");
        sb.append(jCurrentTimeMillis - LIZIZ);
        IMLog.LIZIZ("media_choose_boost", StringBuilderCache.release(sb));
        LIZLLL = jCurrentTimeMillis;
    }

    @JvmStatic
    public static final void LIZIZ(int i) {
        String str;
        if (LIZJ > 0) {
            return;
        }
        if (i == 2) {
            str = "首帧绘制完成";
        } else {
            str = "动画做完了";
        }
        IMLog.LIZIZ("media_choose_boost", str);
        int i2 = i | LJ;
        LJ = i2;
        if (i2 < 3 || !LJFF) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - LIZ;
        String str2 = C1848800y6N.LIZ;
        if (Random.Default.nextFloat() < 0.5f) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(j, "duration");
            C1866710yZG.LJFF("album_render_completion", c1849320y7D.builder());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("渲染结束时间：");
        sb.append(j);
        IMLog.LIZIZ("media_choose_boost", StringBuilderCache.release(sb));
        LIZJ = jCurrentTimeMillis;
    }
}
