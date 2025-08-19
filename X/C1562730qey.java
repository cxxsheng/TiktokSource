package X;

import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.lynx.hybrid.LynxKitView;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.init.LynxConfig;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.lynx.tasm.LynxView;

/* renamed from: X.0qey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562730qey {
    public static final C1562730qey LIZIZ = new C1562730qey();
    public static final C1562600qel LIZ = new InterfaceC617430O3m<LynxKitView>() { // from class: X.0qel
        public final HybridKitType LIZ = HybridKitType.LYNX;

        @Override // X.InterfaceC617430O3m
        public final HybridKitType getViewType() {
            return this.LIZ;
        }

        /* JADX WARN: Removed duplicated region for block: B:125:0x02c2  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x02ff  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x0331  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x03e7 A[PHI: r16
          0x03e7: PHI (r16v5 com.lynx.tasm.ThreadStrategyForRendering) = (r16v3 com.lynx.tasm.ThreadStrategyForRendering), (r16v2 com.lynx.tasm.ThreadStrategyForRendering) binds: [B:166:0x03f7, B:161:0x03e5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:234:0x0551  */
        @Override // X.InterfaceC617430O3m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.bytedance.lynx.hybrid.base.IKitView createKitView(java.lang.String r20, com.bytedance.lynx.hybrid.param.HybridContext r21, android.content.Context r22, com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle r23) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 1377
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1562600qel.createKitView(java.lang.String, com.bytedance.lynx.hybrid.param.HybridContext, android.content.Context, com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle):com.bytedance.lynx.hybrid.base.IKitView");
        }
    };

    public final synchronized void LIZ() {
        InterfaceC1563750qgc interfaceC1563750qgc;
        C1562530qee c1562530qee = C1562530qee.LIZLLL;
        c1562530qee.LIZIZ();
        C1562870qfC c1562870qfC = C1562530qee.LIZ;
        if (c1562870qfC != null && (interfaceC1563750qgc = c1562870qfC.LIZJ) != null) {
            if (c1562870qfC != null && c1562870qfC.LIZLLL != null) {
                C1562740qez.LIZ.add(new InterfaceC1563390qg2() { // from class: X.0qfV
                    @Override // X.InterfaceC1563390qg2
                    public final boolean LIZIZ(IKitView iKitView) {
                        return iKitView instanceof LynxView;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1563390qg2
                    public final void LIZ(IKitView iKitView, CustomInfo customInfo) {
                        if (!(iKitView instanceof LynxView)) {
                            return;
                        }
                        LynxViewMonitor.Companion.getINSTANCE().getClass();
                        LynxViewMonitor.LIZLLL((LynxView) iKitView, customInfo);
                    }
                });
                c1562530qee.LIZ();
                if (interfaceC1563750qgc instanceof LynxConfig) {
                    C1562550qeg.LIZ((LynxConfig) interfaceC1563750qgc);
                }
                return;
            }
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.E, "ResourceConfig cannot be null, Please set value by HybridKit.setResourceConfig", "HybridLynxKit");
            return;
        }
        InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
        C595820NIj.LIZ(LogLevel.E, "LynxConfig cannot be null, Please set value by HybridKit.setLynxConfig", "HybridLynxKit");
    }
}
