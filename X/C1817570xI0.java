package X;

import android.os.SystemClock;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xI0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817570xI0 implements InterfaceC1815330xEO, InterfaceC1818470xJS {
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZJ = new CopyOnWriteArrayList<>();
    public String LIZLLL = "";
    public String LJ = "";
    public InterfaceC1818330xJE LJFF;
    public XrRoomInfo LJI;
    public boolean LJII;
    public Integer LJIIIIZZ;
    public volatile Long LJIIIZ;
    public volatile int LJIIJ;

    public final void LJ() {
        AbstractC1817700xID next;
        Iterator<AbstractC1817700xID> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                AbstractC1817700xID abstractC1817700xID = next;
                if (abstractC1817700xID.LIZJ() == 9999 || 9998 == abstractC1817700xID.LIZJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractC1817700xID abstractC1817700xID2 = next;
        if (abstractC1817700xID2 == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(", isSuccess! ->onServiceEnd()");
            xrRtcLogger.LJI("XrMonitorService", StringBuilderCache.release(sb));
            this.LJII = true;
            LJFF();
            return;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this);
        sb2.append(", ignore:timeOutStatusNode:");
        sb2.append(abstractC1817700xID2.LIZ);
        xrRtcLogger2.LJI("XrMonitorService", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1815330xEO
    public final void start() {
        this.LJIIIZ = Long.valueOf(SystemClock.elapsedRealtime());
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        this.LJI = C1817110xHG.LIZJ(this.LJ);
        Iterator<AbstractC1817700xID> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(this, true);
        }
        Iterator<AbstractC1817700xID> it2 = this.LIZIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LJ(this, true);
        }
        Iterator<AbstractC1817700xID> it3 = this.LIZJ.iterator();
        while (it3.hasNext()) {
            it3.next().LJ(this, true);
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(", start():serviceStatus is SERVICE_STATE_RUNNING");
        xrRtcLogger.LJI("XrMonitorService", StringBuilderCache.release(sb));
        this.LJIIJ = 0;
    }

    public final void LJFF() {
        if (this.LJIIIZ == null) {
            return;
        }
        if (this.LJIIJ == 1) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(", onServiceEnd:serviceStatus already is SERVICE_STATE_END");
            xrRtcLogger.LJI("XrMonitorService", StringBuilderCache.release(sb));
            return;
        }
        this.LJIIJ = 1;
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this);
        sb2.append(", onServiceEnd: 赋值serviceStatus = SERVICE_STATE_END");
        xrRtcLogger2.LJI("XrMonitorService", StringBuilderCache.release(sb2));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.LIZ);
        linkedHashSet.addAll(this.LIZIZ);
        linkedHashSet.addAll(this.LIZJ);
        InterfaceC1818330xJE interfaceC1818330xJE = this.LJFF;
        if (interfaceC1818330xJE != null) {
            String str = this.LJ;
            XrRoomInfo xrRoomInfo = this.LJI;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC1817700xID) it.next()).LJI(this));
            }
            interfaceC1818330xJE.LIZ(str, xrRoomInfo, arrayList, new InterfaceC1818400xJL() { // from class: X.0xJD
                @Override // X.InterfaceC1818400xJL
                public final Long LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC1818400xJL
                public final int LIZJ() {
                    return !this.LIZ.LJII ? 1 : 0;
                }

                @Override // X.InterfaceC1818400xJL
                public final Integer getEndReason() {
                    return this.LIZ.LJIIIIZZ;
                }

                @Override // X.InterfaceC1818400xJL
                public final String getKey() {
                    return this.LIZ.LIZLLL;
                }

                @Override // X.InterfaceC1818400xJL
                public final Long getStartTime() {
                    return this.LIZ.LJIIIZ;
                }
            });
        }
        this.LJI = null;
    }

    @Override // X.InterfaceC1815330xEO
    public final void cancel(int i) {
        if (this.LJIIIZ == null || this.LJIIJ == 1) {
            return;
        }
        this.LJIIIIZZ = Integer.valueOf(i);
        this.LJII = false;
        LJFF();
    }

    @Override // X.InterfaceC1815330xEO
    @Deprecated(message = "废弃，目前一起看上报系统还在用，如果使用非commonMonitorNode节点，用这里获取node会有问题", replaceWith = @ReplaceWith(expression = "CallingPatronSaint.getNodeControllerByKey", imports = {}))
    public final AbstractC1817700xID LIZIZ(String key) {
        AbstractC1817700xID abstractC1817700xID;
        AbstractC1817700xID next;
        AbstractC1817700xID next2;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<AbstractC1817700xID> it = this.LIZ.iterator();
        while (true) {
            abstractC1817700xID = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, key)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractC1817700xID abstractC1817700xID2 = next;
        if (abstractC1817700xID2 == null) {
            Iterator<AbstractC1817700xID> it2 = this.LIZIZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(next2.LIZ, key)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            AbstractC1817700xID abstractC1817700xID3 = next2;
            if (abstractC1817700xID3 == null) {
                Iterator<AbstractC1817700xID> it3 = this.LIZJ.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    AbstractC1817700xID next3 = it3.next();
                    if (Intrinsics.areEqual(next3.LIZ, key)) {
                        abstractC1817700xID = next3;
                        break;
                    }
                }
                return abstractC1817700xID;
            }
            return abstractC1817700xID3;
        }
        return abstractC1817700xID2;
    }

    @Override // X.InterfaceC1818470xJS
    public final void onResult(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult, monitorNode = ");
        sb.append(key);
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1817700xID> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            AbstractC1817700xID next = it.next();
            if (Intrinsics.areEqual(key, next.LIZ)) {
                arrayList.add(next);
            }
        }
        this.LIZ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList2 = this.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AbstractC1817700xID) it2.next()).LJI(this));
        }
        copyOnWriteArrayList2.addAll(arrayList2);
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList3 = this.LIZIZ;
        ArrayList arrayList3 = new ArrayList();
        Iterator<AbstractC1817700xID> it3 = copyOnWriteArrayList3.iterator();
        while (it3.hasNext()) {
            AbstractC1817700xID next2 = it3.next();
            if (Intrinsics.areEqual(key, next2.LIZ)) {
                arrayList3.add(next2);
            }
        }
        this.LIZIZ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList3));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList4 = this.LIZIZ;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((AbstractC1817700xID) it4.next()).LJI(this));
        }
        copyOnWriteArrayList4.addAll(arrayList4);
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList5 = this.LIZJ;
        ArrayList arrayList5 = new ArrayList();
        Iterator<AbstractC1817700xID> it5 = copyOnWriteArrayList5.iterator();
        while (it5.hasNext()) {
            AbstractC1817700xID next3 = it5.next();
            if (Intrinsics.areEqual(key, next3.LIZ)) {
                arrayList5.add(next3);
            }
        }
        this.LIZJ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList5));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList6 = this.LIZJ;
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            arrayList6.add(((AbstractC1817700xID) it6.next()).LJI(this));
        }
        copyOnWriteArrayList6.addAll(arrayList6);
        LJ();
    }

    @Override // X.InterfaceC1818470xJS
    public final void LIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOptionalChanged, key = ");
        sb.append(key);
        sb.append(", isOptional = ");
        sb.append(z);
        xrRtcLogger.LJI("XrMonitorService", StringBuilderCache.release(sb));
        LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    @Override // X.InterfaceC1818470xJS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(int r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = 1
            if (r5 != 0) goto L25
            java.util.concurrent.CopyOnWriteArrayList<X.0xID> r0 = r4.LIZIZ
            java.util.Iterator r2 = r0.iterator()
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0xID r0 = (X.AbstractC1817700xID) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto Le
            if (r1 != 0) goto L46
        L25:
            java.util.concurrent.CopyOnWriteArrayList<X.0xID> r0 = r4.LIZ
            java.util.Iterator r2 = r0.iterator()
        L2b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0xID r0 = (X.AbstractC1817700xID) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L2b
            if (r1 == 0) goto L47
            if (r5 == 0) goto L46
            if (r5 != r3) goto L47
        L46:
            return r3
        L47:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817570xI0.LIZLLL(int, java.lang.String):boolean");
    }

    @Override // X.InterfaceC1818470xJS
    public final void LIZJ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("XrMonitorService", "onChanged");
        if (i == 1) {
            Iterator<AbstractC1817700xID> it = this.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC1817700xID next = it.next();
                if (Intrinsics.areEqual(next.LIZ, key)) {
                    if (next != null) {
                        this.LJII = false;
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onChanged, key = ");
                        sb.append(key);
                        sb.append(", status = ");
                        sb.append(i);
                        sb.append(", --> onServiceEnd()");
                        xrRtcLogger2.LJI("XrMonitorService", StringBuilderCache.release(sb));
                        LJFF();
                        return;
                    }
                }
            }
            XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onChanged:key = ");
            sb2.append(key);
            sb2.append(", status = ");
            sb2.append(i);
            sb2.append(", --> checkAllNodeUpload()");
            xrRtcLogger3.LJI("XrMonitorService", StringBuilderCache.release(sb2));
            LJ();
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onChanged:key = ");
        sb3.append(key);
        sb3.append(", status = ");
        sb3.append(i);
        sb3.append(", --> checkAllNodeUpload()");
        xrRtcLogger.LJI("XrMonitorService", StringBuilderCache.release(sb3));
        LJ();
    }
}
