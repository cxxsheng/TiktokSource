package Y;

import X.C20154213mj;
import X.C20208413vT;
import X.C20208713vW;
import X.C20234413zf;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;
import java.util.HashMap;

/* loaded from: classes36.dex */
public class ARunnableS20S0110000_40 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS20S0110000_40 aRunnableS20S0110000_40) {
        C20154213mj c20154213mj;
        PowerFeedManager powerFeedManager = (PowerFeedManager) aRunnableS20S0110000_40.l0;
        boolean z = aRunnableS20S0110000_40.z1;
        if (powerFeedManager.f != null && (c20154213mj = powerFeedManager.i) != null && c20154213mj.LIZLLL != z) {
            c20154213mj.LIZLLL = z;
            powerFeedManager.r.run();
        }
    }

    public static final void run$0(ARunnableS20S0110000_40 aRunnableS20S0110000_40) {
        T t2;
        int iLIZ;
        C20234413zf c20234413zf = (C20234413zf) aRunnableS20S0110000_40.l0;
        boolean z = aRunnableS20S0110000_40.z1;
        int i = C20234413zf.Z;
        if (c20234413zf.isViewValid() && (t2 = c20234413zf.r) != 0 && t2.getModel() != null) {
            HashMap map = new HashMap();
            if (z && (iLIZ = C20208713vW.LIZ()) >= 0) {
                map.put("only_normal_video", String.valueOf(iLIZ));
                c20234413zf.lM("back", 0, ((C20208413vT) c20234413zf.r).j, map);
            }
        }
    }

    public ARunnableS20S0110000_40(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
