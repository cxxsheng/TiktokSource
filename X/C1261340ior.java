package X;

import Y.ARunnableS160S0200000_27;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.jarvis.experiencemap.config.Config;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ior, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261340ior {
    public static final C1261340ior LJIIJ = new C1261340ior();
    public final List<AbstractC1261460ip3<?, ?>> LIZ = new CopyOnWriteArrayList();
    public final List<AbstractC1261350ios> LIZIZ = new CopyOnWriteArrayList();
    public final Map<Long, AbstractC1261460ip3<?, ?>> LIZJ = new ConcurrentHashMap();
    public final Map<Long, C1261250ioi> LIZLLL = new ConcurrentHashMap();
    public final Map<Long, SoftReference<C1261580ipF>> LJ = new ConcurrentHashMap();
    public final RunnableC1261360iot LJFF = new RunnableC1261360iot();
    public final C1261210ioe LJI = new C1261210ioe();
    public volatile Config LJII;
    public volatile C1261100ioT LJIIIIZZ;
    public volatile InterfaceC1261170ioa LJIIIZ;

    public final boolean LIZLLL() {
        Config config = this.LJII;
        if (config != null && config.isOpen()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(AbstractC1261460ip3<?, ?> abstractC1261460ip3) {
        List<Long> idList;
        if (abstractC1261460ip3 != null && (idList = abstractC1261460ip3.getIdList()) != null) {
            Iterator<Long> it = idList.iterator();
            while (it.hasNext()) {
                ((ConcurrentHashMap) this.LIZJ).put(it.next(), abstractC1261460ip3);
            }
        }
    }

    public final void LIZJ(AbstractC1261460ip3<?, ?> abstractC1261460ip3) {
        if (abstractC1261460ip3 != null) {
            for (String str : abstractC1261460ip3.LIZLLL()) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                while (it.hasNext()) {
                    AbstractC1261350ios abstractC1261350ios = (AbstractC1261350ios) it.next();
                    if (str != null && str.equals(abstractC1261350ios.LIZ())) {
                        ((CopyOnWriteArrayList) abstractC1261350ios.LIZ).add(abstractC1261460ip3);
                    }
                }
            }
        }
    }

    public static void LJFF(final C1261580ipF c1261580ipF, final boolean z) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            C440490H8y.LIZJ().post(new Runnable(c1261580ipF, z) { // from class: X.0iof
                public final C1261580ipF a;
                public final boolean b;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a != null) {
                        if (C1261230iog.LIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("track event = ");
                            sb.append(this.a.LIZ());
                            C1261240ioh.LIZ(StringBuilderCache.release(sb), new Object[0]);
                        }
                        C1261340ior c1261340ior = C1261340ior.LJIIJ;
                        C1261210ioe c1261210ioe = c1261340ior.LJI;
                        C1261580ipF c1261580ipF2 = this.a;
                        boolean z2 = this.b;
                        c1261210ioe.getClass();
                        if (c1261580ipF2 != null) {
                            ((ConcurrentHashMap) c1261340ior.LJ).put(Long.valueOf(c1261580ipF2.LIZ), new SoftReference(c1261580ipF2));
                        }
                        Iterator it = ((CopyOnWriteArrayList) c1261210ioe.LIZ).iterator();
                        while (it.hasNext()) {
                            InterfaceC1261270iok interfaceC1261270iok = (InterfaceC1261270iok) it.next();
                            if (interfaceC1261270iok != null) {
                                interfaceC1261270iok.LIZ(c1261580ipF2, z2);
                            }
                        }
                        C440490H8y.LIZIZ().post(new ARunnableS160S0200000_27(c1261210ioe, c1261580ipF2, 20));
                    }
                }

                {
                    this.a = c1261580ipF;
                    this.b = z;
                }
            });
        } else {
            new Runnable(c1261580ipF, z) { // from class: X.0iof
                public final C1261580ipF a;
                public final boolean b;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a != null) {
                        if (C1261230iog.LIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("track event = ");
                            sb.append(this.a.LIZ());
                            C1261240ioh.LIZ(StringBuilderCache.release(sb), new Object[0]);
                        }
                        C1261340ior c1261340ior = C1261340ior.LJIIJ;
                        C1261210ioe c1261210ioe = c1261340ior.LJI;
                        C1261580ipF c1261580ipF2 = this.a;
                        boolean z2 = this.b;
                        c1261210ioe.getClass();
                        if (c1261580ipF2 != null) {
                            ((ConcurrentHashMap) c1261340ior.LJ).put(Long.valueOf(c1261580ipF2.LIZ), new SoftReference(c1261580ipF2));
                        }
                        Iterator it = ((CopyOnWriteArrayList) c1261210ioe.LIZ).iterator();
                        while (it.hasNext()) {
                            InterfaceC1261270iok interfaceC1261270iok = (InterfaceC1261270iok) it.next();
                            if (interfaceC1261270iok != null) {
                                interfaceC1261270iok.LIZ(c1261580ipF2, z2);
                            }
                        }
                        C440490H8y.LIZIZ().post(new ARunnableS160S0200000_27(c1261210ioe, c1261580ipF2, 20));
                    }
                }

                {
                    this.a = c1261580ipF;
                    this.b = z;
                }
            }.run();
        }
    }

    public final void LJ(long j, InterfaceC1261290iom interfaceC1261290iom) {
        C1261250ioi c1261250ioi = (C1261250ioi) ((ConcurrentHashMap) this.LIZLLL).get(Long.valueOf(j));
        if (c1261250ioi != null) {
            ((CopyOnWriteArrayList) c1261250ioi.LIZ).add(interfaceC1261290iom);
            return;
        }
        C1261250ioi c1261250ioi2 = new C1261250ioi();
        ((CopyOnWriteArrayList) c1261250ioi2.LIZ).add(interfaceC1261290iom);
        ((ConcurrentHashMap) this.LIZLLL).put(Long.valueOf(j), c1261250ioi2);
    }

    public final C1261580ipF LIZ(long j, boolean z) {
        if (((ConcurrentHashMap) this.LIZJ).containsKey(Long.valueOf(j))) {
            AbstractC1261460ip3 abstractC1261460ip3 = (AbstractC1261460ip3) ((ConcurrentHashMap) this.LIZJ).get(Long.valueOf(j));
            if (abstractC1261460ip3 != null) {
                AbstractC1261590ipG abstractC1261590ipGLIZJ = abstractC1261460ip3.LIZJ(z);
                if (abstractC1261590ipGLIZJ == null) {
                    return null;
                }
                return new C1261580ipF(j, abstractC1261590ipGLIZJ.LIZ, abstractC1261590ipGLIZJ, (Map<String, String>) null);
            }
        }
        SoftReference softReference = (SoftReference) ((ConcurrentHashMap) this.LJ).get(Long.valueOf(j));
        if (softReference == null) {
            return null;
        }
        return (C1261580ipF) softReference.get();
    }
}
