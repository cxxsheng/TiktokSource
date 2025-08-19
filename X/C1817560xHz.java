package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817560xHz implements InterfaceC1818470xJS {
    public final String LIZ;
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZIZ;
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZJ;
    public final CopyOnWriteArrayList<AbstractC1817700xID> LIZLLL;
    public InterfaceC1818330xJE LJ;
    public AbstractC1817700xID LJFF;
    public XrRoomInfo LJI;

    public final void LJ() {
        String str;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doEventUpdate, virtualKey = ");
        AbstractC1817700xID abstractC1817700xID = this.LJFF;
        if (abstractC1817700xID != null) {
            str = abstractC1817700xID.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", uploadProvider = ");
        sb.append(this.LJ);
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.LIZIZ);
        linkedHashSet.addAll(this.LIZJ);
        linkedHashSet.addAll(this.LIZLLL);
        InterfaceC1818330xJE interfaceC1818330xJE = this.LJ;
        if (interfaceC1818330xJE != null) {
            String str2 = this.LIZ;
            XrRoomInfo xrRoomInfo = this.LJI;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC1817700xID) it.next()).LJI(this));
            }
            interfaceC1818330xJE.LIZ(str2, xrRoomInfo, arrayList, this.LJFF);
        }
        this.LJI = null;
    }

    public final void LIZIZ() {
        String str;
        AbstractC1817700xID next;
        Iterator<AbstractC1817700xID> it = this.LIZJ.iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                AbstractC1817700xID abstractC1817700xID = next;
                if (!abstractC1817700xID.LJ && (abstractC1817700xID.LIZJ() == 9999 || 9998 == abstractC1817700xID.LIZJ())) {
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
            sb.append("virtualKey = ");
            AbstractC1817700xID abstractC1817700xID3 = this.LJFF;
            if (abstractC1817700xID3 != null) {
                str = abstractC1817700xID3.LIZ;
            }
            sb.append(str);
            sb.append(", isSuccess! ->onServiceEnd()");
            xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
            AbstractC1817700xID abstractC1817700xID4 = this.LJFF;
            if (abstractC1817700xID4 != null) {
                abstractC1817700xID4.LIZ(0, 0);
                return;
            }
            return;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("virtualKey = ");
        AbstractC1817700xID abstractC1817700xID5 = this.LJFF;
        if (abstractC1817700xID5 != null) {
            str = abstractC1817700xID5.LIZ;
        }
        sb2.append(str);
        sb2.append(", ignore:timeOutStatusNode:");
        sb2.append(abstractC1817700xID2.LIZ);
        xrRtcLogger2.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb2));
    }

    public C1817560xHz(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = roomId;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LIZLLL = new CopyOnWriteArrayList<>();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        this.LJI = C1817110xHG.LIZJ(roomId);
    }

    public final void LJFF(AbstractC1817700xID node) {
        Intrinsics.checkNotNullParameter(node, "node");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBindNode, virtualKey = ");
        sb.append(node.LIZ);
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.LJFF, node)) {
            Iterator<AbstractC1817700xID> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LJI(this);
            }
            Iterator<AbstractC1817700xID> it2 = this.LIZJ.iterator();
            while (it2.hasNext()) {
                it2.next().LJI(this);
            }
            Iterator<AbstractC1817700xID> it3 = this.LIZLLL.iterator();
            while (it3.hasNext()) {
                it3.next().LJI(this);
            }
            this.LJI = null;
        }
    }

    @Override // X.InterfaceC1818470xJS
    public final void onResult(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult, monitorNode = ");
        sb.append(key);
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1817700xID> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            AbstractC1817700xID next = it.next();
            if (Intrinsics.areEqual(key, next.LIZ)) {
                arrayList.add(next);
            }
        }
        this.LIZIZ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList2 = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AbstractC1817700xID) it2.next()).LJI(this));
        }
        copyOnWriteArrayList2.addAll(arrayList2);
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList3 = this.LIZJ;
        ArrayList arrayList3 = new ArrayList();
        Iterator<AbstractC1817700xID> it3 = copyOnWriteArrayList3.iterator();
        while (it3.hasNext()) {
            AbstractC1817700xID next2 = it3.next();
            if (Intrinsics.areEqual(key, next2.LIZ)) {
                arrayList3.add(next2);
            }
        }
        this.LIZJ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList3));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList4 = this.LIZJ;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((AbstractC1817700xID) it4.next()).LJI(this));
        }
        copyOnWriteArrayList4.addAll(arrayList4);
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList5 = this.LIZLLL;
        ArrayList arrayList5 = new ArrayList();
        Iterator<AbstractC1817700xID> it5 = copyOnWriteArrayList5.iterator();
        while (it5.hasNext()) {
            AbstractC1817700xID next3 = it5.next();
            if (Intrinsics.areEqual(key, next3.LIZ)) {
                arrayList5.add(next3);
            }
        }
        this.LIZLLL.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList5));
        CopyOnWriteArrayList<AbstractC1817700xID> copyOnWriteArrayList6 = this.LIZLLL;
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            arrayList6.add(((AbstractC1817700xID) it6.next()).LJI(this));
        }
        copyOnWriteArrayList6.addAll(arrayList6);
        LIZIZ();
    }

    @Override // X.InterfaceC1818470xJS
    public final void LIZ(String key, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOptionalChanged, virtualKey = ");
        AbstractC1817700xID abstractC1817700xID = this.LJFF;
        Integer numValueOf = null;
        if (abstractC1817700xID != null) {
            str = abstractC1817700xID.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", key = ");
        sb.append(key);
        sb.append(", isOptional = ");
        sb.append(z);
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
        AbstractC1817700xID abstractC1817700xID2 = this.LJFF;
        if (abstractC1817700xID2 != null) {
            numValueOf = Integer.valueOf(abstractC1817700xID2.LIZJ());
        }
        if (C1817360xHf.LIZ(numValueOf)) {
            return;
        }
        LIZIZ();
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
            java.util.concurrent.CopyOnWriteArrayList<X.0xID> r0 = r4.LIZJ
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
            java.util.concurrent.CopyOnWriteArrayList<X.0xID> r0 = r4.LIZIZ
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1817560xHz.LIZLLL(int, java.lang.String):boolean");
    }

    @Override // X.InterfaceC1818470xJS
    public final void LIZJ(int i, String key) {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChanged, virtualKey = ");
        AbstractC1817700xID abstractC1817700xID = this.LJFF;
        String str2 = null;
        if (abstractC1817700xID != null) {
            str = abstractC1817700xID.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", key = ");
        sb.append(key);
        sb.append(", status = ");
        sb.append(i);
        sb.append(", --> return, currentStatus = ");
        AbstractC1817700xID abstractC1817700xID2 = this.LJFF;
        if (abstractC1817700xID2 != null) {
            numValueOf = Integer.valueOf(abstractC1817700xID2.LIZJ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb));
        AbstractC1817700xID abstractC1817700xID3 = this.LJFF;
        if (abstractC1817700xID3 != null) {
            numValueOf2 = Integer.valueOf(abstractC1817700xID3.LIZJ());
        } else {
            numValueOf2 = null;
        }
        if (C1817360xHf.LIZ(numValueOf2) || !C1817360xHf.LIZ(Integer.valueOf(i))) {
            return;
        }
        if (i == 1) {
            Iterator<AbstractC1817700xID> it = this.LIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC1817700xID next = it.next();
                if (Intrinsics.areEqual(next.LIZ, key)) {
                    if (next != null) {
                        AbstractC1817700xID abstractC1817700xID4 = this.LJFF;
                        if (abstractC1817700xID4 != null) {
                            abstractC1817700xID4.LIZ(1, null);
                        }
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onChanged, virtualKey = ");
                        AbstractC1817700xID abstractC1817700xID5 = this.LJFF;
                        if (abstractC1817700xID5 != null) {
                            str2 = abstractC1817700xID5.LIZ;
                        }
                        sb2.append(str2);
                        sb2.append(", key = ");
                        sb2.append(key);
                        sb2.append(", status = ");
                        sb2.append(i);
                        sb2.append(", --> onServiceEnd()");
                        xrRtcLogger2.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb2));
                        return;
                    }
                }
            }
            XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onChanged, virtualKey = ");
            AbstractC1817700xID abstractC1817700xID6 = this.LJFF;
            if (abstractC1817700xID6 != null) {
                str2 = abstractC1817700xID6.LIZ;
            }
            sb3.append(str2);
            sb3.append(", key = ");
            sb3.append(key);
            sb3.append(", status = ");
            sb3.append(i);
            sb3.append(", --> checkAllNodeUpload()");
            xrRtcLogger3.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb3));
            LIZIZ();
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onChanged, virtualKey = ");
        AbstractC1817700xID abstractC1817700xID7 = this.LJFF;
        if (abstractC1817700xID7 != null) {
            str2 = abstractC1817700xID7.LIZ;
        }
        sb4.append(str2);
        sb4.append(",key = ");
        sb4.append(key);
        sb4.append(", status = ");
        sb4.append(i);
        sb4.append(", --> checkAllNodeUpload()");
        xrRtcLogger.LJI("XrNodesUploadAbility_xrmonitor", StringBuilderCache.release(sb4));
        LIZIZ();
    }
}
