package com.bytedance.android.btm.impl.page.lifecycle.layer2;

import X.C1F0T;
import X.C1F0Y;
import X.C20308514Rs;
import X.C2303321Ez1;
import X.C438700H2b;
import X.InterfaceC2303931F0a;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS109S1000000_11;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BaseFilter<T> {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public BaseFilter() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseFilter_");
        sb.append("filterPageResume");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BaseFilter_");
        sb2.append("onResumed");
        this.LIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BaseFilter_");
        sb3.append("isResumeFiltered");
        this.LIZIZ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("BaseFilter_");
        sb4.append("onPaused");
        this.LIZJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("BaseFilter_");
        sb5.append("isPauseFiltered");
        this.LIZLLL = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("BaseFilter_");
        sb6.append("onSaveInstanceState");
        StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("BaseFilter_");
        sb7.append("onDestroyed");
        this.LJ = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("BaseFilter_");
        sb8.append("pausePrePage");
        this.LJFF = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("BaseFilter_");
        sb9.append("onResumedDirectly");
        this.LJI = StringBuilderCache.release(sb9);
    }

    public final void LIZJ(T t2) {
        String name = t2.getClass().getName();
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(t2);
        if (pageInfoStackLJIIIIZZ != null) {
            BtmPageLifecycleCallbackV2.LIZJ(t2, pageInfoStackLJIIIIZZ);
            ALogger.INSTANCE.btmLayer2(this.LJ, false, new ALambdaS137S1000000_50(name, 31));
        }
    }

    public final ResumeFilterReason LJ(T t2, ResumeFuncOrigin resumeFuncOrigin) {
        String name = t2.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer2(this.LIZ, false, new ALambdaS137S1000000_50(name, 32));
        ResumeFilterReason resumeFilterReasonLIZIZ = LIZIZ(t2, resumeFuncOrigin);
        if (resumeFilterReasonLIZIZ != null) {
            return resumeFilterReasonLIZIZ;
        }
        LJFF(t2, resumeFuncOrigin);
        aLogger.btmLayer2(this.LIZ, false, new ALambdaS105S1000000_7(name, 19));
        return null;
    }

    public final void LIZLLL(T t2, PauseFuncOrigin pauseFuncOrigin) {
        String name = t2.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer2(this.LIZJ, false, new ALambdaS215S1100000_39(name, pauseFuncOrigin, 6));
        String name2 = t2.getClass().getName();
        aLogger.btmLayer2(this.LIZLLL, false, new ALambdaS215S1100000_39(name2, pauseFuncOrigin, 3));
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(t2);
        if (pageInfoStackLJIIIIZZ != null) {
            if (pageInfoStackLJIIIIZZ.getPageState() != BtmPageLifecycle.State.RESUMED) {
                aLogger.btmLayer2(this.LIZLLL, false, new ALambdaS105S1000000_7(name2, 14));
            } else {
                aLogger.btmLayer2(this.LIZLLL, false, new ALambdaS132S1000000_39(name2, 4));
                boolean z = BtmPageLifecycleCallbackV2.LIZ;
                PageInfoStack pageInfoStackLJIIIIZZ2 = BtmPageRecorder.LJIIIIZZ(t2);
                if (pageInfoStackLJIIIIZZ2 == null) {
                    Intrinsics.throwNpe();
                }
                BtmPageLifecycleCallbackV2.LIZLLL(t2, pageInfoStackLJIIIIZZ2, pauseFuncOrigin);
                return;
            }
        }
        aLogger.btmLayer2(this.LIZJ, false, new ALambdaS105S1000000_7(name, 18));
    }

    public ResumeFilterReason LIZIZ(T t2, ResumeFuncOrigin resumeFuncOrigin) {
        String str;
        String name = t2.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer2(this.LIZIZ, false, new ALambdaS215S1100000_39(name, resumeFuncOrigin, 4));
        String str2 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(t2);
        if (pageInfoStackLJIIIIZZ != null) {
            if (pageInfoStackLJIIIIZZ.getPageState() == BtmPageLifecycle.State.RESUMED) {
                aLogger.btmLayer2(this.LIZIZ, false, new ALambdaS105S1000000_7(name, 15));
                return ResumeFilterReason.PageStateDuplicate;
            }
            if (C2303321Ez1.LIZIZ().isAppBackground()) {
                aLogger.btmLayer2(this.LIZIZ, false, new ALambdaS105S1000000_7(name, 16));
                return ResumeFilterReason.AppBackground;
            }
            if (!CollectionsKt___CollectionsKt.contains(C2303321Ez1.LIZIZ().LJJIJIIJI(), C1F0Y.LIZJ(t2))) {
                aLogger.btmLayer2(this.LIZIZ, false, new ALambdaS105S1000000_7(name, 17));
                return ResumeFilterReason.NotTopActivity;
            }
            C1F0T c1f0tLIZ = PageWoods.LIZ(t2);
            if (c1f0tLIZ != null && c1f0tLIZ.f && (str = c1f0tLIZ.e) != null && str.length() != 0) {
                aLogger.btmLayer2(this.LIZIZ, false, new ALambdaS215S1100000_39(name, c1f0tLIZ, 5));
                if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIILIIL() == 1) {
                    C438700H2b<Object> c438700H2b = new C438700H2b<>(t2);
                    ResumeFuncOrigin resumeFuncOrigin2 = (ResumeFuncOrigin) ((LinkedHashMap) c1f0tLIZ.k).get(c438700H2b);
                    if (resumeFuncOrigin2 == null || !resumeFuncOrigin2.isManual()) {
                        c1f0tLIZ.k.put(c438700H2b, resumeFuncOrigin);
                    }
                } else if (resumeFuncOrigin.isManual()) {
                    ((ArrayList) c1f0tLIZ.j).add(new C438700H2b(t2));
                } else {
                    ((ArrayList) c1f0tLIZ.i).add(new C438700H2b(t2));
                }
                return ResumeFilterReason.ExecuteActivityResume;
            }
            aLogger.btmLayer2(this.LIZIZ, false, new ALambdaS132S1000000_39(name, 5));
            return null;
        }
        return ResumeFilterReason.InfoStackNull;
    }

    public final void LJFF(T t2, ResumeFuncOrigin resumeFuncOrigin) {
        BtmPageLifecycle.State pageState;
        BtmPageLifecycle.State pageState2;
        String name = t2.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer2(this.LJI, false, new ALambdaS215S1100000_39(name, resumeFuncOrigin, 7));
        aLogger.btmLayer2(this.LJFF, false, new ALambdaS109S1000000_11(t2.getClass().getName(), 3));
        Object objLIZ = C20308514Rs.LIZ();
        if (objLIZ != null) {
            String str = BtmPageRecorder.LIZ;
            PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(objLIZ);
            if (pageInfoStackLJIIIIZZ != null) {
                pageState2 = pageInfoStackLJIIIIZZ.getPageState();
            } else {
                pageState2 = null;
            }
            if (pageState2 == BtmPageLifecycle.State.RESUMED) {
                boolean z = BtmPageLifecycleCallbackV2.LIZ;
                BtmPageLifecycleCallbackV2.LIZLLL(objLIZ, pageInfoStackLJIIIIZZ, PauseFuncOrigin.PausePre);
            }
        }
        C1F0T c1f0tLIZ = PageWoods.LIZ(t2);
        if (c1f0tLIZ != null) {
            for (InterfaceC2303931F0a interfaceC2303931F0a : c1f0tLIZ.LJIILJJIL()) {
                if (interfaceC2303931F0a.LJIIIZ()) {
                    Object objLIZ2 = interfaceC2303931F0a.LIZ();
                    if (!Intrinsics.areEqual(objLIZ2, t2)) {
                        String str2 = BtmPageRecorder.LIZ;
                        PageInfoStack pageInfoStackLJIIIIZZ2 = BtmPageRecorder.LJIIIIZZ(objLIZ2);
                        if (pageInfoStackLJIIIIZZ2 != null) {
                            pageState = pageInfoStackLJIIIIZZ2.getPageState();
                        } else {
                            pageState = null;
                        }
                        if (pageState == BtmPageLifecycle.State.RESUMED) {
                            boolean z2 = BtmPageLifecycleCallbackV2.LIZ;
                            if (objLIZ2 == null) {
                                Intrinsics.throwNpe();
                            }
                            BtmPageLifecycleCallbackV2.LIZLLL(objLIZ2, pageInfoStackLJIIIIZZ2, PauseFuncOrigin.PausePre);
                        }
                    }
                }
            }
        }
        boolean z3 = BtmPageLifecycleCallbackV2.LIZ;
        String str3 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ3 = BtmPageRecorder.LJIIIIZZ(t2);
        if (pageInfoStackLJIIIIZZ3 == null) {
            Intrinsics.throwNpe();
        }
        BtmPageLifecycleCallbackV2.LJ(t2, pageInfoStackLJIIIIZZ3, resumeFuncOrigin);
    }

    public static void LIZ(Object obj, C1F0T c1f0t, BufferBtm bufferBtm) {
        InterfaceC2303931F0a interfaceC2303931F0aLJIIJJI;
        if (bufferBtm != null && BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIJLIJ() == 1 && c1f0t != null && (interfaceC2303931F0aLJIIJJI = c1f0t.LJIIJJI(obj)) != null && bufferBtm.getTreeId().length() > 0 && Intrinsics.areEqual(interfaceC2303931F0aLJIIJJI.LJ(), bufferBtm.getTreeId())) {
            InterfaceC2303931F0a interfaceC2303931F0aLJIIL = c1f0t.LJIIL(bufferBtm.getNodeId());
            if (!Intrinsics.areEqual(interfaceC2303931F0aLJIIL, interfaceC2303931F0aLJIIJJI)) {
                interfaceC2303931F0aLJIIJJI.LJII(interfaceC2303931F0aLJIIL);
            }
        }
    }
}
