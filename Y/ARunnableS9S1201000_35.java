package Y;

import X.C1787240wV5;
import X.InterfaceC1777660wFd;
import X.InterfaceC1787130wUu;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.cut_downloader.AbsDownloadService;
import com.ss.android.vesdk.VEImage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ARunnableS9S1201000_35 implements Runnable {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS9S1201000_35 aRunnableS9S1201000_35) {
        VEImage this$0 = (VEImage) aRunnableS9S1201000_35.l1;
        String path = aRunnableS9S1201000_35.s0;
        int i = aRunnableS9S1201000_35.i3;
        InterfaceC1777660wFd addNewLayer = (InterfaceC1777660wFd) aRunnableS9S1201000_35.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(path, "$path");
        Intrinsics.checkNotNullParameter(addNewLayer, "$addNewLayer");
        TEImageInterface tEImageInterface = this$0.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.addNewLayer(path, i, false);
        }
        addNewLayer.LJFF();
        this$0.LIZJ();
        this$0.LJ(this$0.LIZLLL, false);
    }

    public static final void run$1(ARunnableS9S1201000_35 aRunnableS9S1201000_35) {
        int i = aRunnableS9S1201000_35.i3;
        String url = aRunnableS9S1201000_35.s0;
        C1787240wV5 this$0 = (C1787240wV5) aRunnableS9S1201000_35.l1;
        AbsDownloadService this$1 = (AbsDownloadService) aRunnableS9S1201000_35.l2;
        Intrinsics.checkNotNullParameter(url, "$url");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        Iterator<Integer> it = this$0.LIZJ.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            List list = (List) ((LinkedHashMap) this$1.b).get(Integer.valueOf(iIntValue));
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    try {
                        ((InterfaceC1787130wUu) it2.next()).onError(url, i);
                    } catch (RemoteException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cut14.abs50", "err8", "android/os/RemoteException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        this$0.LIZJ.clear();
        this$1.c.remove(this$0.LIZ);
    }

    public ARunnableS9S1201000_35(int i, String str, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
