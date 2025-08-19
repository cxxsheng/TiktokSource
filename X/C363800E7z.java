package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0E7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363800E7z extends AbstractC400460FgH {
    public final IYaTaInstance LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;
    public Map<String, ? extends Object> LJFF;
    public List<Map<String, Object>> LJI;

    @Override // X.AbstractC400460FgH
    public final AbstractC400460FgH LIZ() {
        return new C363800E7z(this.LIZJ, this.LIZLLL, MapsKt__MapsKt.toMutableMap(this.LJ), MapsKt__MapsKt.toMutableMap(this.LIZ), this.LJFF, this.LIZIZ, this.LJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // X.AbstractC400460FgH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZIZ() {
        /*
            r7 = this;
            java.lang.String r1 = r7.LIZLLL
            r3 = 0
            if (r1 == 0) goto La4
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r0 = r7.LIZJ
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r1 = r0.LJIILJJIL(r1)
            if (r1 == 0) goto La5
            java.util.Map r0 = r1.getFields()
            if (r0 == 0) goto La5
            java.util.Map r2 = kotlin.collections.MapsKt.toMap(r0)
        L17:
            X.0E5Z r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L21
            java.util.Map r3 = r0.LIZLLL()
        L21:
            r5 = 2
            kotlin.Pair[] r1 = new kotlin.Pair[r5]
            if (r2 != 0) goto L2a
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
        L2a:
            java.lang.String r0 = "fields"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            r6 = 0
            r1[r6] = r0
            if (r3 != 0) goto L39
            java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
        L39:
            java.lang.String r0 = "features"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)
            r4 = 1
            r1[r4] = r0
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r1)
            r0 = 7
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r0 = r7.LIZJ
            java.util.Map r1 = r0.LJIIJ()
            java.lang.String r0 = "__local"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r6] = r0
            java.lang.String r0 = "__data"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)
            r2[r4] = r0
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7.LIZ
            java.lang.String r0 = "__biz"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r0 = r7.LIZJ
            java.util.Map r1 = r0.LJIIIZ()
            java.lang.String r0 = "__global"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "__uplink"
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r7.LJFF
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r2[r0] = r1
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r7.LIZIZ
            java.lang.String r0 = "__request"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "__adjustExpr"
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r7.LJI
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 6
            r2[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r7.LJ
            java.util.Map r0 = kotlin.collections.MapsKt.plus(r1, r0)
            return r0
        La4:
            r1 = r3
        La5:
            r2 = r3
            if (r1 == 0) goto L21
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C363800E7z.LIZIZ():java.util.Map");
    }

    public C363800E7z(IYaTaInstance iYaTaInstance, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4, List<Map<String, Object>> list) {
        super(map2, map4);
        this.LIZJ = iYaTaInstance;
        this.LIZLLL = str;
        this.LJ = map;
        this.LJFF = map3;
        this.LJI = list;
    }
}
