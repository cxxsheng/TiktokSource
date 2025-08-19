package Y;

import X.C1787240wV5;
import X.C1789370wYW;
import android.os.Binder;
import com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.BdpLynxModalServiceImpl;
import com.ss.android.ugc.cut_downloader.AbsDownloadService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ARunnableS51S1100000_35 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS51S1100000_35 aRunnableS51S1100000_35) {
        C1789370wYW c1789370wYW = (C1789370wYW) aRunnableS51S1100000_35.l1;
        c1789370wYW.b.LIZ(aRunnableS51S1100000_35.s0, Collections.emptyList());
    }

    public static final void run$2(ARunnableS51S1100000_35 aRunnableS51S1100000_35) {
        BdpLynxModalServiceImpl bdpLynxModalServiceImpl = (BdpLynxModalServiceImpl) aRunnableS51S1100000_35.l1;
        ((CopyOnWriteArraySet) bdpLynxModalServiceImpl.a).remove(aRunnableS51S1100000_35.s0);
    }

    public static final void run$0(ARunnableS51S1100000_35 aRunnableS51S1100000_35) {
        C1789370wYW c1789370wYW = (C1789370wYW) aRunnableS51S1100000_35.l1;
        c1789370wYW.b.LIZ(aRunnableS51S1100000_35.s0, new ArrayList(0));
    }

    public static final void run$3(ARunnableS51S1100000_35 aRunnableS51S1100000_35) {
        String str;
        AbsDownloadService this$0 = (AbsDownloadService) aRunnableS51S1100000_35.l1;
        String str2 = aRunnableS51S1100000_35.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1787240wV5 c1787240wV5 = (C1787240wV5) ((LinkedHashMap) this$0.c).get(str2);
        if (c1787240wV5 != null && ((str = c1787240wV5.LIZIZ) == null || new File(str).exists())) {
            c1787240wV5.LIZJ.add(Integer.valueOf(Binder.getCallingPid()));
            String str3 = c1787240wV5.LIZIZ;
            if (str3 != null) {
                c1787240wV5.LIZ(c1787240wV5.LIZ, str3);
                return;
            }
            return;
        }
        C1787240wV5 c1787240wV52 = new C1787240wV5(this$0, str2);
        this$0.c.put(str2, c1787240wV52);
        c1787240wV52.LIZJ.add(Integer.valueOf(Binder.getCallingPid()));
        String str4 = c1787240wV52.LIZIZ;
        if (str4 != null) {
            c1787240wV52.LIZ(c1787240wV52.LIZ, str4);
        }
        this$0.LIZ(str2, c1787240wV52);
    }

    public ARunnableS51S1100000_35(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
