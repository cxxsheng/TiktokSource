package X;

import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.android.live.ai.impl.recognition.vision.helper.VisionTraceHelper;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.common.utility.BitmapUtils;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.ToLongFunction;

/* renamed from: X.0ZmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C913820ZmL implements InterfaceC913840ZmN {
    public static final C913820ZmL LJIIJJI = new C913820ZmL();
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final C913810ZmK LIZIZ = new C913810ZmK(this);
    public final Deque<String> LIZJ = new ArrayDeque();
    public int LIZLLL = 0;
    public int LJ = 0;
    public final Map<Integer, Long> LJFF = new HashMap();
    public final int LJI;
    public final int LJII;
    public final float LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;

    public final void LIZLLL() {
        this.LIZ.set(false);
        LJ();
    }

    public final double LIZ() {
        double dLongValue = 0.0d;
        while (((HashMap) this.LJFF).values().iterator().hasNext()) {
            dLongValue += ((Long) r6.next()).longValue();
        }
        return dLongValue / ((HashMap) this.LJFF).values().size();
    }

    public C913820ZmL() {
        C911940ZjJ c911940ZjJ = C911940ZjJ.LIZ;
        this.LJI = c911940ZjJ.getValue().LJIILL();
        this.LJII = c911940ZjJ.getValue().LJIILIIL();
        this.LJIIIIZZ = c911940ZjJ.getValue().LJIILJJIL();
        this.LJIIIZ = c911940ZjJ.getValue().LJ();
        this.LJIIJ = c911940ZjJ.getValue().LIZIZ();
    }

    public final void LJ() {
        if (((ArrayDeque) this.LIZJ).isEmpty()) {
            LIZJ();
            return;
        }
        int i = this.LIZLLL;
        if (i > 0 && i % 100 == 0) {
            LIZJ();
        }
        if (this.LIZ.get()) {
            return;
        }
        String str = (String) ((ArrayDeque) this.LIZJ).poll();
        if (!FileUtils.checkFileExists(str)) {
            return;
        }
        this.LIZ.set(true);
        String strSubstring = str.substring(str.lastIndexOf(47) + 1);
        if (strSubstring.contains(".")) {
            strSubstring.substring(0, strSubstring.lastIndexOf(46));
        }
        Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(str);
        if (this.LJIIIZ) {
            int i2 = this.LJIIJ;
            if (i2 != 0) {
                if (i2 == 1) {
                    bitmapFromSD = VisionTraceHelper.LIZJ(bitmapFromSD, this.LJIIIIZZ);
                }
            } else {
                bitmapFromSD = VisionTraceHelper.LIZIZ(this.LJI, this.LJII, bitmapFromSD);
            }
        }
        if (bitmapFromSD == null) {
            LIZLLL();
        } else {
            C913810ZmK c913810ZmK = this.LIZIZ;
            c913810ZmK.LIZJ(bitmapFromSD, c913810ZmK);
        }
    }

    public final void LIZJ() {
        Object[] objArr = new Object[11];
        objArr[0] = Integer.valueOf(this.LIZLLL);
        objArr[1] = Integer.valueOf(this.LJ);
        objArr[2] = Long.valueOf(((Long) Collections.max(((HashMap) this.LJFF).values())).longValue());
        objArr[3] = Long.valueOf(((Long) Collections.min(((HashMap) this.LJFF).values())).longValue());
        objArr[4] = Double.valueOf(LIZ());
        double dLIZ = LIZ();
        Iterator it = ((HashMap) this.LJFF).values().iterator();
        double dPow = 0.0d;
        while (it.hasNext()) {
            dPow += Math.pow(((Long) it.next()).longValue() - dLIZ, 2.0d);
        }
        objArr[5] = Double.valueOf(Math.sqrt(dPow / ((HashMap) this.LJFF).values().size()));
        objArr[6] = Double.valueOf(LIZIZ(50));
        objArr[7] = Double.valueOf(LIZIZ(80));
        objArr[8] = Double.valueOf(LIZIZ(90));
        objArr[9] = Double.valueOf(LIZIZ(95));
        objArr[10] = Double.valueOf(LIZIZ(99));
        String.format("识别耗时：idCount: %d, validResultCount: %d, max=%d, min=%d, avg=%f, std=%f, pct50=%f, pct80=%f, pct90=%f, pct95=%f, pct99=%f", objArr);
    }

    public final double LIZIZ(int i) {
        double d = i / 100.0d;
        long[] array = new long[0];
        if (Build.VERSION.SDK_INT >= 24) {
            array = ((HashMap) this.LJFF).values().stream().mapToLong(new ToLongFunction() { // from class: X.0ZmM
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((Long) obj).longValue();
                }
            }).toArray();
        }
        Arrays.sort(array);
        double length = (array.length - 1) * d;
        int iFloor = (int) Math.floor(length);
        if (iFloor == ((int) Math.ceil(length))) {
            return array[iFloor];
        }
        double d2 = length - iFloor;
        return array[iFloor] + ((array[r2] - r0) * d2);
    }
}
