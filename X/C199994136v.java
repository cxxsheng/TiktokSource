package X;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.136v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199994136v {
    public AnonymousClass1345 LIZ;
    public Context LIZIZ;
    public InterfaceC199996136x LIZJ;
    public List<String> LIZLLL;
    public List<String> LJ;
    public boolean LJI;
    public boolean LJII;
    public final Map<String, C136P> LJFF = new LinkedHashMap();
    public final C199995136w LJIIIIZZ = new C136N() { // from class: X.136w
        @Override // X.C136N
        public final Context getContext() {
            Context context = this.LIZ.LIZIZ;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
            }
            return context;
        }

        @Override // X.C136N
        public final void LIZ(String category, Map<String, ? extends Object> values) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(values, "values");
            C199994136v c199994136v = this.LIZ;
            if (!c199994136v.LJII) {
                List<String> list = c199994136v.LJ;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("powerScoreConcernedCollectors");
                }
                if (list.contains(category)) {
                    this.LIZ.LJII = true;
                }
            }
            C199994136v c199994136v2 = this.LIZ;
            if (!c199994136v2.LJI) {
                List<String> list2 = c199994136v2.LIZLLL;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainScoreConcernedCollectors");
                }
                if (list2.contains(category)) {
                    this.LIZ.LJI = true;
                }
            }
        }
    };

    public final void LIZ(C136P c136p) {
        Map<String, C136P> map = this.LJFF;
        String strLIZIZ = c136p.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "collector.category");
        map.put(strLIZIZ, c136p);
        List<String> listLIZJ = c136p.LIZJ();
        if (listLIZJ != null) {
            for (String str : listLIZJ) {
                InterfaceC199996136x interfaceC199996136x = this.LIZJ;
                if (interfaceC199996136x == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventManager");
                }
                interfaceC199996136x.LIZ(str, c136p.LIZJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZIZ(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = "scoreType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            int r0 = r14.hashCode()
            r6 = 807123084(0x301bb88c, float:5.665093E-10)
            r5 = 783454936(0x2eb292d8, float:8.1205875E-11)
            java.lang.String r4 = "main_score"
            java.lang.String r3 = "power_score"
            if (r0 == r5) goto L98
            if (r0 != r6) goto La9
            boolean r0 = r14.equals(r4)
            if (r0 == 0) goto La9
            java.util.List<java.lang.String> r8 = r13.LIZLLL
            if (r8 != 0) goto L26
            java.lang.String r0 = "mainScoreConcernedCollectors"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L26:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.util.Map<java.lang.String, X.136P> r0 = r13.LJFF
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r12 = r0.iterator()
        L37:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r1 = r12.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r10 = r1.getKey()
            java.lang.String r10 = (java.lang.String) r10
            boolean r0 = r8.contains(r10)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r1.getValue()
            X.136P r0 = (X.C136P) r0
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.LIZIZ
            java.lang.String r0 = "collection"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r11 = r0.iterator()
        L66:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r9 = r11.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r10)
            r0 = 95
            r1.append(r0)
            java.lang.Object r0 = r9.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r1 = r9.getValue()
            java.lang.String r0 = "pair.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r7.put(r2, r1)
            goto L66
        L98:
            boolean r0 = r14.equals(r3)
            if (r0 == 0) goto La9
            java.util.List<java.lang.String> r8 = r13.LJ
            if (r8 != 0) goto L26
            java.lang.String r0 = "powerScoreConcernedCollectors"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L26
        La9:
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
            goto L26
        Laf:
            int r0 = r14.hashCode()
            r2 = 0
            java.lang.String r1 = "pythia_score_type"
            if (r0 == r5) goto Lc6
            if (r0 != r6) goto Lc5
            boolean r0 = r14.equals(r4)
            if (r0 == 0) goto Lc5
            r7.put(r1, r4)
            r13.LJI = r2
        Lc5:
            return r7
        Lc6:
            boolean r0 = r14.equals(r3)
            if (r0 == 0) goto Lc5
            r7.put(r1, r3)
            r13.LJII = r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199994136v.LIZIZ(java.lang.String):java.util.Map");
    }
}
