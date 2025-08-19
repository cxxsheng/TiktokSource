package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.125l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197410125l {
    public final List<AnonymousClass1281> LIZ = Collections.synchronizedList(new ArrayList());
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("rtc_config", "mana_config", "supplier_list", "supplier_sdk_type_list", "middleware_module", "middleware_extra", "regular_contain");

    public static boolean LIZJ(JSONArray jSONArray, Function1 function1) {
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i, null);
                if (strOptString != null && ((Boolean) function1.invoke(strOptString)).booleanValue()) {
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.gro4.ab.PreciseMatchHelper", "has", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PreciseMatchUtil", "findFirstMatchString", e);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashSet, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Set] */
    public final boolean LIZ(String abKey, Map env, JSONObject abConfig) {
        final ?? linkedHashSet;
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        if (abConfig.length() == 0) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = abConfig.optJSONArray("regular_contain");
        if (jSONArrayOptJSONArray == null) {
            linkedHashSet = SetsKt__SetsKt.emptySet();
        } else {
            linkedHashSet = new LinkedHashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                linkedHashSet.add(jSONArrayOptJSONArray.get(i));
            }
        }
        Iterator<String> itKeys = abConfig.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            final String next = itKeys.next();
            if (!this.LIZIZ.contains(next)) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? r0 = env.get(next);
                if (r0 == 0) {
                    return false;
                }
                objectRef.element = r0;
                JSONArray jSONArrayOptJSONArray2 = abConfig.optJSONArray(next);
                if (jSONArrayOptJSONArray2 == null) {
                    return false;
                }
                if (StringsKt__StringsJVMKt.equals((String) objectRef.element, "true", true)) {
                    objectRef.element = ProfileManager.VERSION;
                } else if (StringsKt__StringsJVMKt.equals((String) objectRef.element, "false", true)) {
                    objectRef.element = "0";
                }
                if (!LIZJ(jSONArrayOptJSONArray2, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.plugin.xground.ground.ab.PreciseMatchHelper$checkCondition$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                        boolean zAreEqual;
                        String it = str;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (linkedHashSet.contains(next)) {
                            zAreEqual = StringsKt__StringsKt.contains$default((CharSequence) objectRef.element, (CharSequence) it, false, 2, (Object) null);
                        } else {
                            zAreEqual = Intrinsics.areEqual(objectRef.element, it);
                        }
                        return Boolean.valueOf(zAreEqual);
                    }
                })) {
                    return false;
                }
            }
        }
        this.LIZ.add(new AnonymousClass1281(abKey, abConfig));
        return true;
    }

    public final void LIZIZ(final String core, final String sdkType, String roomId) {
        Intrinsics.checkNotNullParameter(core, "core");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        List<AnonymousClass1281> awaitExposures = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(awaitExposures, "awaitExposures");
        for (AnonymousClass1281 anonymousClass1281 : awaitExposures) {
            JSONObject jSONObject = anonymousClass1281.LIZIZ;
            String str = anonymousClass1281.LIZ;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("supplier_list");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("supplier_sdk_type_list");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0 || jSONArrayOptJSONArray.length() == 0 || LIZJ(jSONArrayOptJSONArray, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.plugin.xground.ground.ab.PreciseMatchHelper$checkContainValue$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(String str2) {
                    String e = str2;
                    Intrinsics.checkNotNullParameter(e, "e");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = e.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = core.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return Boolean.valueOf(Intrinsics.areEqual(lowerCase, lowerCase2));
                }
            })) {
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0 || jSONArrayOptJSONArray2.length() == 0 || LIZJ(jSONArrayOptJSONArray2, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.plugin.xground.ground.ab.PreciseMatchHelper$checkContainValue$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(String str2) {
                        String e = str2;
                        Intrinsics.checkNotNullParameter(e, "e");
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = e.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = sdkType.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        return Boolean.valueOf(Intrinsics.areEqual(lowerCase, lowerCase2));
                    }
                })) {
                    ExperimentManager.getExperimentValue(str, String.class, "", false, true);
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("ab_key", str);
                    String strLIZJ = ExperimentManager.LIZJ(str);
                    if (strLIZJ == null) {
                        strLIZJ = null;
                    }
                    pairArr[1] = TuplesKt.to("cg_vid", strLIZJ);
                    pairArr[2] = TuplesKt.to("rtc_room_id", roomId);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_tech_cg_experiment_exposure", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.plugin.xground.ground.ab.PreciseMatchHelper", "com.ss.android.ugc.aweme.plugin.xground.ground.ab.PreciseMatchHelper", "exposureAndReport", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
            }
        }
        this.LIZ.clear();
    }
}
