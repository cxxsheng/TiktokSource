package com.bytedance.android.btm.impl.page.lifecycle.layer3;

import X.C1F0T;
import X.C20308514Rs;
import X.C2303321Ez1;
import X.C2303881Ezv;
import X.C438700H2b;
import X.InterfaceC2303931F0a;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmIdNode;
import com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.ProcessRecycleDiskCache;
import com.bytedance.android.btm.impl.page.model.Flag;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.page.unknown.UnionBufferBtm;
import com.bytedance.android.btm.impl.page.unknown.UnionBufferQueue;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.startnode.StartNodeManager;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes47.dex */
public final class BtmPageLifecycleCallbackV2 {
    public static boolean LIZ = true;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static C2303881Ezv LJII;
    public static final Lazy LJIIIIZZ;

    public static Set LIZ() {
        return (Set) LJIIIIZZ.getValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmPageLifecycleCallbackV2_");
        sb.append("onPageCreated");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BtmPageLifecycleCallbackV2_");
        sb2.append("pageBtmBuffer");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BtmPageLifecycleCallbackV2_");
        sb3.append("onPageResumed");
        LIZLLL = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("BtmPageLifecycleCallbackV2_");
        sb4.append("onPagePaused");
        LJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("BtmPageLifecycleCallbackV2_");
        sb5.append("onPageDestroyed");
        LJFF = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("BtmPageLifecycleCallbackV2_");
        sb6.append("onSaveInstanceState");
        LJI = StringBuilderCache.release(sb6);
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(153));
    }

    public static void LIZJ(Object obj, PageInfoStack pageInfoStack) {
        ALogger.INSTANCE.btmLayer3(LJFF, false, new ALambdaS211S1100000_35(obj.getClass().getName(), pageInfoStack, 5));
        if (Intrinsics.areEqual(C20308514Rs.LIZ(), obj)) {
            C20308514Rs.LIZIZ(null);
        }
        if (obj == C20308514Rs.LIZJ) {
            C20308514Rs.LIZJ = null;
        }
        Iterator<PageInfo> it = pageInfoStack.all().iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        pageInfoStack.setPageState(BtmPageLifecycle.State.DESTROYED);
        Iterator it2 = LIZ().iterator();
        while (it2.hasNext()) {
            ((IBtmPageCallback) it2.next()).onPageDestroyed(obj);
        }
        BtmPageRecorder.LIZLLL.remove(new C438700H2b(obj));
        if (obj instanceof Fragment) {
            StartNodeManager.LIZLLL(obj);
        }
    }

    public static void LJFF(Object obj, Bundle bundle) {
        C1F0T c1f0tLIZ;
        InterfaceC2303931F0a interfaceC2303931F0aLJIIJJI;
        PageInfo pageInfoCurrent;
        BtmIdNode preBtmIdNode;
        String name = obj.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        String str = LJI;
        aLogger.btmLayer3(str, false, new ALambdaS188S1100000_12(name, bundle, 0));
        String str2 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        bundle.putSerializable("page_info_stack", pageInfoStackLJIIIIZZ);
        if (pageInfoStackLJIIIIZZ != null && (pageInfoCurrent = pageInfoStackLJIIIIZZ.current()) != null && (preBtmIdNode = pageInfoCurrent.getPreBtmIdNode()) != null) {
            BtmPageRecorder.LJIILLIIL.put(pageInfoCurrent.getPageId(), preBtmIdNode);
            pageInfoCurrent.setPreBtmIdNode(null);
        }
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZIZ().LJIIL() == 1 && (c1f0tLIZ = PageWoods.LIZ(obj)) != null && (interfaceC2303931F0aLJIIJJI = c1f0tLIZ.LJIIJJI(obj)) != null) {
            bundle.putString("node_id", interfaceC2303931F0aLJIIJJI.LJIIIIZZ());
            bundle.putString("page_node", interfaceC2303931F0aLJIIJJI.save());
        }
        if (btmSetting.LIZIZ().LIZIZ().LJIIL() != 1 && C2303321Ez1.LIZIZ().isAppBackground()) {
            aLogger.btmLayer3(str, false, new ALambdaS105S1000000_7(name, 28));
            if (obj instanceof Activity) {
                ProcessRecycleDiskCache.LIZIZ(pageInfoStackLJIIIIZZ);
            }
            ProcessRecycleDiskCache.LIZJ();
        }
        if (obj instanceof Fragment) {
            StartNodeManager.LJFF(obj, bundle);
        }
    }

    public static void LJI(InterfaceC2303931F0a interfaceC2303931F0a, PageInfo pageInfo, Object obj) {
        String name = obj.getClass().getName();
        PageInfo pageInfoCopy = pageInfo.copy();
        String strLJIIIIZZ = null;
        ALogger.INSTANCE.btmLayer3(LIZJ, false, new ALambdaS165S1200000_39(interfaceC2303931F0a, pageInfoCopy, name, 9));
        String pageBtm = pageInfo.getPageBtm();
        if (pageBtm != null && pageBtm.length() != 0) {
            String str = BufferQueue.LIZ;
            Regex regex = BtmFormatUtils.LIZ;
            String pageBtm2 = pageInfo.getPageBtm();
            if (pageBtm2 == null) {
                Intrinsics.throwNpe();
            }
            String strLIZ = BtmFormatUtils.LIZ(pageBtm2);
            String strLJ = null;
            if (interfaceC2303931F0a != null) {
                strLJIIIIZZ = interfaceC2303931F0a.LJIIIIZZ();
                strLJ = interfaceC2303931F0a.LJ();
            }
            UnionBufferQueue.LIZIZ(pageInfo, BufferQueue.LIZLLL(strLIZ, pageInfo, strLJIIIIZZ, strLJ, obj));
            return;
        }
        BtmMonitor.LJFF(BtmMonitor.LIZJ, 1105, "pageBtm is empty", obj, pageInfoCopy, true, false, null, false, null, null, 992);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(final java.lang.Object r18, com.bytedance.android.btm.impl.page.model.PageInfoStack r19, final com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin r20) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2.LIZLLL(java.lang.Object, com.bytedance.android.btm.impl.page.model.PageInfoStack, com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin):void");
    }

    public static void LJ(Object obj, PageInfoStack pageInfoStack, ResumeFuncOrigin resumeFuncOrigin) {
        InterfaceC2303931F0a interfaceC2303931F0aLJIIJJI;
        UnionBufferBtm unionBufferBtm;
        UnionBufferBtm unionBufferBtmCopy;
        String strLJIIIIZZ;
        if (C20308514Rs.LIZ() != null) {
            BtmMonitor.LJFF(BtmMonitor.LIZJ, 1032, null, obj, pageInfoStack.current().copy(), false, false, null, false, null, AFLambdaS356S0000000_4.get$arr$(12), 498);
        }
        C20308514Rs.LIZIZ(obj);
        C20308514Rs.LIZJ = null;
        pageInfoStack.setPageState(BtmPageLifecycle.State.RESUMED);
        C1F0T c1f0tLIZ = PageWoods.LIZ(obj);
        if (c1f0tLIZ != null) {
            interfaceC2303931F0aLJIIJJI = c1f0tLIZ.LJIIJJI(obj);
            if (interfaceC2303931F0aLJIIJJI != null) {
                strLJIIIIZZ = interfaceC2303931F0aLJIIJJI.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            c1f0tLIZ.e = strLJIIIIZZ;
        } else {
            interfaceC2303931F0aLJIIJJI = null;
        }
        if (obj instanceof Fragment) {
            StartNodeManager.LJ(obj, true);
        }
        PageInfo pageInfoCurrent = pageInfoStack.current();
        ALogger.INSTANCE.btmLayer3(LIZLLL, false, new ALambdaS564S0200000_39(resumeFuncOrigin, pageInfoCurrent.copy(), 5));
        if (pageInfoCurrent.getPageBtm() != null && pageInfoCurrent.getPreBtmIdNode() == null) {
            String pageId = pageInfoCurrent.getPageId();
            ConcurrentHashMap<String, BtmIdNode> concurrentHashMap = BtmPageRecorder.LJIILLIIL;
            pageInfoCurrent.setPreBtmIdNode(concurrentHashMap.get(pageId));
            concurrentHashMap.remove(pageId);
        }
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZIZ().LJIILJJIL() != 1) {
            if (resumeFuncOrigin == ResumeFuncOrigin.Background) {
                pageInfoCurrent.onResume(resumeFuncOrigin);
                Iterator it = LIZ().iterator();
                while (it.hasNext()) {
                    ((IBtmPageCallback) it.next()).onPageResumed(obj);
                }
                return;
            }
            C2303881Ezv c2303881Ezv = LJII;
            if (c2303881Ezv != null) {
                Flag flag = c2303881Ezv.LIZJ;
            }
            Flag flag2 = Flag.BACKGROUND;
        }
        LJII(obj, pageInfoStack, pageInfoCurrent, interfaceC2303931F0aLJIIJJI, c1f0tLIZ, resumeFuncOrigin);
        UnionBufferQueue.LIZ(pageInfoCurrent);
        if (btmSetting.LIZIZ().LIZJ().LJJIL() == 1 && (unionBufferBtm = UnionBufferQueue.LIZ) != null && (unionBufferBtmCopy = unionBufferBtm.copy()) != null && (!Intrinsics.areEqual(unionBufferBtmCopy.getPageId(), pageInfoCurrent.getPageId()))) {
            pageInfoCurrent.setEarlierUnionBuffer(unionBufferBtmCopy);
        }
        pageInfoCurrent.onResume(resumeFuncOrigin);
        Iterator it2 = LIZ().iterator();
        while (it2.hasNext()) {
            ((IBtmPageCallback) it2.next()).onPageResumed(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0310 A[Catch: all -> 0x031a, TRY_LEAVE, TryCatch #2 {all -> 0x031a, blocks: (B:97:0x02d3, B:99:0x02ec, B:101:0x02f2, B:106:0x0300, B:108:0x0310), top: B:118:0x02d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b A[LOOP:0: B:15:0x0085->B:17:0x008b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0286  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.btm.api.model.BufferBtm LIZIZ(java.lang.Object r29, com.bytedance.android.btm.api.PageProp r30, boolean r31, com.bytedance.android.btm.impl.page.model.PageInfoStack r32, android.os.Bundle r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2.LIZIZ(java.lang.Object, com.bytedance.android.btm.api.PageProp, boolean, com.bytedance.android.btm.impl.page.model.PageInfoStack, android.os.Bundle):com.bytedance.android.btm.api.model.BufferBtm");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f7 A[PHI: r9
      0x01f7: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:40:0x00da, B:41:0x00dc, B:63:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, com.bytedance.android.btm.api.model.BufferBtm] */
    /* JADX WARN: Type inference failed for: r1v29, types: [T, com.bytedance.android.btm.api.model.BufferBtm] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(java.lang.Object r25, com.bytedance.android.btm.impl.page.model.PageInfoStack r26, com.bytedance.android.btm.impl.page.model.PageInfo r27, X.InterfaceC2303931F0a r28, X.C1F0T r29, com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin r30) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2.LJII(java.lang.Object, com.bytedance.android.btm.impl.page.model.PageInfoStack, com.bytedance.android.btm.impl.page.model.PageInfo, X.1F0a, X.1F0T, com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin):void");
    }
}
