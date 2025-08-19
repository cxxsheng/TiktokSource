package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.18xN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21494218xN extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.sendAdLog";
    }

    public final List<String> LIZLLL(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (jSONArray.get(i) instanceof String) {
                Object obj = jSONArray.get(i);
                if (obj != null) {
                    arrayList.add(obj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(org.json.JSONObject r26) {
        /*
            r25 = this;
            java.lang.String r0 = "params"
            r3 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r4 = "label"
            java.lang.String r9 = r3.optString(r4)
            if (r9 == 0) goto Ld4
            int r0 = r9.length()
            if (r0 == 0) goto Ld4
            java.lang.String r1 = "tag"
            java.lang.String r8 = r3.optString(r1)
            java.lang.String r0 = "category"
            java.lang.String r13 = r3.optString(r0)
            java.lang.String r0 = "extParam"
            org.json.JSONObject r15 = r3.optJSONObject(r0)
            java.lang.String r0 = "refer"
            java.lang.String r14 = r3.optString(r0)
            r2 = r25
            com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory r5 = r2.LIZ
            r7 = 0
            if (r5 != 0) goto L60
            r0 = r7
        L35:
            r6 = r7
        L36:
            r5 = r7
        L37:
            java.lang.String r10 = java.lang.String.valueOf(r5)
            if (r0 != 0) goto L5d
            r11 = r7
        L3e:
            if (r6 != 0) goto L58
            r0 = r7
        L41:
            java.lang.String r12 = java.lang.String.valueOf(r0)
            com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory r5 = r2.LIZ
            if (r5 == 0) goto L51
            java.lang.Class<X.0qlx> r0 = X.InterfaceC1567060qlx.class
            java.lang.Object r7 = r5.LIZIZ(r0)
            X.0qlx r7 = (X.InterfaceC1567060qlx) r7
        L51:
            int r0 = r10.length()
            if (r0 != 0) goto L73
            return
        L58:
            java.lang.Long r0 = r6.getGroupId()
            goto L41
        L5d:
            java.lang.String r11 = r0.LJ
            goto L3e
        L60:
            java.lang.Class<X.18zF> r0 = X.C21505818zF.class
            java.lang.Object r0 = r5.LIZIZ(r0)
            X.18zF r0 = (X.C21505818zF) r0
            if (r0 == 0) goto L35
            com.ss.android.mannor_data.model.AdData r6 = r0.LIZIZ
            if (r6 == 0) goto L36
            java.lang.Long r5 = r6.getCreativeId()
            goto L37
        L73:
            if (r11 == 0) goto Ld3
            int r0 = r11.length()
            if (r0 == 0) goto Ld3
            if (r7 == 0) goto Lac
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r4)
            r7.onAdEvent(r8, r9, r10, r11, r12, r13, r14, r15)
        L86:
            java.lang.String r0 = "track_url_list"
            org.json.JSONArray r1 = r3.optJSONArray(r0)
            java.lang.String r0 = "track_label"
            java.lang.String r8 = r3.optString(r0)
            if (r1 == 0) goto Lab
            java.lang.String r0 = "trackLabel"
            if (r7 == 0) goto Lc2
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            java.util.List r9 = r2.LIZLLL(r1)
            java.lang.Long r10 = kotlin.text.StringsKt.toLongOrNull(r10)
            X.18xO r12 = new X.18xO
            r12.<init>()
            r7.LIZ(r8, r9, r10, r11, r12)
        Lab:
            return
        Lac:
            r23 = 0
            r16 = r9
            r17 = r8
            r18 = r13
            r19 = r14
            r20 = r10
            r21 = r11
            r22 = r12
            r24 = r15
            X.C21502618yj.LIZ(r16, r17, r18, r19, r20, r21, r22, r23, r24)
            goto L86
        Lc2:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            java.util.List r9 = r2.LIZLLL(r1)
            java.lang.Long r10 = kotlin.text.StringsKt.toLongOrNull(r10)
            r12 = 0
            r13 = r12
            X.C21502618yj.LIZJ(r8, r9, r10, r11, r12, r13)
            return
        Ld3:
            return
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21494218xN.LIZJ(org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d5  */
    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC21510018zv r36, org.json.JSONObject r37, X.InterfaceC1565110qio r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21494218xN.LIZIZ(X.18zv, org.json.JSONObject, X.0qio):void");
    }
}
