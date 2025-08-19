package X;

import Y.AObjectS0S1202100_8;
import Y.AObjectS176S0300000_8;
import Y.AObjectS17S0000000_8;
import Y.AObjectS220S0300000_8;
import Y.AObjectS299S0100000_8;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import com.bytedance.kmp.performance.KPerfPageLoadCollectorKt$KPerfPageLoadCollector$1$1;
import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import com.bytedance.kmp.performance.model.KPerfPageLoadMetrics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0FA5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FA5 {
    public static final C385940Exx LIZ = new C385940Exx(new AObjectS17S0000000_8(1));

    public static final void LIZ(final String scene, long j, InterfaceC390490FCq interfaceC390490FCq, Function2<? super C0F5S, ? super Integer, Unit> content, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        boolean zLIZLLL;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        boolean z3;
        int i7;
        InterfaceC390490FCq interfaceC390490FCq2 = interfaceC390490FCq;
        long j2 = j;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(content, "content");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1764818105);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(scene)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0 && composerImplLJIJJLI.LJJIIJZLJL(j2)) {
                i7 = 32;
            } else {
                i7 = 16;
            }
            i3 |= i7;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if ((i & 512) == 0) {
                zLIZLLL = composerImplLJIJJLI.LJIIJJI(interfaceC390490FCq2);
            } else {
                zLIZLLL = composerImplLJIJJLI.LIZLLL(interfaceC390490FCq2);
            }
            if (zLIZLLL) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerImplLJIJJLI.LIZLLL(content)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((i3 & 1171) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else {
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    j2 = -1;
                }
                if (i8 != 0) {
                    interfaceC390490FCq2 = C385000EwR.LIZ;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            composerImplLJIJJLI.LJIILJJIL(-525640557);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = C0FA7.LIZ();
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            C0FA6 c0fa6 = (C0FA6) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-525638965);
            if (!c0fa6.LIZ && !c0fa6.LIZIZ) {
                content.invoke(composerImplLJIJJLI, Integer.valueOf((i3 >> 9) & 14));
                composerImplLJIJJLI.LJJJJ(false);
                C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                if (c1iovLJJJJJL != null) {
                    c1iovLJJJJJL.LIZLLL = new AObjectS0S1202100_8(interfaceC390490FCq2, scene, j2, content, i, i2, 2);
                    return;
                }
                return;
            }
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-525635030);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == c0f5y) {
                Boolean bool = Boolean.FALSE;
                C388910F6o.LJIILIIL();
                objLJII2 = C388910F6o.LJ(bool, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII2;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-525633192);
            int i9 = i3 & 14;
            boolean z4 = true;
            if (i9 == 4) {
                z = true;
            } else {
                z = false;
            }
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (z || objLJII3 == c0f5y) {
                objLJII3 = new C1GNZ(scene);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            C1GNZ c1gnz = (C1GNZ) objLJII3;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-525630864);
            if (i9 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (z2 || objLJII4 == c0f5y) {
                objLJII4 = new C1GNV(scene);
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            C1GNV c1gnv = (C1GNV) objLJII4;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-525626473);
            int i10 = i3 & 896;
            if (i10 == 256 || ((i3 & 512) != 0 && composerImplLJIJJLI.LIZLLL(interfaceC390490FCq2))) {
                z3 = true;
            } else {
                z3 = false;
            }
            Object objLJII5 = composerImplLJIJJLI.LJII();
            if (z3 || objLJII5 == c0f5y) {
                objLJII5 = new AObjectS299S0100000_8(interfaceC390490FCq2, 5);
                composerImplLJIJJLI.LJIILIIL(objLJII5);
            }
            Function1 block = (Function1) objLJII5;
            composerImplLJIJJLI.LJJJJ(false);
            Intrinsics.checkNotNullParameter(block, "block");
            composerImplLJIJJLI.LJIILJJIL(1027217218);
            final long jLIZIZ = C1F8P.LIZ().LIZIZ();
            composerImplLJIJJLI.LJIILJJIL(-940139418);
            Object objLJII6 = composerImplLJIJJLI.LJII();
            if (objLJII6 == c0f5y) {
                objLJII6 = new C390480FCp();
                block.invoke(objLJII6);
                composerImplLJIJJLI.LJIILIIL(objLJII6);
            }
            final C390480FCp c390480FCp = (C390480FCp) objLJII6;
            composerImplLJIJJLI.LJJJJ(false);
            final KPerfFrameTraceData kPerfFrameTraceData = new KPerfFrameTraceData(0);
            final KPerfFrameTraceData kPerfFrameTraceData2 = new KPerfFrameTraceData(0);
            final Ref.IntRef intRef = new Ref.IntRef();
            final C0WGB c0wgbLIZ = C824520WFz.LIZ(kPerfFrameTraceData);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final C0WGB c0wgbLIZ2 = C824520WFz.LIZ(kPerfFrameTraceData2);
            InterfaceC384520Evf interfaceC384520Evf = new InterfaceC384520Evf() { // from class: X.0F2s
                @Override // X.InterfaceC384520Evf
                public final void LIZ() {
                    booleanRef.element = true;
                }
            };
            final Ref.IntRef intRef2 = new Ref.IntRef();
            final Ref.LongRef longRef = new Ref.LongRef();
            final long jNanoTime = System.nanoTime();
            final long j3 = j2;
            C1GNQ c1gnqLIZ = C1GNS.LIZ(new Function1() { // from class: X.0FCn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws Exception {
                    int i11;
                    int i12;
                    String str;
                    Ref.IntRef intRef3 = intRef;
                    long j4 = j3;
                    long j5 = jLIZIZ;
                    Ref.LongRef longRef2 = longRef;
                    Ref.IntRef intRef4 = intRef2;
                    long j6 = jNanoTime;
                    KPerfFrameTraceData kPerfFrameTraceData3 = kPerfFrameTraceData;
                    C390480FCp c390480FCp2 = c390480FCp;
                    String str2 = scene;
                    AutoCloseable autoCloseable = c0wgbLIZ;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    KPerfFrameTraceData kPerfFrameTraceData4 = kPerfFrameTraceData2;
                    AutoCloseable autoCloseable2 = c0wgbLIZ2;
                    C390470FCo it = (C390470FCo) obj;
                    Intrinsics.checkNotNullParameter(it, "it");
                    int i13 = intRef3.element + 1;
                    intRef3.element = i13;
                    if (j4 < 0) {
                        i11 = 0;
                    } else {
                        i11 = (int) (j5 - j4);
                    }
                    if (i13 == 1) {
                        long j7 = 1000000;
                        long jNanoTime2 = System.nanoTime() / j7;
                        longRef2.element = jNanoTime2;
                        int i14 = (int) (jNanoTime2 - (j6 / j7));
                        intRef4.element = i14;
                        kPerfFrameTraceData3.LIZIZ = (int) ((it.LIZIZ - j6) / 1000);
                        Function1<? super KPerfPageLoadMetrics, Unit> function1 = c390480FCp2.LIZ;
                        str = str2;
                        i12 = i11;
                        KPerfPageLoadMetrics kPerfPageLoadMetrics = new KPerfPageLoadMetrics(str2, intRef3.element, i14, i11, i11 + i14, j5, 24);
                        kPerfPageLoadMetrics.LIZ(kPerfFrameTraceData3);
                        function1.invoke(kPerfPageLoadMetrics);
                        autoCloseable.close();
                    } else {
                        i12 = i11;
                        str = str2;
                    }
                    if (booleanRef2.element) {
                        long j8 = it.LIZIZ;
                        long j9 = it.LIZ;
                        long j10 = j8 - j9;
                        long j11 = 1000000;
                        int i15 = (int) (j10 / j11);
                        int i16 = (int) ((j9 / j11) - longRef2.element);
                        kPerfFrameTraceData4.LIZIZ = (int) (j10 / 1000);
                        Function1<? super KPerfPageLoadMetrics, Unit> function12 = c390480FCp2.LIZIZ;
                        int i17 = intRef4.element;
                        KPerfPageLoadMetrics kPerfPageLoadMetrics2 = new KPerfPageLoadMetrics(j5, intRef3.element, i17, i15, i16, str, i12, i12 + i17 + i16 + i15);
                        kPerfPageLoadMetrics2.LIZ(kPerfFrameTraceData4);
                        function12.invoke(kPerfPageLoadMetrics2);
                        autoCloseable2.close();
                        booleanRef2.element = false;
                    }
                    return Unit.INSTANCE;
                }
            });
            Unit unit = Unit.INSTANCE;
            composerImplLJIJJLI.LJIILJJIL(-940047096);
            boolean zLIZLLL2 = composerImplLJIJJLI.LIZLLL(c0wgbLIZ) | composerImplLJIJJLI.LIZLLL(c0wgbLIZ2) | composerImplLJIJJLI.LIZLLL(c1gnqLIZ);
            Object objLJII7 = composerImplLJIJJLI.LJII();
            if (zLIZLLL2 || objLJII7 == c0f5y) {
                objLJII7 = new KPerfPageLoadCollectorKt$KPerfPageLoadCollector$1$1(c0wgbLIZ, c0wgbLIZ2, c1gnqLIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII7);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(unit, (Function2) objLJII7, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-940040351);
            boolean zLIZLLL3 = composerImplLJIJJLI.LIZLLL(c0wgbLIZ) | composerImplLJIJJLI.LIZLLL(c0wgbLIZ2) | composerImplLJIJJLI.LIZLLL(c1gnqLIZ);
            Object objLJII8 = composerImplLJIJJLI.LJII();
            if (zLIZLLL3 || objLJII8 == c0f5y) {
                objLJII8 = new AObjectS176S0300000_8(c0wgbLIZ, c0wgbLIZ2, c1gnqLIZ, 0);
                composerImplLJIJJLI.LJIILIIL(objLJII8);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZIZ(unit, (Function1) objLJII8, composerImplLJIJJLI);
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-525619806);
            boolean zLIZLLL4 = composerImplLJIJJLI.LIZLLL(c1gnz);
            if (i10 != 256 && ((i3 & 512) == 0 || !composerImplLJIJJLI.LIZLLL(interfaceC390490FCq2))) {
                z4 = false;
            }
            boolean zLIZLLL5 = zLIZLLL4 | z4 | composerImplLJIJJLI.LIZLLL(c1gnv);
            Object objLJII9 = composerImplLJIJJLI.LJII();
            if (zLIZLLL5 || objLJII9 == c0f5y) {
                objLJII9 = new AObjectS176S0300000_8(c1gnz, c1gnv, interfaceC390490FCq2, 1);
                composerImplLJIJJLI.LJIILIIL(objLJII9);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZIZ(scene, (Function1) objLJII9, composerImplLJIJJLI);
            CompositionLocalKt.LIZ(LIZ.LIZIZ(interfaceC384520Evf), C0FTM.LIZIZ(composerImplLJIJJLI, 2061496313, new AObjectS220S0300000_8(c1gnz, anonymousClass0974, content, 1)), composerImplLJIJJLI, 48);
        }
        C1IOV c1iovLJJJJJL2 = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL2 != null) {
            c1iovLJJJJJL2.LIZLLL = new AObjectS0S1202100_8(interfaceC390490FCq2, scene, j2, content, i, i2, 1);
        }
    }
}
