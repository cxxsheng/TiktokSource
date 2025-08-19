package Y;

import X.AbstractC1273700j8n;
import X.C1257580iin;
import X.C1263120irj;
import X.C1263420isD;
import X.C1273480j8R;
import X.C1273520j8V;
import X.C1274920jAl;
import X.InterfaceC1273300j89;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.scalpel.slowlaunch.ISlowLaunchApi;
import com.bytedance.scalpel.slowlaunch.SlowLaunchModel;
import com.bytedance.scalpel.slowlaunch.WeightSlowLaunch;
import com.ss.android.ugc.aweme.application.AwemeApplicationImpl;
import com.ss.android.ugc.aweme.legoImp.task.FastEventBusConfigTask;
import com.ss.android.ugc.aweme.memory.MemoryStateRig;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventbusPreloadFacade;

/* loaded from: classes21.dex */
public class ARunnableS17S0110000_27 implements Runnable {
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
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS17S0110000_27 aRunnableS17S0110000_27) {
        ((AwemeApplicationImpl) aRunnableS17S0110000_27.l0).LJIIIZ(aRunnableS17S0110000_27.z1);
    }

    public static final void run$3(ARunnableS17S0110000_27 aRunnableS17S0110000_27) {
        boolean z = aRunnableS17S0110000_27.z1;
        C1263120irj c1263120irj = (C1263120irj) aRunnableS17S0110000_27.l0;
        if (z) {
            MemoryStateRig.LJI(c1263120irj, C1263420isD.LIZ(), true, MemoryStateRig.ReportType.MAIN_WAIT_GC);
        } else {
            MemoryStateRig.LJI(c1263120irj, C1263420isD.LIZ(), true, MemoryStateRig.ReportType.AFTER_GC);
        }
    }

    public static final void run$2(ARunnableS17S0110000_27 aRunnableS17S0110000_27) {
        C1257580iin c1257580iin = (C1257580iin) aRunnableS17S0110000_27.l0;
        boolean z = aRunnableS17S0110000_27.z1;
        Map<String, PriorityQueue<C1257580iin>> map = FastEventBusConfigTask.a;
        Iterator<String> it = c1257580iin.LIZ().iterator();
        while (it.hasNext()) {
            EventbusPreloadFacade.tryPreloadRegisterInfoByName(it.next(), z);
        }
    }

    public static final void run$0(ARunnableS17S0110000_27 aRunnableS17S0110000_27) {
        final WeightSlowLaunch this$0 = (WeightSlowLaunch) aRunnableS17S0110000_27.l0;
        boolean z = aRunnableS17S0110000_27.z1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJII().LIZLLL(false);
        SlowLaunchModel slowLaunchModelLJII = this$0.LJII();
        long jLIZLLL = SAppContext.LIZ.LIZLLL();
        InterfaceC1273300j89 interfaceC1273300j89 = new InterfaceC1273300j89() { // from class: X.0jA9
            @Override // X.InterfaceC1273300j89
            public final void onError(String str) {
            }

            @Override // X.InterfaceC1273300j89
            public final void LIZ(C1273200j7z response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this$0.LJII().getClass();
                SlowLaunchModel.LIZIZ();
            }
        };
        if (((CopyOnWriteArrayList) slowLaunchModelLJII.LIZJ.getValue()).size() != 0) {
            if (z) {
                ISlowLaunchApi.Companion companion = ISlowLaunchApi.LIZ;
                C1274920jAl c1274920jAlLJ = slowLaunchModelLJII.LJ(jLIZLLL, false, interfaceC1273300j89);
                companion.getClass();
                ISlowLaunchApi.Companion.LIZ(c1274920jAlLJ);
            }
            slowLaunchModelLJII.LIZ();
        }
    }

    public static final void run$4(ARunnableS17S0110000_27 aRunnableS17S0110000_27) {
        AbstractC1273700j8n abstractC1273700j8n;
        C1273480j8R this$0 = (C1273480j8R) aRunnableS17S0110000_27.l0;
        boolean z = aRunnableS17S0110000_27.z1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (C1273520j8V c1273520j8V : this$0.LIZIZ) {
            c1273520j8V.getClass();
            LinkedList linkedList = new LinkedList();
            c1273520j8V.LIZIZ.LIZ(linkedList, z);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof AbstractC1273700j8n) && (abstractC1273700j8n = (AbstractC1273700j8n) next) != null) {
                    PerfDataManager.LIZIZ(abstractC1273700j8n.LIZ, abstractC1273700j8n.LIZIZ(), abstractC1273700j8n.LIZ());
                }
            }
        }
    }

    public ARunnableS17S0110000_27(AwemeApplicationImpl awemeApplicationImpl, int i) {
        this.$t = i;
        this.l0 = awemeApplicationImpl;
        this.z1 = false;
    }

    public ARunnableS17S0110000_27(WeightSlowLaunch weightSlowLaunch, int i) {
        this.$t = i;
        this.l0 = weightSlowLaunch;
        this.z1 = true;
    }

    public ARunnableS17S0110000_27(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
