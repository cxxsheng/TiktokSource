package com.bytedance.android.btm.impl.page.lifecycle.layer1_inner;

import X.C1F0Y;
import android.app.Activity;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import kotlin.jvm.internal.ALambdaS28S2000000_23;

/* loaded from: classes47.dex */
public final class BackInternalResumer extends BaseBackResumer {
    public static final BackInternalResumer LJ = new BackInternalResumer();

    public BackInternalResumer() {
        super(ResumeFuncOrigin.BackInternal, 1042, 1023);
    }

    public final void LJIIJ(Object obj, String str) {
        String name;
        Activity activityLIZJ = C1F0Y.LIZJ(obj);
        if (activityLIZJ != null) {
            name = activityLIZJ.getClass().getName();
        } else {
            name = "null";
        }
        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, this.LIZLLL, null, obj, null, false, new ALambdaS28S2000000_23(name, str, 0), 26, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f4, code lost:
    
        r1 = r2.next();
        r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ;
        r4.add(com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0202, code lost:
    
        r0 = X.C1F0Y.LIZJ(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0206, code lost:
    
        if (r0 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0208, code lost:
    
        r3 = r0.getClass().getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0210, code lost:
    
        com.bytedance.android.btm.impl.monitor.BtmMonitor.LJFF(com.bytedance.android.btm.impl.monitor.BtmMonitor.LIZJ, r19.LIZJ, null, r20, null, false, false, null, false, new kotlin.jvm.internal.ALambdaS870S0100000_39(r4, 10), new kotlin.jvm.internal.ALambdaS74S1000000_23(r3, 0), 250);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x022e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x022f, code lost:
    
        r3 = "null";
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0085, code lost:
    
        if (com.bytedance.android.btm.impl.setting.BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIIJ() == 1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008c, code lost:
    
        if (r4.getParentNode() == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        r0 = r4.getParentNode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0092, code lost:
    
        if (r0 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        if (r0.LJIIIZ() != true) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009a, code lost:
    
        if (r2 >= 3) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        r0 = r4.getParentNode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
    
        if (r0 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a2, code lost:
    
        r1 = r0.LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        if (r1 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
    
        r0 = com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
    
        if (com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LJ(r1, r19.LIZIZ) != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r4 = r4.getParentNode();
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b9, code lost:
    
        if (r4 == null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ca, code lost:
    
        if (com.bytedance.android.btm.impl.setting.BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIIJJI() != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cc, code lost:
    
        LJIIJ(r20, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d2, code lost:
    
        new java.util.LinkedHashSet();
        r4 = new java.util.LinkedHashSet();
        r0 = r21.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e0, code lost:
    
        if (r0 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e2, code lost:
    
        r0 = r0.LJIILJJIL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e6, code lost:
    
        if (r0 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e8, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        if (r3.hasNext() == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f2, code lost:
    
        r2 = ((X.InterfaceC2303931F0a) r3.next()).LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010a, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r0.LJIIIIZZ(), r21.LJIIIIZZ())) == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x010c, code lost:
    
        if (r2 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010e, code lost:
    
        r0 = com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0118, code lost:
    
        if (com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ(r2, com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LIZIZ) != null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x011a, code lost:
    
        r4.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x011e, code lost:
    
        r3 = r4.size();
        r6 = com.bytedance.android.btm.api.inner.ALogger.INSTANCE;
        r6.btmLayer1("BackInternalResumer_tryResumePrePage", false, new kotlin.jvm.internal.ALambdaS67S0001000_18(r3, 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x012f, code lost:
    
        if (r3 != 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0131, code lost:
    
        com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LJIIJ(r4, "filter");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0138, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0139, code lost:
    
        if (r3 != 1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x013b, code lost:
    
        r0 = com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ;
        com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LJFF(kotlin.collections.CollectionsKt___CollectionsKt.last(r4), com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0148, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0149, code lost:
    
        r8 = com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer.LJFF(r21.LIZIZ(), r4);
        r3 = r8.size();
        r6.btmLayer1("BackInternalResumer_tryResumePrePage", false, new kotlin.jvm.internal.ALambdaS64S0001000_7(r3, 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0160, code lost:
    
        if (r3 != 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0162, code lost:
    
        com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LJIIJ(r8, "removeParent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0169, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016a, code lost:
    
        if (r3 != 1) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x016c, code lost:
    
        r0 = com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ;
        com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LJFF(kotlin.collections.CollectionsKt___CollectionsKt.last(r8), com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0179, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017a, code lost:
    
        r4 = com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer.LIZLLL(r8);
        r3 = r4.size();
        r6.btmLayer1("BackInternalResumer_tryResumePrePage", false, new kotlin.jvm.internal.ALambdaS64S0001000_7(r3, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x018d, code lost:
    
        if (r3 == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x018f, code lost:
    
        if (r3 != 1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0191, code lost:
    
        r0 = com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ;
        com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LJFF(kotlin.collections.CollectionsKt___CollectionsKt.last(r4), com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x019e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019f, code lost:
    
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a0, code lost:
    
        r2 = com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer.LIZ(r8);
        r4 = r2.size();
        r6.btmLayer1("BackInternalResumer_tryResumePrePage", false, new kotlin.jvm.internal.ALambdaS64S0001000_7(r4, 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b3, code lost:
    
        if (r4 != 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b5, code lost:
    
        com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LJIIJ(r2, "largeStep");
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01bd, code lost:
    
        if (r4 != 1) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01bf, code lost:
    
        r0 = com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ;
        com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LJFF(kotlin.collections.CollectionsKt___CollectionsKt.last(r2), com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJ.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01cc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01cd, code lost:
    
        r6.btmLayer1("BackInternalResumer_tryResumePrePage", false, kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(137));
        r0 = com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LIZ;
        com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher.LJFF(kotlin.collections.CollectionsKt___CollectionsKt.last(r2), r19.LIZIZ);
        r4 = new java.util.ArrayList();
        r2 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f2, code lost:
    
        if (r2.hasNext() == false) goto L136;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.Object r20, X.InterfaceC2303931F0a r21) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackInternalResumer.LJIIJJI(java.lang.Object, X.1F0a):void");
    }
}
