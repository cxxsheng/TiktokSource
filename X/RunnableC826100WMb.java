package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0WMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class RunnableC826100WMb implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final int b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = this.b;
            if (i != 2) {
                if (i == 4) {
                    LIZ();
                    return;
                }
                return;
            }
            LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.PageTracer$PageInfoRecordTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZ() {
        if (((ConcurrentHashMap) C826090WMa.LJIIJ).get(this.a) == null) {
            C826130WMe c826130WMe = new C826130WMe(this.a, r1.size());
            C826090WMa.LIZJ().getClass();
            C826090WMa.LJIIIIZZ(c826130WMe);
        }
        LinkedList linkedList = (LinkedList) C826090WMa.LJII;
        if (linkedList.size() >= 60) {
            linkedList.remove(0);
        }
        C826120WMd c826120WMd = new C826120WMd(this.a);
        c826120WMd.LIZIZ = System.currentTimeMillis();
        int iLastIndexOf = linkedList.lastIndexOf(c826120WMd);
        if (iLastIndexOf >= 0) {
            if (((C826120WMd) linkedList.get(iLastIndexOf)).LIZJ > 0) {
                linkedList.add(c826120WMd);
                return;
            }
            return;
        }
        linkedList.add(c826120WMd);
    }

    public final void LIZIZ() {
        C826120WMd c826120WMd = new C826120WMd(this.a);
        List<C826120WMd> list = C826090WMa.LJII;
        int iLastIndexOf = ((LinkedList) list).lastIndexOf(c826120WMd);
        if (iLastIndexOf >= 0) {
            C826120WMd c826120WMd2 = (C826120WMd) ((LinkedList) list).get(iLastIndexOf);
            c826120WMd2.LIZJ = System.currentTimeMillis();
            C826130WMe c826130WMe = (C826130WMe) ((ConcurrentHashMap) C826090WMa.LJIIJ).get(this.a);
            if (c826130WMe != null) {
                C826110WMc c826110WMc = c826130WMe.LJFF;
                if (c826110WMc != null) {
                    c826120WMd2.LIZLLL = c826110WMc.LIZ();
                }
                C826110WMc c826110WMc2 = c826130WMe.LJI;
                if (c826110WMc2 != null) {
                    c826120WMd2.LJ = c826110WMc2.LIZ();
                }
                C826110WMc c826110WMc3 = c826130WMe.LJII;
                if (c826110WMc3 != null) {
                    c826120WMd2.LJFF = c826110WMc3.LIZ();
                }
                C826110WMc c826110WMc4 = c826130WMe.LJIIIIZZ;
                if (c826110WMc4 != null) {
                    c826120WMd2.LJI = c826110WMc4.LIZ();
                }
            }
        }
    }

    public RunnableC826100WMb(String str, int i) {
        this.a = str;
        this.b = i;
    }
}
