package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Pair;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.douyin.janna.api.CapabilityType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.13oA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20163113oA {
    public final Context LIZ;
    public final HandlerC20165413oX LIZIZ;
    public volatile boolean LIZJ;
    public int LJFF;
    public final C452120HhP LJIIL;
    public RunnableC20163013o9 LJIILIIL;
    public PowerManager LJIILJJIL;
    public C20163313oC LJIILL;
    public WeakReference<Surface> LJIILLIIL;
    public float LJIIZILJ;
    public float LIZLLL = -99.0f;
    public int LJ = -1;
    public int LJI = -1;
    public final Set<CapabilityType> LJII = new HashSet();
    public final Map<Integer, List<InterfaceC20165613oZ>> LJIIIIZZ = new HashMap();
    public boolean LJIIIZ = false;
    public final List<Pair<Float, Integer>> LJIIJ = new ArrayList();
    public WeakReference<Activity> LJIIJJI = null;

    public int LIZ(String str) {
        return -1;
    }

    public C20156413n5 LJFF(LocalDateTime localDateTime, LocalDateTime localDateTime2, long j) {
        return null;
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ(String str) {
    }

    public int LJIILIIL(String str, int i) {
        return -1;
    }

    public void LJIILJJIL(int i) {
    }

    public int LJIILLIIL(String str) {
        return -1;
    }

    public int LJIIZILJ(long j) {
        return -1;
    }

    public int LJIJ(long j) {
        return -1;
    }

    public int LJIJI(long j) {
        return -1;
    }

    public float LIZJ() {
        return this.LIZLLL;
    }

    public int LIZLLL() {
        return this.LJ;
    }

    public int LJ() {
        return this.LJIILJJIL.isPowerSaveMode() ? 1 : 0;
    }

    public void LJIIJJI() {
        this.LJFF = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oem power save mode get:");
        sb.append(this.LJFF);
        C1282260jMb.LIZIZ("BaseProcessor", StringBuilderCache.release(sb));
        LJIIJ(LIZIZ(this.LJFF));
    }

    public final boolean LJI(CapabilityType capabilityType) {
        return ((HashSet) this.LJII).contains(capabilityType);
    }

    public static C20037413Ll LIZIZ(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("open", i);
        return new C20037413Ll(11, bundle);
    }

    public final void LJIIJ(final C20037413Ll c20037413Ll) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveEventFromSystem:");
        sb.append(c20037413Ll);
        C1282260jMb.LIZ("BaseProcessor", StringBuilderCache.release(sb));
        post(new Runnable() { // from class: X.13oI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC20163113oA abstractC20163113oA = this.b;
                C20037413Ll c20037413Ll2 = c20037413Ll;
                synchronized (abstractC20163113oA.LJIIIIZZ) {
                    List list = (List) ((HashMap) abstractC20163113oA.LJIIIIZZ).get(Integer.valueOf(c20037413Ll2.LIZ));
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC20165613oZ) it.next()).onEvent(c20037413Ll2);
                        }
                    }
                }
            }
        });
    }

    public final boolean LJII(int i) {
        boolean z;
        synchronized (this.LJIIIIZZ) {
            List list = (List) ((HashMap) this.LJIIIIZZ).get(Integer.valueOf(i));
            if (list != null && !list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public AbstractC20163113oA(Context context) {
        C452120HhP c452120HhP = new C452120HhP(this);
        this.LJIIL = c452120HhP;
        this.LIZ = context;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("janna");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13oX
        };
        QmiHandler.setName2(transmitHandler, "BaseProcessor_<init>_mHandler");
        this.LIZIZ = (HandlerC20165413oX) transmitHandler;
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(c452120HhP);
        }
        C1282260jMb.LIZ("BaseProcessor", "add lifeCycle");
    }

    public void LJIJJ(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        for (Integer num : list) {
            synchronized (this.LJIIIIZZ) {
                List list2 = (List) ((HashMap) this.LJIIIIZZ).get(num);
                if (list2 != null) {
                    if (list2.contains(interfaceC20165613oZ)) {
                        list2.remove(interfaceC20165613oZ);
                        ((HashMap) this.LJIIIIZZ).put(num, list2);
                    }
                }
            }
        }
    }

    public void LJIIL(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        boolean z = false;
        for (Integer num : list) {
            synchronized (this.LJIIIIZZ) {
                List arrayList = (List) ((HashMap) this.LJIIIIZZ).get(num);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (!arrayList.contains(interfaceC20165613oZ)) {
                    arrayList.add(interfaceC20165613oZ);
                    ((HashMap) this.LJIIIIZZ).put(num, arrayList);
                }
                if (num != null && num.equals(0)) {
                    z = true;
                }
            }
        }
        if (z && this.LIZJ) {
            interfaceC20165613oZ.onEvent(new C20037413Ll(0, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[PHI: r6
      0x0052: PHI (r6v1 android.view.Surface) = (r6v0 android.view.Surface), (r6v2 android.view.Surface) binds: [B:6:0x0024, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIILL(android.view.Surface r6, float r7) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC20163113oA.LJIILL(android.view.Surface, float):void");
    }
}
