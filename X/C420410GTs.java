package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONArray;

/* renamed from: X.0GTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420410GTs {
    public static final List<String> LIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listDistinct) {
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0058 A[PHI: r6
      0x0058: PHI (r6v1 java.util.List<java.lang.String>) = (r6v0 java.util.List<java.lang.String>), (r6v5 java.util.List<java.lang.String>) binds: [B:27:0x0055, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.ugc.aweme.creative.EditInsertPropParam LIZIZ(java.lang.String r7) {
        /*
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Ld
            r1.<init>(r7)     // Catch: java.lang.Throwable -> Ld
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Ld
            goto L20
        Ld:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.aic.ut.AIExtKt"
            java.lang.String r0 = "toEditInsertPropParam"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L20:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L27
            r1 = r5
        L27:
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            if (r1 == 0) goto L53
            java.lang.String r0 = "edit_effect_list"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            if (r0 == 0) goto L54
            java.util.List r6 = LIZ(r0)
        L37:
            java.lang.String r0 = "edit_template_list"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            if (r0 == 0) goto L58
            java.util.List r7 = LIZ(r0)
        L43:
            if (r7 == 0) goto L4b
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L5a
        L4b:
            if (r6 == 0) goto L53
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L5a
        L53:
            return r5
        L54:
            r6 = r5
            if (r1 == 0) goto L58
            goto L37
        L58:
            r7 = r5
            goto L43
        L5a:
            boolean r4 = com.ss.android.ugc.aweme.experiment.EnableMultiEffectFollowShootConfig.LIZ()
            boolean r3 = com.ss.android.ugc.aweme.experiment.EnableMultiEffectFollowShootConfig.LIZ()
            if (r7 != 0) goto L69
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L69:
            if (r6 != 0) goto L70
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L70:
            com.ss.ugc.aweme.creative.EditInsertPropParam r1 = new com.ss.ugc.aweme.creative.EditInsertPropParam
            java.lang.String r2 = ""
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C420410GTs.LIZIZ(java.lang.String):com.ss.ugc.aweme.creative.EditInsertPropParam");
    }
}
