package X;

import android.view.View;
import com.bytedance.android.ec.yata.chain.trigger.EventDebugInfo;
import com.bytedance.android.ec.yata.chain.trigger.PipDataNode;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F1V, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F1V extends C0E62 {
    public static final /* synthetic */ int LJIILIIL = 0;
    public String LIZJ;
    public String LIZLLL;
    public final IYaTaInstance LJ;
    public final String LJFF;
    public final String LJI;
    public final View LJII;
    public final C1F1W LJIIIIZZ;
    public final C2304191F1a LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final C1F1Y LJIIL;

    @Override // X.C0E62
    public final String LJFF() {
        return this.LIZLLL;
    }

    @Override // X.C0E62
    public final String LJI() {
        return this.LIZJ;
    }

    @Override // X.C0E62
    public final String LJII() {
        return this.LJFF;
    }

    @Override // X.C0E62
    public final String LJIIIZ() {
        return this.LJIIJ;
    }

    @Override // X.C0E62
    public final IYaTaInstance LJIILIIL() {
        return this.LJ;
    }

    @Override // X.C0E62
    public final String LJIILL() {
        return this.LJIIJJI;
    }

    @Override // X.C0E62
    public final String LJIJJ() {
        return this.LJI;
    }

    @Override // X.C0E62
    public final View LJIJJLI() {
        return this.LJII;
    }

    @Override // X.C0E62
    public final C1F1Y LJIL() {
        return this.LJIIL;
    }

    @Override // X.C0E62
    public final Map<String, Object> LJIIIIZZ() {
        return this.LJIIIIZZ.LJ.LJ;
    }

    @Override // X.C0E62
    public final YataProtocol LJIIJJI() {
        return this.LJIIIZ.LIZ;
    }

    @Override // X.C0E62
    public final C0E66 LJIIL() {
        return this.LJIIIIZZ.LIZ;
    }

    @Override // X.C0E62
    public final Map<String, Object> LJIILLIIL() {
        return this.LJIIIIZZ.LJ.LIZLLL;
    }

    @Override // X.C0E62
    public final String LJIJ() {
        return this.LJIIIIZZ.LIZIZ;
    }

    @Override // X.C0E62
    public final long LJJ() {
        return this.LJIIIIZZ.LJ.LIZIZ;
    }

    @Override // X.C0E62
    public final C363060E5d LJJI() {
        return this.LJIIIIZZ.LIZJ;
    }

    @Override // X.C0E62
    public final Map<String, Object> LJJII() {
        C363060E5d c363060E5d = this.LJIIIIZZ.LIZJ;
        if (c363060E5d != null) {
            return c363060E5d.LJII(this);
        }
        return null;
    }

    @Override // X.C0E62
    public final void LJJIIZ() {
        C2301791EwY c2301791EwY = this.LJIIIIZZ.LJ;
        c2301791EwY.getClass();
        c2301791EwY.LJII = new ArrayList();
    }

    @Override // X.C0E62
    @Deprecated(message = "废弃, 历史老逻辑，不要用，很容易出错", replaceWith = @ReplaceWith(expression = "TriggerParams", imports = {}))
    public final Object LJIILJJIL() {
        PipDataNode latestNode;
        PipDataNode pipDataNode = this.LJIIIIZZ.LIZLLL;
        if (pipDataNode == null || (latestNode = pipDataNode.getLatestNode(pipDataNode)) == null) {
            return null;
        }
        return latestNode.getData();
    }

    @Override // X.C0E62
    public final C0E62 LIZLLL() {
        PipDataNode pipDataNodeCopy;
        C1F1W c1f1w = this.LJIIIIZZ;
        PipDataNode pipDataNode = c1f1w.LIZLLL;
        C2301791EwY c2301791EwY = null;
        EventDebugInfo eventDebugInfoCopy = null;
        if (pipDataNode != null) {
            pipDataNodeCopy = pipDataNode.copy(pipDataNode.key, pipDataNode.data, pipDataNode.previous, pipDataNode.next);
        } else {
            pipDataNodeCopy = null;
        }
        C2301791EwY c2301791EwY2 = c1f1w.LJ;
        if (c2301791EwY2 != null) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(c2301791EwY2.LIZLLL);
            Map mutableMap2 = MapsKt__MapsKt.toMutableMap(c2301791EwY2.LJ);
            EventDebugInfo eventDebugInfo = c2301791EwY2.LJIIIIZZ;
            if (eventDebugInfo != null) {
                eventDebugInfoCopy = eventDebugInfo.copy(eventDebugInfo.totalDebugParams);
            }
            c2301791EwY = new C2301791EwY(c2301791EwY2.LIZ, c2301791EwY2.LIZIZ, c2301791EwY2.LIZJ, mutableMap, mutableMap2, c2301791EwY2.LJFF, c2301791EwY2.LJI, c2301791EwY2.LJII, eventDebugInfoCopy);
        }
        C1F1V c1f1v = new C1F1V(this.LJ, this.LJFF, this.LJI, this.LJII, new C1F1W(c1f1w.LIZIZ, c1f1w.LIZJ, pipDataNodeCopy, c2301791EwY), this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL);
        c1f1v.LIZJ = this.LIZLLL;
        c1f1v.LIZLLL = UUID.randomUUID().toString();
        return c1f1v;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        IYaTaInstance iYaTaInstance = this.LJ;
        int iHashCode9 = 0;
        if (iYaTaInstance != null) {
            iHashCode = iYaTaInstance.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.LJFF;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.LJI;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        View view = this.LJII;
        if (view != null) {
            iHashCode4 = view.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        C1F1W c1f1w = this.LJIIIIZZ;
        if (c1f1w != null) {
            iHashCode5 = c1f1w.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        C2304191F1a c2304191F1a = this.LJIIIZ;
        if (c2304191F1a != null) {
            iHashCode6 = c2304191F1a.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str3 = this.LJIIJ;
        if (str3 != null) {
            iHashCode7 = str3.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        String str4 = this.LJIIJJI;
        if (str4 != null) {
            iHashCode8 = str4.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        C1F1Y c1f1y = this.LJIIL;
        if (c1f1y != null) {
            iHashCode9 = c1f1y.hashCode();
        }
        return i8 + iHashCode9;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventInputV1(instance=");
        sb.append(this.LJ);
        sb.append(", debugChainId=");
        sb.append(this.LJFF);
        sb.append(", renderNodeKey=");
        sb.append(this.LJI);
        sb.append(", targetView=");
        sb.append(this.LJII);
        sb.append(", eventContext=");
        sb.append(this.LJIIIIZZ);
        sb.append(", saveState=");
        sb.append(this.LJIIIZ);
        sb.append(", chainStartSource=");
        sb.append(this.LJIIJ);
        sb.append(", monitorTag=");
        sb.append(this.LJIIJJI);
        sb.append(", triggerListener=");
        sb.append(this.LJIIL);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // X.C0E62
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LJ() {
        /*
            r8 = this;
            X.1F1W r0 = r8.LJIIIIZZ
            X.1EwY r2 = r0.LJ
            java.lang.String r1 = r2.LIZJ
            r4 = 0
            if (r1 == 0) goto La8
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r0 = r2.LIZ
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r1 = r0.LJIILJJIL(r1)
            if (r1 == 0) goto La9
            java.util.Map r0 = r1.getFields()
            if (r0 == 0) goto La9
            java.util.Map r3 = kotlin.collections.MapsKt.toMap(r0)
        L1b:
            X.0E5Z r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L25
            java.util.Map r4 = r0.LIZLLL()
        L25:
            r6 = 2
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            if (r3 != 0) goto L2e
            java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
        L2e:
            java.lang.String r0 = "fields"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)
            r7 = 0
            r1[r7] = r0
            if (r4 != 0) goto L3d
            java.util.Map r4 = kotlin.collections.MapsKt.emptyMap()
        L3d:
            java.lang.String r0 = "features"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r4)
            r5 = 1
            r1[r5] = r0
            java.util.Map r4 = kotlin.collections.MapsKt.mapOf(r1)
            r0 = 7
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r0 = r2.LIZ
            java.util.Map r1 = r0.LJIIJ()
            java.lang.String r0 = "__local"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r7] = r0
            java.lang.String r0 = "__data"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r4)
            r3[r5] = r0
            java.lang.String r1 = "__biz"
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.LJ
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r3[r6] = r0
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r0 = r2.LIZ
            java.util.Map r1 = r0.LJIIIZ()
            java.lang.String r0 = "__global"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r3[r0] = r1
            java.lang.String r1 = "__uplink"
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r2.LJFF
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r3[r0] = r1
            java.lang.String r1 = "__request"
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r2.LJI
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 5
            r3[r0] = r1
            java.lang.String r1 = "__adjustExpr"
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r2.LJII
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 6
            r3[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r3)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.LIZLLL
            java.util.Map r0 = kotlin.collections.MapsKt.plus(r1, r0)
            return r0
        La8:
            r1 = r4
        La9:
            r3 = r4
            if (r1 == 0) goto L25
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1F1V.LJ():java.util.Map");
    }

    @Override // X.C0E62
    public final void LJJIIZI(Map<String, ? extends Object> map) {
        this.LJIIIIZZ.LJ.LJI = map;
    }

    @Override // X.C0E62
    public final void LJJIJ(Map<String, ? extends Object> map) {
        this.LJIIIIZZ.LJ.LJFF = map;
    }

    @Override // X.C0E62
    public final void LJJIJIIJI(C0E66 c0e66) {
        this.LJIIIIZZ.LIZ = c0e66;
    }

    @Override // X.C0E62
    public final void LJJIJIIJIL(C363060E5d c363060E5d) {
        this.LJIIIIZZ.LIZJ = c363060E5d;
    }

    @Override // X.C0E62
    public final Object LJIIJ(String str) {
        EventDebugInfo eventDebugInfo = this.LJIIIIZZ.LJ.LJIIIIZZ;
        if (eventDebugInfo != null) {
            return eventDebugInfo.getDebugInfo(str);
        }
        return null;
    }

    @Override // X.C0E62
    public final void LJJIIJ(Map<String, ? extends Object> map) {
        Map<String, Object> map2 = this.LJIIIIZZ.LJ.LJ;
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        map2.putAll(map);
    }

    @Override // X.C0E62
    public final void LJJIIJZLJL(Map<String, ? extends Object> map) {
        Map<String, Object> map2 = this.LJIIIIZZ.LJ.LIZLLL;
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        map2.putAll(map);
    }

    public final void LJJIJIL(YataProtocol yataProtocol) {
        YataProtocol yataProtocolLIZJ;
        C2304191F1a c2304191F1a = this.LJIIIZ;
        if (yataProtocol != null) {
            c2304191F1a.getClass();
            yataProtocolLIZJ = yataProtocol.LIZJ(2);
        } else {
            yataProtocolLIZJ = null;
        }
        c2304191F1a.LIZ = yataProtocolLIZJ;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1F1V) {
                C1F1V c1f1v = (C1F1V) obj;
                if (Intrinsics.areEqual(this.LJ, c1f1v.LJ) && Intrinsics.areEqual(this.LJFF, c1f1v.LJFF) && Intrinsics.areEqual(this.LJI, c1f1v.LJI) && Intrinsics.areEqual(this.LJII, c1f1v.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1f1v.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1f1v.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1f1v.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1f1v.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1f1v.LJIIL)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.C0E62
    public final void LIZIZ(String str, Function0<? extends Object> function0) {
        EventDebugInfo eventDebugInfo = this.LJIIIIZZ.LJ.LJIIIIZZ;
        if (eventDebugInfo != null) {
            eventDebugInfo.addDebugInfo(str, function0);
        }
    }

    @Override // X.C0E62
    @Deprecated(message = "废弃, 历史老逻辑，不要用，很容易出错")
    public final void LIZJ(Object obj, String str) {
        C1F1W c1f1w = this.LJIIIIZZ;
        c1f1w.getClass();
        PipDataNode pipDataNode = new PipDataNode(str, obj, null, null);
        PipDataNode pipDataNode2 = c1f1w.LIZLLL;
        if (pipDataNode2 == null) {
            c1f1w.LIZLLL = pipDataNode;
        } else {
            pipDataNode2.append(pipDataNode2, pipDataNode);
        }
    }

    @Override // X.C0E62
    public final void LIZ(Boolean bool, Boolean bool2, boolean z) {
        this.LJIIIIZZ.LJ.LJII.add(MapsKt__MapsKt.mapOf(TuplesKt.to("filter", bool), TuplesKt.to("match_node", bool2), TuplesKt.to("res", Boolean.valueOf(z))));
    }

    public C1F1V(IYaTaInstance iYaTaInstance, String str, String str2, View view, C1F1W c1f1w, C2304191F1a c2304191F1a, String str3, String str4, C1F1Y c1f1y) {
        this.LJ = iYaTaInstance;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = view;
        this.LJIIIIZZ = c1f1w;
        this.LJIIIZ = c2304191F1a;
        this.LJIIJ = str3;
        this.LJIIJJI = str4;
        this.LJIIL = c1f1y;
    }
}
