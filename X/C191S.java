package X;

import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.191S, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191S {
    public static final Gson LIZ = GsonProvider.CC.get().getGson();
    public static final RenamedLruCache<String, Boolean> LIZIZ = new RenamedLruCache<>(16);
    public static final RenamedLruCache<String, Boolean> LIZJ = new RenamedLruCache<>(16);
    public static final RenamedLruCache<String, Boolean> LIZLLL = new RenamedLruCache<>(16);
    public static final RenamedLruCache<String, C191X> LJ = new RenamedLruCache<>(16);

    public static boolean LIZ(AwemeRawAd awemeRawAd) {
        String creativeIdStr;
        List<String> lokiComponents;
        if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        RenamedLruCache<String, Boolean> renamedLruCache = LIZLLL;
        if (renamedLruCache.get(creativeIdStr) != null) {
            Boolean bool = renamedLruCache.get(creativeIdStr);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        if (awemeRawAd != null && (lokiComponents = awemeRawAd.getLokiComponents()) != null) {
            Iterator<T> it = lokiComponents.iterator();
            while (it.hasNext()) {
                LokiComponentData lokiComponentData = (LokiComponentData) GsonProtectorUtils.fromJson(LIZ, (String) it.next(), LokiComponentData.class);
                LokiLayoutParams layout = lokiComponentData.getLayout();
                if ((layout != null && layout.getRenderMode() == 2) || Intrinsics.areEqual(lokiComponentData.getScene(), "full_screen_container") || Intrinsics.areEqual(lokiComponentData.getScene(), "reward_ad")) {
                    LIZLLL.put(creativeIdStr, Boolean.TRUE);
                    return true;
                }
            }
        }
        LIZLLL.put(creativeIdStr, Boolean.FALSE);
        return false;
    }

    public static boolean LIZIZ(AwemeRawAd awemeRawAd) {
        String creativeIdStr;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        Set<Map.Entry<String, ComponentData>> setEntrySet;
        if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        RenamedLruCache<String, Boolean> renamedLruCache = LIZJ;
        if (renamedLruCache.get(creativeIdStr) != null) {
            Boolean bool = renamedLruCache.get(creativeIdStr);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        if (awemeRawAd != null && (styleTemplate = awemeRawAd.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (setEntrySet = componentDataMap.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                ComponentData.LayoutInformation layoutInformation = ((ComponentData) ((Map.Entry) it.next()).getValue()).getLayoutInformation();
                if (layoutInformation != null && layoutInformation.getRenderMode() == 2) {
                    LIZJ.put(creativeIdStr, Boolean.TRUE);
                    return true;
                }
            }
        }
        LIZJ.put(creativeIdStr, Boolean.FALSE);
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (!aweme.isAd() || awemeRawAdLIZIZ == null || aweme.isLive() || C21629519e6.LJJJIL(aweme) || awemeRawAdLIZIZ.pricingType == 2 || CommonAdDataBaseUtils.LJJJ(aweme)) {
            return false;
        }
        String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        if (!TextUtils.isEmpty(creativeIdStr)) {
            RenamedLruCache<String, Boolean> renamedLruCache = LIZIZ;
            if (renamedLruCache.get(creativeIdStr) != null) {
                Boolean bool = renamedLruCache.get(creativeIdStr);
                if (bool != null && bool.booleanValue()) {
                    return false;
                }
                return true;
            }
        }
        if (!LIZIZ(awemeRawAdLIZIZ) && !LIZ(awemeRawAdLIZIZ)) {
            RenamedLruCache<String, Boolean> renamedLruCache2 = LIZIZ;
            if (creativeIdStr == null) {
                creativeIdStr = "";
            }
            renamedLruCache2.put(creativeIdStr, Boolean.FALSE);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0218 A[PHI: r0
      0x0218: PHI (r0v21 int) = (r0v25 int), (r0v33 int) binds: [B:108:0x01ec, B:106:0x01e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x010a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C191X LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r28) {
        /*
            Method dump skipped, instructions count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C191S.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):X.191X");
    }

    public static JSONObject LJI(int i, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("show_seconds")) {
            jSONObject.put("show_seconds", JSONObjectProtectorUtils.getInt(jSONObject, "show_seconds") - i);
        }
        if (jSONObject.has("show_button_seconds")) {
            jSONObject.put("show_button_seconds", JSONObjectProtectorUtils.getInt(jSONObject, "show_button_seconds") - i);
        }
        if (jSONObject.has("show_button_color_seconds")) {
            jSONObject.put("show_button_color_seconds", JSONObjectProtectorUtils.getInt(jSONObject, "show_button_color_seconds") - i);
        }
        if (jSONObject.has("com_min_show_seconds")) {
            jSONObject.put("com_min_show_seconds", JSONObjectProtectorUtils.getInt(jSONObject, "com_min_show_seconds") - i);
        }
        if (jSONObject.has("switch_style_seconds")) {
            jSONObject.put("switch_style_seconds", JSONObjectProtectorUtils.getInt(jSONObject, "switch_style_seconds") - i);
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) objOpt;
                LJI(i, jSONObject2);
                jSONObject.put(next, jSONObject2);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJ(X.C191X r6, int r7, X.InterfaceC215114190j r8) {
        /*
            java.lang.String r0 = "originSecondsData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.LIZLLL
            r6 = 0
            if (r0 <= 0) goto L7e
            if (r8 == 0) goto L5a
            java.util.List r0 = r8.getComponents()     // Catch: java.lang.Throwable -> L62
            if (r0 == 0) goto L5a
            java.util.Iterator r5 = r0.iterator()     // Catch: java.lang.Throwable -> L62
        L16:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L62
            if (r0 == 0) goto L5c
            java.lang.Object r4 = r5.next()     // Catch: java.lang.Throwable -> L62
            X.18zP r4 = (X.InterfaceC21506818zP) r4     // Catch: java.lang.Throwable -> L62
            com.bytedance.ies.android.loki_api.model.LokiComponentData r3 = r4.LJIIZILJ()     // Catch: java.lang.Throwable -> L62
            if (r3 == 0) goto L16
            java.lang.String r0 = r3.getBusinessData()     // Catch: java.lang.Throwable -> L62
            if (r0 == 0) goto L16
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = r3.getBusinessData()     // Catch: java.lang.Throwable -> L62
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "Mannor#"
            r1.append(r0)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = r3.getType()     // Catch: java.lang.Throwable -> L62
            r1.append(r0)     // Catch: java.lang.Throwable -> L62
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L62
            LJI(r7, r2)     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L62
            r4.LJIILJJIL(r1)     // Catch: java.lang.Throwable -> L62
            goto L16
        L5a:
            r0 = 0
            goto L5e
        L5c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L62
        L5e:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L62
            goto L75
        L62:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.uti.sho12"
            java.lang.String r2 = "mod3man2ssec2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L75:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L7c
            return r6
        L7c:
            r0 = 1
            return r0
        L7e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C191S.LJ(X.191X, int, X.190j):boolean");
    }

    @JvmStatic
    public static final boolean LIZLLL(C191X originSecondsData, int i, C191Z c191z) {
        Intrinsics.checkNotNullParameter(originSecondsData, "originSecondsData");
        if (originSecondsData.LJFF <= 0 && originSecondsData.LJI <= 0) {
            return false;
        }
        Object objCreateFailure = null;
        if (c191z != null) {
            try {
                List<InterfaceC21510018zv> components = c191z.getComponents();
                if (components != null) {
                    for (InterfaceC21510018zv interfaceC21510018zv : components) {
                        LokiComponentData lokiComponentDataLJIIIZ = interfaceC21510018zv.LJIIIZ();
                        Map<String, Object> hostData = lokiComponentDataLJIIIZ.getHostData();
                        if (hostData != null && hostData.get("valid_show_seconds") != null) {
                            Object obj = hostData.get("valid_show_seconds");
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                            hostData.put("valid_show_seconds", Integer.valueOf((((Number) obj).intValue() - i) + 1));
                        }
                        JSONObject jSONObject = new JSONObject(lokiComponentDataLJIIIZ.getBusinessData());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Loki#");
                        sb.append(lokiComponentDataLJIIIZ.getComponentId());
                        StringBuilderCache.release(sb);
                        LJI(i, jSONObject);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        interfaceC21510018zv.updateData(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, hostData);
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.uti.sho12", "mod3lokssec2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return false;
        }
        return true;
    }
}
