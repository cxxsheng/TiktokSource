package X;

import android.content.Context;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import com.ss.ttm.player.TTPlayerClient;
import com.ss.ttm.player.TTPlayerConfiger;
import java.util.HashMap;

/* renamed from: X.0wOS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1783130wOS {
    public abstract int LIZIZ(int i, int i2);

    public abstract int LIZJ(int i, int i2);

    public abstract void LIZLLL(long j);

    public abstract void LJ(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler);

    public abstract void LJFF(Surface surface, int i);

    public static synchronized C1783120wOR LIZ(Context context, TTPlayerClient tTPlayerClient, HashMap map, C469290ILs c469290ILs) {
        C469290ILs c469290ILs2;
        int iIntValue;
        int iIntValue2;
        C1783120wOR c1783120wORLJI;
        if (c469290ILs == null) {
            c469290ILs2 = new C469290ILs(null);
        } else {
            c469290ILs2 = c469290ILs;
        }
        if (map == null || map.get(33) == null) {
            iIntValue = 1;
        } else {
            iIntValue = ((Integer) map.get(33)).intValue();
        }
        c469290ILs2.LIZIZ(42097, iIntValue);
        if (map == null || map.get(43) == null) {
            iIntValue2 = 0;
        } else {
            iIntValue2 = ((Integer) map.get(43)).intValue();
        }
        c469290ILs2.LIZIZ(42098, iIntValue2);
        c1783120wORLJI = C1783120wOR.LJI(tTPlayerClient, context, c469290ILs2);
        if (c469290ILs == null) {
            c1783120wORLJI.LJ = c469290ILs2;
        }
        TTPlayerConfiger.isPrintInfo();
        return c1783120wORLJI;
    }
}
