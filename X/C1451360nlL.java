package X;

import android.os.Build;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0nlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451360nlL {
    @JvmStatic
    public static void LIZIZ(String str) {
        C1451380nlN c1451380nlN = AbstractC1451370nlM.LIZLLL;
        if (str == null) {
            str = "";
        }
        c1451380nlN.getClass();
        c1451380nlN.LIZIZ = str;
    }

    @JvmStatic
    public static void LIZ(int i) {
        C1451380nlN c1451380nlN = AbstractC1451370nlM.LIZLLL;
        c1451380nlN.LIZIZ = "";
        c1451380nlN.LIZ = "";
        c1451380nlN.LIZJ = 0;
        c1451380nlN.LIZLLL = 0;
        c1451380nlN.LJ = 0;
        c1451380nlN.LJFF = 0L;
        c1451380nlN.LJI = 0L;
        c1451380nlN.LJII = false;
        c1451380nlN.LJIIIIZZ = false;
        if (Build.VERSION.SDK_INT >= 24) {
            Iterator<Map.Entry<String, Boolean>> it = FloatWindowTrace.LJIIIIZZ.entrySet().iterator();
            while (it.hasNext()) {
                FloatWindowTrace.LJIIIIZZ.put(it.next().getKey(), Boolean.FALSE);
            }
        } else {
            FloatWindowTrace floatWindowTrace = FloatWindowTrace.LJII;
        }
        AbstractC1451370nlM.LIZLLL.LIZJ = i;
    }
}
