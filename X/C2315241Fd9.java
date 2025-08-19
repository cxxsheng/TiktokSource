package X;

import O.O;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1Fd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2315241Fd9 implements InterfaceC2315181Fd3 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final InterfaceC2316331Feu LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final C2317631Fh0<C2315251FdA> LJIIIZ;
    public final C2315741Fdx LJIIJ;

    @Override // X.InterfaceC2315181Fd3
    public void LIZ(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC2315181Fd3
    public void LIZJ() {
    }

    @Override // X.InterfaceC2315181Fd3
    public void LJ(List<String> it) {
        Intrinsics.checkNotNullParameter(it, "it");
    }

    public void LJIIIIZZ() {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        String strStringPlus = Intrinsics.stringPlus(this.LIZ, " is creating");
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("DiskLruCacheImpl", strStringPlus);
    }

    public final void LJI() {
        C2315251FdA c2315251FdA;
        if (C2316361Fex.LIZ && (c2315251FdA = this.LJIIIZ.LIZ) != null) {
            FileManager fileManager = FileManager.LIZ;
            String str = c2315251FdA.LIZ;
            fileManager.getClass();
            if (FileManager.LIZLLL(str) && FileManager.LIZJ(c2315251FdA.LJIIIIZZ)) {
                return;
            }
        }
        LJII();
    }

    @Override // X.InterfaceC2315181Fd3
    public void clear() {
        try {
            C2315251FdA c2315251FdALJII = LJII();
            if (c2315251FdALJII != null) {
                c2315251FdALJII.LJ();
            }
            C2315251FdA c2315251FdALJII2 = LJII();
            if (c2315251FdALJII2 != null) {
                c2315251FdALJII2.LJIILJJIL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.DiskLruCacheImpl", "cle", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("DiskLruCacheImpl", "clear: exception", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:3:0x0005, B:5:0x000b, B:7:0x001a, B:9:0x0022, B:10:0x0029, B:14:0x0059, B:16:0x0060, B:17:0x0070, B:20:0x0079, B:13:0x0047, B:11:0x002c), top: B:26:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2315251FdA LJII() {
        /*
            r13 = this;
            X.1Fdx r3 = r13.LJIIJ
            r3.LIZ()
            X.1Fh0<X.1FdA> r0 = r13.LJIIIZ     // Catch: java.lang.Throwable -> L81
            V r2 = r0.LIZ     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L29
            X.1FdA r2 = (X.C2315251FdA) r2     // Catch: java.lang.Throwable -> L81
            bytekn.foundation.io.file.FileManager r1 = bytekn.foundation.io.file.FileManager.LIZ     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = r2.LIZ     // Catch: java.lang.Throwable -> L81
            r1.getClass()     // Catch: java.lang.Throwable -> L81
            boolean r0 = bytekn.foundation.io.file.FileManager.LIZLLL(r0)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L29
            X.1FdM r0 = r2.LJIIIIZZ     // Catch: java.lang.Throwable -> L81
            boolean r0 = bytekn.foundation.io.file.FileManager.LIZJ(r0)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L29
        L22:
            X.1Fh0<X.1FdA> r0 = r13.LJIIIZ     // Catch: java.lang.Throwable -> L81
            V r0 = r0.LIZ     // Catch: java.lang.Throwable -> L81
            X.1FdA r0 = (X.C2315251FdA) r0     // Catch: java.lang.Throwable -> L81
            goto L7d
        L29:
            r13.LJIIIIZZ()     // Catch: java.lang.Throwable -> L81
            kotlin.text.Regex r0 = X.C2315251FdA.LJIJJLI     // Catch: java.lang.Throwable -> L46
            java.lang.String r4 = r13.LIZ     // Catch: java.lang.Throwable -> L46
            int r5 = r13.LIZIZ     // Catch: java.lang.Throwable -> L46
            int r6 = r13.LIZJ     // Catch: java.lang.Throwable -> L46
            long r7 = r13.LIZLLL     // Catch: java.lang.Throwable -> L46
            X.1Feu r9 = r13.LJ     // Catch: java.lang.Throwable -> L46
            boolean r10 = r13.LJFF     // Catch: java.lang.Throwable -> L46
            boolean r11 = r13.LJI     // Catch: java.lang.Throwable -> L46
            boolean r12 = r13.LJII     // Catch: java.lang.Throwable -> L46
            X.1FdA r6 = X.C2315291FdE.LIZ(r4, r5, r6, r7, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L46
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L46
            goto L59
        L46:
            r5 = move-exception
            java.lang.String r4 = "c.s.u.eff1.ca.DiskLruCacheImpl"
            java.lang.String r2 = "gdis3lruca"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r5)     // Catch: java.lang.Throwable -> L81
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L81
        L59:
            java.lang.Throwable r5 = kotlin.Result.m1869exceptionOrNullimpl(r6)     // Catch: java.lang.Throwable -> L81
            r4 = 0
            if (r5 == 0) goto L70
            X.1Fhe r2 = X.C2318031Fhe.LIZ     // Catch: java.lang.Throwable -> L81
            java.lang.String r1 = "DiskLruCacheImpl"
            java.lang.String r0 = "DiskLruCache.open fails, ex: "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r5)     // Catch: java.lang.Throwable -> L81
            r2.getClass()     // Catch: java.lang.Throwable -> L81
            X.C2318031Fhe.LIZIZ(r1, r0, r4)     // Catch: java.lang.Throwable -> L81
        L70:
            X.1Fh0<X.1FdA> r1 = r13.LJIIIZ     // Catch: java.lang.Throwable -> L81
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L79
            r6 = r4
        L79:
            X.C2317341FgX.LIZIZ(r1, r6)     // Catch: java.lang.Throwable -> L81
            goto L22
        L7d:
            r3.LIZIZ()
            return r0
        L81:
            r0 = move-exception
            r3.LIZIZ()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315241Fd9.LJII():X.1FdA");
    }

    @Override // X.InterfaceC2315181Fd3
    public void LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Regex regex = C2315251FdA.LJIJJLI;
        String strLIZJ = C2315291FdE.LIZJ(key);
        C2315251FdA c2315251FdALJII = LJII();
        if (c2315251FdALJII != null) {
            c2315251FdALJII.LJIIL(strLIZJ);
        }
    }

    @Override // X.InterfaceC2315181Fd3
    public final String queryToValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C2315491FdY c2315491FdYQueryToStream = queryToStream(key);
        if (c2315491FdYQueryToStream == null) {
            return null;
        }
        return FileManager.LJII(FileManager.LIZ, c2315491FdYQueryToStream);
    }

    @Override // X.InterfaceC2315181Fd3
    public final C2315491FdY queryToStream(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Regex regex = C2315251FdA.LJIJJLI;
        String strLIZJ = C2315291FdE.LIZJ(key);
        try {
            C2315251FdA c2315251FdALJII = LJII();
            if (c2315251FdALJII != null) {
                C2315431FdS c2315431FdSLJI = c2315251FdALJII.LJI(strLIZJ);
                if (c2315431FdSLJI != null) {
                    return c2315431FdSLJI.LIZIZ[0];
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.DiskLruCacheImpl", "gsn", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe.LIZIZ("DiskLruCacheImpl", O.C("get key:", key, " exception"), e);
        }
        return null;
    }

    @Override // X.InterfaceC2315181Fd3
    public final boolean remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Regex regex = C2315251FdA.LJIJJLI;
        String strLIZJ = C2315291FdE.LIZJ(key);
        try {
            C2315251FdA c2315251FdALJII = LJII();
            if (c2315251FdALJII != null) {
                return c2315251FdALJII.LJIJ(strLIZJ);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.DiskLruCacheImpl", "rem", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe.LIZIZ("DiskLruCacheImpl", O.C("remove key:", key, " exception"), e);
            return false;
        }
    }

    @Override // X.InterfaceC2315181Fd3
    public final void removePattern(String str) {
        Set<String> setLJII;
        if (str == null) {
            return;
        }
        Regex regex = C2315251FdA.LJIJJLI;
        int length = str.length();
        char[] cArr = new char[length];
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            cArr[i] = cCharAt;
            FileManager.LIZ.getClass();
            if (cCharAt == FileManager.LJFF.charAt(0)) {
                cArr[i] = '_';
            }
            i = i2;
        }
        Regex regex2 = new Regex(new String(cArr));
        C2315251FdA c2315251FdALJII = LJII();
        if (c2315251FdALJII != null && (setLJII = c2315251FdALJII.LJII()) != null) {
            for (String str2 : setLJII) {
                if (regex2.matches(str2)) {
                    remove(str2);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [V, java.lang.Integer] */
    @Override // X.InterfaceC2315181Fd3
    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Regex regex = C2315251FdA.LJIJJLI;
        String strLIZJ = C2315291FdE.LIZJ(key);
        C2315251FdA c2315251FdALJII = LJII();
        boolean z = false;
        if (c2315251FdALJII == null) {
            return false;
        }
        C2315741Fdx c2315741Fdx = c2315251FdALJII.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            c2315251FdALJII.LIZJ();
            if (C2315251FdA.LJIJJLI(strLIZJ)) {
                C2315311FdG c2315311FdG = c2315251FdALJII.LJIJ.get(strLIZJ);
                if (c2315311FdG != null && c2315311FdG.LIZJ.LIZ.booleanValue()) {
                    z = true;
                    try {
                        C2317631Fh0<Integer> c2317631Fh0 = c2315251FdALJII.LJIIL;
                        c2317631Fh0.LIZ = Integer.valueOf(c2317631Fh0.LIZ.intValue() + 1);
                        C2315581Fdh c2315581Fdh = c2315251FdALJII.LJIILIIL.LIZ;
                        if (c2315581Fdh != null) {
                            c2315581Fdh.LIZIZ("READ " + ((Object) strLIZJ) + '\n');
                        }
                        c2315251FdALJII.LJIIJ(c2315311FdG);
                        C2315581Fdh c2315581Fdh2 = c2315251FdALJII.LJIILIIL.LIZ;
                        if (c2315581Fdh2 != null) {
                            c2315581Fdh2.LIZ();
                        }
                        if (c2315251FdALJII.LJIIIZ()) {
                            c2315251FdALJII.LJIJI.execute(c2315251FdALJII.LJIJJ);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "has", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return z;
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + ((Object) strLIZJ) + '\"');
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        if (r5 != null) goto L43;
     */
    @Override // X.InterfaceC2315181Fd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZIZ(java.lang.String r15, X.C2315491FdY r16) {
        /*
            r14 = this;
            java.lang.String r11 = "DiskLruCacheImpl"
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/lang/Exception"
            java.lang.String r7 = "sa"
            java.lang.String r6 = "c.s.u.eff1.ca.DiskLruCacheImpl"
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "inputStream"
            r4 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.text.Regex r0 = X.C2315251FdA.LJIJJLI
            java.lang.String r1 = X.C2315291FdE.LIZJ(r15)
            r2 = 0
            r10 = 0
            X.1FdA r0 = r14.LJII()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r0 == 0) goto L81
            X.1FdF r13 = r0.LJFF(r1)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r13 == 0) goto L81
            X.1Fdi r5 = new X.1Fdi     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L42
            X.1FdU r0 = r13.LIZJ()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L42
            r5.<init>(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L42
            X.C2315281FdD.LIZIZ(r4, r5, r2, r10)     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L8c
            r13.LIZIZ()     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L8c
            long r2 = r5.LIZJ     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L8c
            goto L82
        L3d:
            r12 = move-exception
            goto L47
        L3f:
            r12 = move-exception
            r5 = r10
            goto L47
        L42:
            r1 = move-exception
            throw r1
        L44:
            r12 = move-exception
            r13 = r10
            r5 = r10
        L47:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8c
            X.1Fhe r4 = X.C2318031Fhe.LIZ     // Catch: java.lang.Throwable -> L8c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = "save key:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8c
            r1.append(r15)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = " exception"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8c
            r4.getClass()     // Catch: java.lang.Throwable -> L8c
            X.C2318031Fhe.LIZIZ(r11, r0, r12)     // Catch: java.lang.Throwable -> L8c
            if (r13 == 0) goto L7f
            r13.LIZ()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L8c
            goto L7f
        L6d:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8c
            X.1Fhe r1 = X.C2318031Fhe.LIZ     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = "abort :"
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r4)     // Catch: java.lang.Throwable -> L8c
            r1.getClass()     // Catch: java.lang.Throwable -> L8c
            X.C2318031Fhe.LIZIZ(r11, r0, r10)     // Catch: java.lang.Throwable -> L8c
        L7f:
            if (r5 != 0) goto L82
        L81:
            return r2
        L82:
            r5.close()     // Catch: java.lang.Exception -> L86
            goto L8b
        L86:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
            return r2
        L8b:
            return r2
        L8c:
            r1 = move-exception
            if (r5 == 0) goto L97
            r5.close()     // Catch: java.lang.Exception -> L93
            throw r1
        L93:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
        L97:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315241Fd9.LIZIZ(java.lang.String, X.1FdY):long");
    }

    @Override // X.InterfaceC2315181Fd3
    public final long save(String key, String value) {
        C2315301FdF c2315301FdFLJFF;
        C2315591Fdi c2315591Fdi;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Regex regex = C2315251FdA.LJIJJLI;
        String strLIZJ = C2315291FdE.LIZJ(key);
        long j = 0;
        try {
            try {
                C2315251FdA c2315251FdALJII = LJII();
                if (c2315251FdALJII != null) {
                    c2315301FdFLJFF = c2315251FdALJII.LJFF(strLIZJ);
                    if (c2315301FdFLJFF != null) {
                        try {
                            c2315591Fdi = new C2315591Fdi(c2315301FdFLJFF.LIZJ());
                            try {
                                try {
                                    byte[] bArrLIZ = C2315411FdQ.LIZ(value);
                                    c2315591Fdi.LIZJ(bArrLIZ, bArrLIZ.length);
                                    c2315591Fdi.LIZ();
                                    c2315591Fdi.close();
                                    c2315301FdFLJFF.LIZIZ();
                                    j = c2315591Fdi.LIZJ;
                                    try {
                                        c2315591Fdi.close();
                                        return j;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.DiskLruCacheImpl", "sa", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.DiskLruCacheImpl", "sa", "java/lang/Exception", ProfileManager.VERSION);
                                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                    String strStringPlus = Intrinsics.stringPlus("save :", e);
                                    c2318031Fhe.getClass();
                                    C2318031Fhe.LIZIZ("DiskLruCacheImpl", strStringPlus, null);
                                    if (c2315301FdFLJFF != null) {
                                        try {
                                            c2315301FdFLJFF.LIZ();
                                        } catch (Exception e3) {
                                            CatcherTrace.reportThrowable(e3, "c.s.u.eff1.ca.DiskLruCacheImpl", "sa", "java/lang/Exception", ProfileManager.VERSION);
                                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                                            String strStringPlus2 = Intrinsics.stringPlus("abort :", e3);
                                            c2318031Fhe2.getClass();
                                            C2318031Fhe.LIZIZ("DiskLruCacheImpl", strStringPlus2, null);
                                        }
                                    }
                                    if (c2315591Fdi != null) {
                                        try {
                                            c2315591Fdi.close();
                                            return 0L;
                                        } catch (Exception e4) {
                                            CatcherTrace.reportThrowable(e4, "c.s.u.eff1.ca.DiskLruCacheImpl", "sa", "java/lang/Exception", ProfileManager.VERSION);
                                            return 0L;
                                        }
                                    }
                                    return 0L;
                                }
                            } catch (Throwable th) {
                                if (c2315591Fdi != null) {
                                    try {
                                        c2315591Fdi.close();
                                        throw th;
                                    } catch (Exception e5) {
                                        CatcherTrace.reportThrowable(e5, "c.s.u.eff1.ca.DiskLruCacheImpl", "sa", "java/lang/Exception", ProfileManager.VERSION);
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            c2315591Fdi = null;
                        }
                    }
                }
                return j;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception e7) {
            e = e7;
            c2315301FdFLJFF = null;
            c2315591Fdi = null;
        }
    }

    @Override // X.InterfaceC2315181Fd3
    public final void LIZLLL(long j, Function2<? super Integer, ? super Long, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C2315251FdA c2315251FdALJII = LJII();
        if (c2315251FdALJII != null) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZ("DiskLruCache", "try to removeUnused");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C2315741Fdx c2315741Fdx = c2315251FdALJII.LJIILJJIL;
            c2315741Fdx.LIZ();
            try {
                c2315251FdALJII.LJIIIIZZ();
                c2315251FdALJII.LIZJ();
                Iterator<T> it = c2315251FdALJII.LJIJ.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((C2315311FdG) entry.getValue()).LJFF.size() > 0 && ((C2315311FdG) entry.getValue()).LJFF.get(0).longValue() <= 0) {
                        FileManager fileManager = FileManager.LIZ;
                        C2315371FdM c2315371FdMLIZ = ((C2315311FdG) entry.getValue()).LIZ(0);
                        fileManager.getClass();
                        if (FileManager.LIZJ(c2315371FdMLIZ)) {
                            if (C2315251FdA.LJIL) {
                                c2315251FdALJII.LJIIJJI((C2315311FdG) entry.getValue());
                            } else {
                                c2315251FdALJII.LJIIJ((C2315311FdG) entry.getValue());
                            }
                        }
                    }
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) entry.getKey());
                    sb.append(" last use time: ");
                    sb.append(((C2315311FdG) entry.getValue()).LJFF.get(0).longValue());
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZ("DiskLruCache", strRelease);
                    if (System.currentTimeMillis() - ((C2315311FdG) entry.getValue()).LJFF.get(0).longValue() > j) {
                        InterfaceC2316331Feu interfaceC2316331Feu = c2315251FdALJII.LJ;
                        if (interfaceC2316331Feu != null && interfaceC2316331Feu.isAllowed((String) entry.getKey())) {
                            C2318031Fhe.LIZ("DiskLruCache", Intrinsics.stringPlus((String) entry.getKey(), " cannot remove because in allowlist"));
                        } else {
                            linkedHashSet.add(entry.getKey());
                        }
                    } else {
                        C2318031Fhe.LIZ("DiskLruCache", Intrinsics.stringPlus((String) entry.getKey(), " not exceeding the usage time"));
                    }
                }
                c2315741Fdx.LIZIZ();
                if (C2315251FdA.LJJIFFI) {
                    c2315251FdALJII.LJIILJJIL.LIZ();
                    try {
                        c2315251FdALJII.LJIJI(linkedHashSet, result);
                        return;
                    } finally {
                    }
                }
                c2315251FdALJII.LJIJI(linkedHashSet, result);
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair LJIIIZ(java.lang.String r17, X.C2315921FeF r18, java.lang.String r19, long r20, kotlin.jvm.functions.Function2 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315241Fd9.LJIIIZ(java.lang.String, X.1FeF, java.lang.String, long, kotlin.jvm.functions.Function2):kotlin.Pair");
    }

    public C2315241Fd9(String cacheDir, int i, long j, InterfaceC2316331Feu interfaceC2316331Feu, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        int i3;
        i = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        interfaceC2316331Feu = (i2 & 16) != 0 ? null : interfaceC2316331Feu;
        z = (i2 & 32) != 0 ? false : z;
        z2 = (i2 & 64) != 0 ? true : z2;
        z3 = (i2 & 128) != 0 ? false : z3;
        z4 = (i2 & 256) != 0 ? false : z4;
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        this.LIZ = cacheDir;
        this.LIZIZ = i;
        this.LIZJ = i3;
        this.LIZLLL = j;
        this.LJ = interfaceC2316331Feu;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = new C2317631Fh0<>(null);
        this.LJIIJ = new C2315741Fdx();
    }
}
