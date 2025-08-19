package com.bytedance.android.ecom.bcm.track.impl.search;

import X.AbstractC2303671Eza;
import X.C2303641EzX;
import X.C2303661EzZ;
import X.C594310NCo;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class SearchTracker extends AbstractC2303671Eza {
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;
    public static final List<String> LJ;
    public final String LIZ = "EcomBcmTracker_SearchTracker";

    static {
        new Object() { // from class: X.0NCL
        };
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1128.b00907.", "a1128.b87438."});
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b7365.", "a1128.b0438."});
        LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b0715.", "a1.b513901.", "a1128.b83869.", "a1128.b3295.", "a1128.b7947.", "a1128.b45237."});
        LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b7365.c041356.", "a1.b7365.c84932."});
    }

    public static String LJI(C2303641EzX c2303641EzX) {
        C594310NCo c594310NCo = C594310NCo.LIZ;
        String[] strArr = {c2303641EzX.LIZ.optString("enter_from_merge"), c2303641EzX.LIZ.optString("carrier_source")};
        c594310NCo.getClass();
        int i = 0;
        do {
            String str = strArr[i];
            if (str == null || str.length() == 0) {
                i++;
            } else {
                return str;
            }
        } while (i < 2);
        return null;
    }

    public static List LJFF(BcmRawChain bcmRawChain) {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (BcmRawChain.Item item : bcmRawChain.getList()) {
            i++;
            for (String str : LIZIZ) {
                String btm = item.getBtm();
                if (btm != null && StringsKt__StringsJVMKt.startsWith$default(btm, str, false, 2, null)) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        return arrayList;
    }

    public static boolean LJII(C2303641EzX c2303641EzX, JSONObject jSONObject, C2303661EzZ c2303661EzZ) {
        String strOptString = c2303641EzX.LIZ.optString("live_tracker_params");
        if (strOptString == null || strOptString.length() == 0) {
            return false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            if (jSONObject2.opt("search_params") != null) {
                C2303641EzX c2303641EzX2 = new C2303641EzX(jSONObject2, new JSONObject());
                LJIIIIZZ(c2303641EzX2, jSONObject, c2303661EzZ);
                c2303641EzX.LIZIZ(c2303641EzX2.LIZ(), "live_tracker_params");
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.sea.SearchTracker", "replaceLiveTrackerParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(org.json.JSONObject r11, org.json.JSONObject r12, X.C2303661EzZ r13) throws org.json.JSONException {
        /*
            boolean r0 = r13.LIZ
            if (r0 == 0) goto L67
            X.1Ez6 r0 = com.bytedance.android.ecom.bcm.track.impl.setting.Setting.LIZ
            X.1EzP r0 = r0.LJIILJJIL()
            int r1 = r0.LJI()
            r0 = 1
            if (r1 != r0) goto L67
            com.bytedance.android.bcm.api.model.BcmRawChain r0 = r13.LIZIZ
            if (r0 == 0) goto L26
            java.util.List r0 = r0.getList()
            if (r0 == 0) goto L26
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            com.bytedance.android.bcm.api.model.BcmRawChain$Item r0 = (com.bytedance.android.bcm.api.model.BcmRawChain.Item) r0
            if (r0 == 0) goto L26
            r0.getBtm()
        L26:
            r2 = 0
            if (r11 == 0) goto Lc7
            int r0 = r11.length()
            if (r0 == 0) goto Lc7
            r1 = 0
        L30:
            boolean r0 = r13.LIZJ
            if (r1 == 0) goto L6f
            if (r0 == 0) goto L6a
            r5 = 4201(0x1069, float:5.887E-42)
            java.lang.String r6 = "all_null"
        L3a:
            r7 = 0
        L3b:
            if (r5 <= 0) goto L65
            com.bytedance.android.bcm.api.model.BcmRawChain r0 = r13.LIZIZ
            if (r0 == 0) goto L68
            org.json.JSONObject r0 = r0.toJSON()
        L45:
            java.lang.String r8 = java.lang.String.valueOf(r0)
            java.lang.String r9 = r13.LJ
            X.02ZI r0 = X.C02ZI.LIZ
            r0.getClass()
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            X.C02ZI.LIZ(r11, r10)
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            X.C02ZI.LIZ(r12, r11)
            com.bytedance.android.btm.api.model.PageFinder r12 = r13.LIZLLL
            X.C2302781Ey9.LIZ(r5, r6, r7, r8, r9, r10, r11, r12)
        L65:
            r13.LIZ = r2
        L67:
            return
        L68:
            r0 = 0
            goto L45
        L6a:
            r5 = 4203(0x106b, float:5.89E-42)
            java.lang.String r6 = "origin_null"
            goto L3a
        L6f:
            if (r0 == 0) goto L76
            r5 = 4202(0x106a, float:5.888E-42)
            java.lang.String r6 = "bcm_null"
            goto L3a
        L76:
            X.1Ez6 r0 = com.bytedance.android.ecom.bcm.track.impl.setting.Setting.LIZ
            X.1EzP r0 = r0.LJIILJJIL()
            java.util.List r4 = r0.LIZJ()
            int r5 = r4.size()
            r3 = 0
        L85:
            if (r3 >= r5) goto L65
            if (r11 != 0) goto L8c
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L8c:
            java.lang.Object r0 = r4.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r11.opt(r0)
            java.lang.Object r0 = r4.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r12.opt(r0)
            if (r1 != 0) goto Lae
            if (r0 == 0) goto Lc4
            r7 = 3
        La5:
            int r5 = r3 + 4205
            java.lang.Object r6 = r4.get(r3)
            java.lang.String r6 = (java.lang.String) r6
            goto L3b
        Lae:
            if (r0 != 0) goto Lb2
            r7 = 2
            goto La5
        Lb2:
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = r0.toString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lc4
            r7 = 1
            goto La5
        Lc4:
            int r3 = r3 + 1
            goto L85
        Lc7:
            r1 = 1
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.search.SearchTracker.LJ(org.json.JSONObject, org.json.JSONObject, X.1EzZ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(X.C2303641EzX r8, org.json.JSONObject r9, X.C2303661EzZ r10) {
        /*
            java.lang.String r4 = "1"
            java.lang.String r3 = "replaceSearchParams"
            java.lang.String r2 = "c.b.a.eco.bc.tr.im.sea.SearchTracker"
            java.lang.String r1 = "search_params"
            org.json.JSONObject r0 = r8.LIZ     // Catch: java.lang.Exception -> L9f
            java.lang.Object r5 = r0.opt(r1)     // Catch: java.lang.Exception -> L9f
            r1 = 1
            r7 = 0
            if (r5 == 0) goto L45
            boolean r0 = r5 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L29
            org.json.JSONObject r5 = (org.json.JSONObject) r5     // Catch: java.lang.Exception -> L9f
        L18:
            java.lang.String r6 = "is_ad"
            if (r5 == 0) goto L22
            boolean r0 = r5.optBoolean(r6)     // Catch: java.lang.Exception -> L9f
            if (r0 == r1) goto L9e
        L22:
            boolean r0 = r9.optBoolean(r6)     // Catch: java.lang.Exception -> L9f
            if (r0 == r1) goto L9e
            goto L47
        L29:
            boolean r0 = r5 instanceof java.lang.String     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L45
            r0 = r5
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> L9f
            int r0 = r0.length()     // Catch: java.lang.Exception -> L9f
            if (r0 != 0) goto L3c
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9f
            r5.<init>()     // Catch: java.lang.Exception -> L9f
            goto L18
        L3c:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9f
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L9f
            r0.<init>(r5)     // Catch: java.lang.Exception -> L9f
            r5 = r0
            goto L18
        L45:
            r5 = r7
            goto L18
        L47:
            if (r5 == 0) goto L4d
            java.lang.String r7 = r5.optString(r6)     // Catch: java.lang.Exception -> L9f
        L4d:
            java.lang.String r1 = "true"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)     // Catch: java.lang.Exception -> L9f
            if (r0 != 0) goto L9e
            java.lang.String r0 = r9.optString(r6)     // Catch: java.lang.Exception -> L9f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)     // Catch: java.lang.Exception -> L9f
            if (r0 != 0) goto L9e
            java.lang.String r1 = "log_extra"
            if (r5 == 0) goto L6f
            java.lang.String r0 = r5.optString(r1)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L6f
            int r0 = r0.length()     // Catch: java.lang.Exception -> L9f
            if (r0 != 0) goto L9e
        L6f:
            java.lang.String r0 = r9.optString(r1)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L7b
            int r0 = r0.length()     // Catch: java.lang.Exception -> L9f
            if (r0 != 0) goto L9e
        L7b:
            LJ(r5, r9, r10)     // Catch: java.lang.Throwable -> L84
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L84
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L84
            goto L91
        L84:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Exception -> L9f
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)     // Catch: java.lang.Exception -> L9f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Exception -> L9f
        L91:
            java.lang.String r0 = "search_params_backup"
            r8.LIZIZ(r9, r0)     // Catch: java.lang.Exception -> L9f
            java.lang.String r1 = "search_params_type"
            java.lang.String r0 = "origin"
            r8.LIZIZ(r0, r1)     // Catch: java.lang.Exception -> L9f
            return
        L9e:
            return
        L9f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.search.SearchTracker.LJIIIIZZ(X.1EzX, org.json.JSONObject, X.1EzZ):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d2 A[EDGE_INSN: B:125:0x02d1->B:126:0x02d2 BREAK  A[LOOP:7: B:121:0x02bc->B:354:?], PHI: r1
      0x02d2: PHI (r1v36 com.bytedance.android.bcm.api.model.BcmRawChain$Item) = 
      (r1v35 com.bytedance.android.bcm.api.model.BcmRawChain$Item)
      (r1v37 com.bytedance.android.bcm.api.model.BcmRawChain$Item)
     binds: [B:174:0x03ae, B:125:0x02d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05b8  */
    @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.btm.api.model.IBtmModel r23, X.C2303641EzX r24, com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.search.SearchTracker.LIZ(com.bytedance.android.btm.api.model.IBtmModel, X.1EzX, com.bytedance.android.ecom.bcm.track.api.const.AppendScene):void");
    }
}
