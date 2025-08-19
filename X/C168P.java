package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.168P, reason: invalid class name */
/* loaded from: classes38.dex */
public class C168P extends C168T {
    public final C207710169p LJI;

    public JSONObject LJII() {
        C207710169p c207710169p = this.LJI;
        Aweme aweme = c207710169p.d;
        String str = c207710169p.e;
        JSONObject jSONObjectLIZJ = new C1289540jYL().LIZJ();
        Intrinsics.checkNotNull(jSONObjectLIZJ);
        LIZ(aweme, str, new C168Y("show_poi_tag", jSONObjectLIZJ));
        JSONObject jSONObject = this.LJI.c;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectLIZJ.put(next, jSONObject.optString(next));
            }
        }
        return jSONObjectLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    @Override // X.C168T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() throws org.json.JSONException {
        /*
            r16 = this;
            r8 = r16
            X.169p r0 = r8.LJI
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.d
            r7 = 0
            if (r4 == 0) goto L90
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r4.getPoiStruct()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r0.poiJsonStruct
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct r0 = r0.getPoiItemExtStruct()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r6 = r0.getPoiItemAnchorInfo()
            if (r6 == 0) goto L91
            com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag r5 = r6.getSuffix()
        L23:
            org.json.JSONObject r2 = r8.LJII()
            X.169p r0 = r8.LJI
            java.lang.String r1 = r0.e
            X.168Y r0 = new X.168Y
            java.lang.String r3 = ""
            r0.<init>(r3, r2)
            r8.LIZ(r4, r1, r0)
            if (r5 == 0) goto L3f
            int r0 = r5.getType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L3f:
            java.lang.String r0 = "suffix"
            r2.put(r0, r7)
            if (r6 == 0) goto L8e
            java.util.List r7 = r6.getMinorTags()
            if (r7 == 0) goto L8e
            java.lang.String r8 = ","
            r9 = 0
            r11 = 0
            r0 = 177(0xb1, float:2.48E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r13 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r13 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r13
            r14 = 30
            r10 = r9
            r12 = r9
            r15 = r9
            java.lang.String r1 = kotlin.collections.CollectionsKt.joinToString$default(r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L61:
            java.lang.String r0 = "minor_tags"
            r2.put(r0, r1)
            if (r6 == 0) goto L6e
            java.lang.String r1 = r6.getRequestId()
            if (r1 != 0) goto L6f
        L6e:
            r1 = r3
        L6f:
            java.lang.String r0 = "request_id"
            r2.put(r0, r1)
            if (r4 == 0) goto L83
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r4.getPoiStruct()
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.getPoiSubTitle()
            if (r0 == 0) goto L83
            r3 = r0
        L83:
            java.lang.String r0 = "content_type"
            r2.put(r0, r3)
            java.lang.String r0 = "show_poi_tag"
            X.C1002310c54.LIZLLL(r0, r2)
            return
        L8e:
            r1 = r3
            goto L61
        L90:
            r6 = r7
        L91:
            r5 = r7
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C168P.LJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    @Override // X.C168T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C168P.LJ():void");
    }

    public C168P(C207710169p vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LJI = vm;
    }

    @Override // X.C168T
    public final void LJFF(JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        C207710169p c207710169p = this.LJI;
        LIZ(c207710169p.d, c207710169p.e, new C168Y("", obj));
        C1002310c54.LIZLLL("life_anchor_text_type_show_status", obj);
    }

    @Override // X.C168T
    public void LIZJ(InterfaceC207680168l it) {
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = this.LJI.c;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                it.put(next, jSONObject.optString(next));
            }
        }
    }
}
