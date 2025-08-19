package com.bytedance.android.live.manager;

import X.C1620930sAq;
import X.C1621110sB8;
import X.C1621550sBq;
import X.C814302zy;
import X.InterfaceC1620830sAg;
import X.InterfaceC1620860sAj;
import X.InterfaceC1620870sAk;
import X.InterfaceC1620970sAu;
import X.InterfaceC1621060sB3;
import com.bytedance.android.live.process.BasicPerfProcess;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizType;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LivePlatformExpWorkshop implements InterfaceC1620860sAj {
    public final InterfaceC1620870sAk LIZ;
    public boolean LIZIZ;
    public C1620930sAq LIZJ;

    @Override // X.InterfaceC1620860sAj
    public final void start() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        Iterator<T> it = this.LIZ.QX0().iterator();
        while (it.hasNext()) {
            ((InterfaceC1620830sAg) it.next()).launch();
        }
    }

    public LivePlatformExpWorkshop(InterfaceC1620870sAk expCtx) {
        Intrinsics.checkNotNullParameter(expCtx, "expCtx");
        this.LIZ = expCtx;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    @Override // X.InterfaceC1620860sAj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleResult(X.InterfaceC1621500sBl<?> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r8.getData()
            boolean r0 = r0 instanceof X.C1620930sAq
            if (r0 == 0) goto L94
            java.lang.Object r5 = r8.getData()
            boolean r0 = r5 instanceof X.C1620930sAq
            if (r0 == 0) goto L95
            X.0sAq r5 = (X.C1620930sAq) r5
            if (r5 == 0) goto L95
            X.0sAq r6 = r7.LIZJ
            r7.LIZJ = r5
            X.C1620950sAs.LIZIZ = r5
            com.bytedance.android.live.room.api.experience.log.ExpOptLog r0 = com.bytedance.android.live.room.api.experience.log.ExpOptLog.LIZ
            r0.getClass()
            java.lang.StringBuilder r2 = com.bytedance.android.live.room.api.experience.log.ExpOptLog.LIZJ()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "性能等级更新："
            r3.<init>(r0)
            r4 = 45
            if (r6 == 0) goto L52
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.android.live.room.api.experience.perf.LivePerfBizType r0 = r6.LIZ
            java.lang.String r0 = r0.name()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel r0 = r6.LIZIZ
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L54
        L52:
            java.lang.String r0 = "Normal-Default"
        L54:
            r3.append(r0)
            java.lang.String r0 = " --> "
            r3.append(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.android.live.room.api.experience.perf.LivePerfBizType r0 = r5.LIZ
            java.lang.String r0 = r0.name()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel r0 = r5.LIZIZ
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.append(r0)
            r0 = 10
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.append(r0)
            r3 = 0
            r2 = 0
            kotlin.jvm.internal.ALambdaS557S0200000_32 r1 = new kotlin.jvm.internal.ALambdaS557S0200000_32
            r0 = 0
            r1.<init>(r7, r5, r0)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIZILJ(r3, r2, r2, r1)
        L94:
            return
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.manager.LivePlatformExpWorkshop.handleResult(X.0sBl):void");
    }

    @Override // X.InterfaceC1620860sAj
    public final void processSource(InterfaceC1621060sB3 source) {
        Object next;
        C1620930sAq c1620930sAq;
        Intrinsics.checkNotNullParameter(source, "source");
        if (PlatformExpUtils.LIZIZ()) {
            List<Integer> list = C814302zy.LIZ;
            if (source instanceof C1621110sB8) {
                C1621110sB8 c1621110sB8 = (C1621110sB8) source;
                if (PlatformExpUtils.LIZIZ()) {
                    if (PlatformExpUtils.LIZJ().LJII()) {
                        if (CollectionsKt___CollectionsKt.contains(C814302zy.LIZ, c1621110sB8.LIZIZ) || CollectionsKt___CollectionsKt.contains(C814302zy.LIZIZ, c1621110sB8.LIZIZ)) {
                            c1620930sAq = new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P1);
                        } else {
                            return;
                        }
                    } else if (CollectionsKt___CollectionsKt.contains(C814302zy.LIZ, c1621110sB8.LIZIZ)) {
                        c1620930sAq = new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P0);
                    } else if (!CollectionsKt___CollectionsKt.contains(C814302zy.LIZIZ, c1621110sB8.LIZIZ)) {
                        return;
                    } else {
                        c1620930sAq = new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P1);
                    }
                    c1620930sAq.LIZLLL = c1621110sB8;
                    handleResult(new C1621550sBq(c1620930sAq));
                    return;
                }
                return;
            }
            return;
        }
        if (!(source instanceof C1621110sB8)) {
            return;
        }
        Lazy lazy = BasicPerfProcess.LIZ;
        C1621110sB8 source2 = (C1621110sB8) source;
        Intrinsics.checkNotNullParameter(source2, "source");
        Integer num = source2.LIZIZ;
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        List list2 = (List) BasicPerfProcess.LIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (Intrinsics.areEqual(((InterfaceC1620970sAu) obj).getType(), source2.LIZ)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((InterfaceC1620970sAu) it.next()).LIZ(iIntValue));
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (next != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1620930sAq c1620930sAq2 = (C1620930sAq) next;
        if (c1620930sAq2 == null) {
            return;
        }
        c1620930sAq2.LIZLLL = source2;
        handleResult(new C1621550sBq(c1620930sAq2));
    }
}
