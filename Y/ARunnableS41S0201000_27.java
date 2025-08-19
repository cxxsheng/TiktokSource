package Y;

import X.AbstractC1261460ip3;
import X.C1261340ior;
import X.C1274320j9n;
import X.RunnableC1261360iot;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public class ARunnableS41S0201000_27 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static final void run$1(ARunnableS41S0201000_27 aRunnableS41S0201000_27) {
        C1274320j9n c1274320j9n = (C1274320j9n) aRunnableS41S0201000_27.l0;
        c1274320j9n.LIZJ.LIZ(aRunnableS41S0201000_27.i2, aRunnableS41S0201000_27.l1);
    }

    public static final void run$0(ARunnableS41S0201000_27 aRunnableS41S0201000_27) {
        RunnableC1261360iot runnableC1261360iot = (RunnableC1261360iot) aRunnableS41S0201000_27.l0;
        int i = aRunnableS41S0201000_27.i2;
        RunnableC1261360iot runnableC1261360iot2 = (RunnableC1261360iot) aRunnableS41S0201000_27.l1;
        Integer numPeek = runnableC1261360iot.a.peek();
        runnableC1261360iot.a.offer(Integer.valueOf(i));
        Integer numPeek2 = runnableC1261360iot.a.peek();
        if (numPeek2 != null) {
            if (!numPeek2.equals(numPeek)) {
                QmiHandler.removeCallbacks2(RunnableC1261360iot.b, runnableC1261360iot2);
                RunnableC1261360iot.b.postDelayed(runnableC1261360iot2, numPeek2.intValue());
            }
            if (runnableC1261360iot.a.size() == 1) {
                Iterator it = ((CopyOnWriteArrayList) C1261340ior.LJIIJ.LIZ).iterator();
                while (it.hasNext()) {
                    AbstractC1261460ip3 abstractC1261460ip3 = (AbstractC1261460ip3) it.next();
                    if (abstractC1261460ip3 != null) {
                        abstractC1261460ip3.LJFF();
                    }
                }
            }
        }
    }

    public ARunnableS41S0201000_27(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
