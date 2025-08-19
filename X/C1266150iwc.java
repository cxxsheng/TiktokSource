package X;

import com.bytedance.crash.resource.NativeResourceMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0iwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266150iwc extends AbstractC1266050iwS {
    public static long LJIIIIZZ = 819200;
    public static long LJIIIZ = 512000;
    public static C1266510ixC LJIIJ;
    public static C1266510ixC LJIIJJI;
    public static C1266150iwc LJIIL;
    public C1266130iwa LJII;

    @Override // X.AbstractC1266050iwS
    public final void LIZ() {
        LJIIJ = new C1266510ixC();
        LJIIJJI = new C1266510ixC();
        if ((this.LJII.LJIIJJI & 1) != 0) {
            LJIIIIZZ = Math.max(0, NativeResourceMonitor.LJII(7, 0));
            if (LJ(0)) {
                C1266510ixC c1266510ixC = LJIIJ;
                if (c1266510ixC.LIZJ) {
                    C1264610iu8.LIZ();
                } else {
                    c1266510ixC.LIZJ = true;
                    c1266510ixC.LIZLLL = 0;
                    ThreadMethodProxy.start(new TransmitThread() { // from class: X.0iwb
                        public CallbackRunnable _d_p;

                        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay((IContextGetter) this);
                                LIZLLL();
                            } finally {
                                StackCarrier.restore((IContextGetter) this);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:71:0x01cb A[PHI: r0
                          0x01cb: PHI (r0v29 long) = (r0v18 long), (r0v22 long), (r0v18 long) binds: [B:67:0x01bf, B:70:0x01c7, B:38:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZLLL() {
                            /*
                                Method dump skipped, instructions count: 479
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1266140iwb.LIZLLL():void");
                        }

                        {
                            super("mmapWaterLineModeMonitor");
                        }
                    });
                }
            }
        }
        if ((this.LJII.LJIIJJI & 2) != 0) {
            LJII(1);
        }
    }

    public static void LJII(int i) {
        C1264610iu8.LIZ();
        if (!LJ(i)) {
            return;
        }
        LJI(i, 3, NativeResourceMonitor.LJII(3, i));
    }

    public static long LJFF(boolean z) {
        C1266510ixC c1266510ixC;
        C1266510ixC c1266510ixC2;
        if (z) {
            int iLJII = NativeResourceMonitor.LJII(8, 0);
            if (iLJII < 0 && (c1266510ixC2 = LJIIJ) != null) {
                c1266510ixC2.LIZLLL = -1;
            }
            long jMax = Math.max(0, iLJII);
            if (jMax < LJIIIZ) {
                LJIIIZ = jMax;
            }
            return jMax - LJIIIZ;
        }
        if (NativeResourceMonitor.LJII(6, 0) < 0 && (c1266510ixC = LJIIJ) != null) {
            c1266510ixC.LIZLLL = -1;
        }
        return Math.max(0, r1);
    }

    public static boolean LJ(int i) {
        C1266510ixC c1266510ixC;
        int i2;
        C1266510ixC c1266510ixC2;
        boolean z;
        if (i == 0) {
            c1266510ixC = LJIIJ;
        } else {
            c1266510ixC = LJIIJJI;
        }
        if (c1266510ixC == null || (i2 = c1266510ixC.LIZLLL) == 4 || i2 == -1 || i2 == 5) {
            return false;
        }
        if (!c1266510ixC.LIZ && c1266510ixC.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VmMonitor: start hook: ");
            sb.append(i);
            StringBuilderCache.release(sb);
            C1264610iu8.LIZ();
            if (i == 0) {
                c1266510ixC2 = LJIIJ;
            } else {
                c1266510ixC2 = LJIIJJI;
            }
            if (!c1266510ixC2.LIZ) {
                int iLJII = NativeResourceMonitor.LJII(1, i);
                if (iLJII == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1266510ixC2.LIZ = z;
                c1266510ixC2.LIZIZ = false;
                LJI(i, 1, iLJII);
            }
        }
        return c1266510ixC.LIZ;
    }

    public static void LJI(int i, int i2, int i3) {
        C1266510ixC c1266510ixC;
        String str;
        if (i3 != 0) {
            if (i == 0) {
                c1266510ixC = LJIIJ;
            } else {
                c1266510ixC = LJIIJJI;
            }
            c1266510ixC.LIZLLL = -1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VmMonitor: ");
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                if (i2 != 6) {
                                    if (i2 != 7) {
                                        str = "unknown command";
                                    } else {
                                        str = "get_vm_size";
                                    }
                                } else {
                                    str = "get_leak_size";
                                }
                            } else {
                                str = "dump";
                            }
                        } else {
                            str = "stop_monitor";
                        }
                    } else {
                        str = "start_monitor";
                    }
                } else {
                    str = "hook";
                }
            } else {
                str = "recover";
            }
            sb.append(str);
            sb.append(": ");
            sb.append(i3);
            StringBuilderCache.release(sb);
            C1264610iu8.LIZ();
        }
    }
}
