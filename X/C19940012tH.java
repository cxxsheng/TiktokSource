package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.infra.FeatureFeedAwemeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19940012tH extends C19948612uf {
    public static final C19940012tH b = new C19940012tH();
    public static boolean c = true;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJIIJJI(org.json.JSONObject r10) {
        /*
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r0 = "awemeObj"
            java.lang.Object r2 = r10.opt(r0)
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            r0 = 0
            if (r1 == 0) goto L3b
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
        L12:
            java.lang.String r1 = X.C19950212uv.LIZJ(r10)
            if (r1 != 0) goto L1e
            if (r2 == 0) goto L3a
            java.lang.String r1 = r2.getAid()
        L1e:
            if (r1 == 0) goto L3a
            java.lang.String r0 = "type"
            java.lang.String r4 = r10.optString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r0 = "|"
            java.lang.String[] r5 = new java.lang.String[]{r0}
            r6 = 0
            r8 = 6
            r9 = 0
            r7 = r6
            java.util.List r0 = kotlin.text.StringsKt.split$default(r4, r5, r6, r7, r8, r9)
            LJIIJ(r1, r2, r0, r10, r3)
        L3a:
            return r3
        L3b:
            r2 = r0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19940012tH.LJIIJJI(org.json.JSONObject):org.json.JSONObject");
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureFeedAwemeConfig fTypeFeedAweme;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeFeedAweme = features.getFTypeFeedAweme()) != null && fTypeFeedAweme.getEnable() && c) {
            c = false;
        }
    }

    public final JSONObject LJIIL(JSONObject jSONObject) throws JSONException {
        Aweme aweme;
        JSONArray jSONArrayLJIILJJIL;
        JSONArray jSONArrayLJIILJJIL2;
        JSONArray jSONArrayLJIILJJIL3;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("previous");
        if (jSONObjectOptJSONObject != null && (jSONArrayLJIILJJIL3 = LJIILJJIL("aweme_pre_n_features", jSONObjectOptJSONObject)) != null) {
            jSONObject2.put("previous", jSONArrayLJIILJJIL3);
        }
        Object objOpt = jSONObject.opt("awemeObj");
        if (objOpt instanceof Aweme) {
            aweme = (Aweme) objOpt;
        } else {
            aweme = null;
        }
        String strLIZJ = C19950212uv.LIZJ(jSONObject);
        if (strLIZJ != null || (aweme != null && (strLIZJ = aweme.getAid()) != null)) {
            String strOptString = jSONObject.optString("type");
            Intrinsics.checkNotNull(strOptString);
            jSONObject2.put("info", LJIIJ(strLIZJ, aweme, StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{"|"}, false, 0, 6, (Object) null), jSONObject, null));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("next");
        if (jSONObjectOptJSONObject2 != null && (jSONArrayLJIILJJIL2 = LJIILJJIL("aweme_next_n_features", jSONObjectOptJSONObject2)) != null) {
            jSONObject2.put("next", jSONArrayLJIILJJIL2);
        }
        if ((jSONObject.optJSONArray("awemeIds") != null || jSONObject.optJSONArray("aweme_ids") != null) && (jSONArrayLJIILJJIL = LJIILJJIL("aweme_ids_features", jSONObject)) != null) {
            jSONObject2.put("infos", jSONArrayLJIILJJIL);
        }
        return jSONObject2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (jSONObject != null) {
            jSONObject.length();
        }
        if (jSONObject == null) {
            return null;
        }
        Object objOpt = jSONObject.opt("strategyName");
        if (objOpt == null && (objOpt = jSONObject.opt("strategy_name")) == null) {
            objOpt = "default";
        }
        String string = objOpt.toString();
        try {
            switch (featureName.hashCode()) {
                case -665403774:
                    if (featureName.equals("aweme_pre_n_features")) {
                        return LJIILJJIL(featureName, jSONObject);
                    }
                    break;
                case -594007460:
                    if (featureName.equals("aweme_ids_features")) {
                        return LJIILJJIL(featureName, jSONObject);
                    }
                    break;
                case -2316734:
                    if (featureName.equals("aweme_next_n_features")) {
                        return LJIILJJIL(featureName, jSONObject);
                    }
                    break;
                case 488835942:
                    if (featureName.equals("aweme_n_features")) {
                        return LJIIL(jSONObject);
                    }
                    break;
                case 930315445:
                    if (featureName.equals("aweme_features")) {
                        return LJIIJJI(jSONObject);
                    }
                    break;
            }
            return LJIILIIL(featureName, string, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.fee61.sma14", "gfea", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final JSONArray LJIILJJIL(String str, JSONObject jSONObject) {
        try {
            JSONArray jSONArray = new JSONArray();
            int iHashCode = str.hashCode();
            if (iHashCode != -665403774) {
                if (iHashCode != -594007460) {
                    if (iHashCode == -2316734 && str.equals("aweme_next_n_features")) {
                        String strOptString = jSONObject.optString("type");
                        Intrinsics.checkNotNull(strOptString);
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{"|"}, false, 0, 6, (Object) null);
                        List listLIZ = C19934912sS.LIZ(jSONObject.optInt("n"), jSONObject.optBoolean("excludeCurrent"));
                        if (listLIZ != null) {
                            Iterator it = ((ArrayList) listLIZ).iterator();
                            while (it.hasNext()) {
                                jSONArray.put(LJIIJ((String) it.next(), null, listSplit$default, jSONObject, null));
                            }
                        }
                    }
                } else if (str.equals("aweme_ids_features")) {
                    String strOptString2 = jSONObject.optString("type");
                    Intrinsics.checkNotNull(strOptString2);
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strOptString2, new String[]{"|"}, false, 0, 6, (Object) null);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("awemeIds");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = jSONObject.optJSONArray("aweme_ids");
                    }
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString3 = jSONArrayOptJSONArray.optString(i);
                            Intrinsics.checkNotNull(strOptString3);
                            jSONArray.put(LJIIJ(strOptString3, null, listSplit$default2, jSONObject, null));
                        }
                    }
                }
            } else if (str.equals("aweme_pre_n_features")) {
                String strOptString4 = jSONObject.optString("type");
                Intrinsics.checkNotNull(strOptString4);
                List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) strOptString4, new String[]{"|"}, false, 0, 6, (Object) null);
                Iterator<String> it2 = C19935812sb.LJIIL.LJIIIIZZ.LIZJ(jSONObject.optInt("n"), null, false).iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (next != null) {
                        jSONArray.put(LJIIJ(next, null, listSplit$default3, jSONObject, null));
                    }
                }
            }
            return jSONArray;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.fee61.sma14", "gseq1fea", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureFeedAwemeConfig fTypeFeedAweme;
        List<String> targetList;
        List<String> listSplit$default;
        String string;
        String strRelease;
        String str;
        Aweme awemeLJIIJJI;
        User author;
        String nickname;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        ConcurrentHashMap<String, Object> concurrentHashMapLJIIL;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeFeedAweme = features.getFTypeFeedAweme()) != null && (targetList = fTypeFeedAweme.getTargetList()) != null && fTypeFeedAweme.getEnable() && !targetList.isEmpty()) {
            String strategyName = fTypeFeedAweme.getStrategyName();
            if (strategyName == null) {
                strategyName = "default";
            }
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            boolean zContainSubType = fTypeFeedAweme.containSubType("feed");
            boolean zContainSubType2 = fTypeFeedAweme.containSubType("event");
            boolean zContainSubType3 = fTypeFeedAweme.containSubType("smart");
            String strLIZ = C19940112tI.LIZ(fTypeFeedAweme);
            String reflectSubType = fTypeFeedAweme.getReflectSubType();
            if (reflectSubType != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) reflectSubType, new String[]{"|"}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            C19930912ro.LJI(strategyName);
            int size = targetList.size();
            for (int i = 0; i < size; i++) {
                Object objLIZ = inputData.LIZ(targetList.get(i));
                if (objLIZ != null && (string = objLIZ.toString()) != null) {
                    if (i == 0) {
                        strRelease = "";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('_');
                        sb.append(i);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    AbstractC19939512tC abstractC19939512tCLIZJ = C19939612tD.LIZJ(string);
                    if (abstractC19939512tCLIZJ != null) {
                        if (zContainSubType || zContainSubType2) {
                            for (Map.Entry<String, Object> entry : abstractC19939512tCLIZJ.LIZ.entrySet()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("fw_");
                                sb2.append(entry.getKey());
                                sb2.append(strRelease);
                                mapLIZLLL.put(StringBuilderCache.release(sb2), entry.getValue());
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("fw_display_begin_ms");
                            sb3.append(strRelease);
                            mapLIZLLL.put(StringBuilderCache.release(sb3), Long.valueOf(abstractC19939512tCLIZJ.LJI));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("fw_seq_id");
                            sb4.append(strRelease);
                            String strRelease2 = StringBuilderCache.release(sb4);
                            String str2 = abstractC19939512tCLIZJ.LJ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            mapLIZLLL.put(strRelease2, str2);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("fw_enter_from");
                            sb5.append(strRelease);
                            if (!mapLIZLLL.containsKey(StringBuilderCache.release(sb5)) && (str = abstractC19939512tCLIZJ.LJFF) != null) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("fw_enter_from");
                                sb6.append(strRelease);
                                mapLIZLLL.put(StringBuilderCache.release(sb6), str);
                            }
                        }
                        if (strLIZ != null && (concurrentHashMapLJIIL = abstractC19939512tCLIZJ.LJIIL(fTypeFeedAweme)) != null) {
                            for (Map.Entry<String, Object> entry2 : concurrentHashMapLJIIL.entrySet()) {
                                mapLIZLLL.put("fw_" + entry2.getKey() + strRelease, entry2.getValue());
                            }
                        }
                        if (zContainSubType3 && (concurrentHashMap = abstractC19939512tCLIZJ.LJIIJJI) != null) {
                            for (Map.Entry<String, Object> entry3 : concurrentHashMap.entrySet()) {
                                mapLIZLLL.put("fw_" + entry3.getKey() + strRelease, entry3.getValue());
                            }
                        }
                        if (listSplit$default != null) {
                            for (String str3 : listSplit$default) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("fw_");
                                sb7.append(str3);
                                sb7.append(strRelease);
                                String strRelease3 = StringBuilderCache.release(sb7);
                                Object objLJJII = abstractC19939512tCLIZJ.LJJII(abstractC19939512tCLIZJ.LJIIJJI(), str3);
                                if (objLJJII == null) {
                                    objLJJII = "";
                                }
                                mapLIZLLL.put(strRelease3, objLJJII);
                            }
                        }
                        if (C20011013Bh.LIZ && (awemeLJIIJJI = abstractC19939512tCLIZJ.LJIIJJI()) != null && (author = awemeLJIIJJI.getAuthor()) != null && (nickname = author.getNickname()) != null) {
                            mapLIZLLL.put("fw_nickname" + strRelease, nickname);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094 A[Catch: all -> 0x00ae, TryCatch #0 {all -> 0x00ae, blocks: (B:16:0x0029, B:17:0x002d, B:19:0x0031, B:24:0x003e, B:25:0x0042, B:27:0x0048, B:29:0x004d, B:31:0x0055, B:33:0x005b, B:35:0x0064, B:37:0x0069, B:49:0x008e, B:51:0x0094, B:53:0x009a, B:55:0x009f, B:57:0x00a7, B:40:0x0072, B:42:0x007a, B:44:0x0080, B:46:0x0085), top: B:62:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJIILIIL(java.lang.String r6, java.lang.String r7, org.json.JSONObject r8) {
        /*
            java.lang.String r0 = "awemeObj"
            java.lang.Object r3 = r8.opt(r0)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            r5 = 0
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
        Ld:
            java.lang.String r2 = X.C19950212uv.LIZJ(r8)
            if (r2 != 0) goto L20
            if (r3 == 0) goto L1c
            java.lang.String r2 = r3.getAid()
        L19:
            if (r2 != 0) goto L20
            return r5
        L1c:
            r2 = r5
            goto L19
        L1e:
            r3 = r5
            goto Ld
        L20:
            java.lang.String r0 = "type"
            java.lang.String r1 = r8.optString(r0)
            if (r1 != 0) goto L29
            return r5
        L29:
            int r0 = r1.hashCode()     // Catch: java.lang.Throwable -> Lae
            switch(r0) {
                case 3138974: goto L85;
                case 94756405: goto L72;
                case 96891546: goto L69;
                case 109549001: goto L4d;
                case 1085265597: goto L31;
                default: goto L30;
            }     // Catch: java.lang.Throwable -> Lae
        L30:
            return r5
        L31:
            java.lang.String r0 = "reflect"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lba
            if (r3 != 0) goto L3c
            goto L3e
        L3c:
            r1 = r3
            goto L42
        L3e:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C19948912ui.LIZ(r2)     // Catch: java.lang.Throwable -> Lae
        L42:
            X.12tC r0 = X.C19939612tD.LIZIZ(r3, r2)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L4c
            java.lang.Object r5 = r0.LJJII(r1, r6)     // Catch: java.lang.Throwable -> Lae
        L4c:
            return r5
        L4d:
            java.lang.String r0 = "smart"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lba
            X.12tC r1 = X.C19939612tD.LIZIZ(r3, r2)     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto Lba
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)     // Catch: java.lang.Throwable -> Lae
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r1.LJIIJJI     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L68
            java.lang.Object r5 = r0.get(r6)     // Catch: java.lang.Throwable -> Lae
        L68:
            return r5
        L69:
            java.lang.String r0 = "event"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto L8e
            return r5
        L72:
            java.lang.String r0 = "cloud"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lba
            X.12tC r0 = X.C19939612tD.LIZIZ(r3, r2)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r0.LJIJJLI(r6, r7)     // Catch: java.lang.Throwable -> Lae
            return r0
        L85:
            java.lang.String r0 = "feed"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto L8e
            return r5
        L8e:
            X.12tC r1 = X.C19939612tD.LIZIZ(r3, r2)     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto Lba
            boolean r0 = r1.LJ(r6)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r1.LIZLLL(r6)     // Catch: java.lang.Throwable -> Lae
            return r0
        L9f:
            java.lang.String r0 = "display_begin_ms"
            boolean r0 = android.text.TextUtils.equals(r0, r6)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lba
            long r0 = r1.LJI     // Catch: java.lang.Throwable -> Lae
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lae
            return r0
        Lae:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ml.fea.pro16.fee61.sma14"
            java.lang.String r2 = "gawonefea"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lba:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19940012tH.LJIILIIL(java.lang.String, java.lang.String, org.json.JSONObject):java.lang.Object");
    }

    public static JSONObject LJIIJ(String str, Aweme aweme, List list, JSONObject jSONObject, JSONObject jSONObject2) {
        Aweme awemeLJIIJJI;
        User author;
        String nickname;
        boolean z;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        ConcurrentHashMap<String, Object> concurrentHashMapLJIILJJIL;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        try {
            jSONObject2.put("awemeId", str);
            AbstractC19939512tC abstractC19939512tCLIZIZ = C19939612tD.LIZIZ(aweme, str);
            if (abstractC19939512tCLIZIZ != null) {
                boolean zContains = list.contains("feed");
                boolean zContains2 = list.contains("event");
                boolean zContains3 = list.contains("smart");
                if (zContains || zContains2) {
                    for (Map.Entry<String, Object> entry : abstractC19939512tCLIZIZ.LIZ.entrySet()) {
                        jSONObject2.putOpt(entry.getKey(), entry.getValue());
                    }
                    jSONObject2.put("display_begin_ms", abstractC19939512tCLIZIZ.LJI);
                    String str2 = abstractC19939512tCLIZIZ.LJ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject2.putOpt("seq_id", str2);
                }
                if (C19940112tI.LIZIZ(list) != null && (concurrentHashMapLJIILJJIL = abstractC19939512tCLIZIZ.LJIILJJIL(jSONObject)) != null) {
                    for (Map.Entry<String, Object> entry2 : concurrentHashMapLJIILJJIL.entrySet()) {
                        jSONObject2.putOpt(entry2.getKey(), entry2.getValue());
                    }
                }
                if (zContains3 && (concurrentHashMap = abstractC19939512tCLIZIZ.LJIIJJI) != null) {
                    for (Map.Entry<String, Object> entry3 : concurrentHashMap.entrySet()) {
                        jSONObject2.putOpt(entry3.getKey(), entry3.getValue());
                    }
                }
                if (list.contains("reflect")) {
                    if (aweme == null) {
                        aweme = C19948912ui.LIZ(str);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reflect");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("sub_type");
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            for (String str3 : StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{"|"}, false, 0, 6, (Object) null)) {
                                Object objLJJII = abstractC19939512tCLIZIZ.LJJII(aweme, str3);
                                if (objLJJII != null) {
                                    jSONObject2.putOpt(str3, objLJJII);
                                }
                            }
                        }
                    }
                }
                if (C20011013Bh.LIZ && (awemeLJIIJJI = abstractC19939512tCLIZIZ.LJIIJJI()) != null && (author = awemeLJIIJJI.getAuthor()) != null && (nickname = author.getNickname()) != null) {
                    jSONObject2.putOpt("nickname", nickname);
                    return jSONObject2;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.fee61.sma14", "gawfea1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject2;
    }
}
