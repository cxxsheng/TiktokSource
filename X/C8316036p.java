package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.036p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8316036p {
    public static final C8316036p LIZ = new C8316036p();
    public static final Map<String, List<AbstractC8314036n>> LIZIZ = new LinkedHashMap();
    public static final Map<String, List<AbstractC8318036r>> LIZJ = new LinkedHashMap();

    static {
        List<LogFeatureProviderConfig> list = C794802wp.LIZIZ;
        for (LogFeatureProviderConfig logFeatureProviderConfig : C794802wp.LIZIZ) {
            LogSceneSelectorConfig scene = logFeatureProviderConfig.getScene();
            if (scene != null) {
                Map<String, List<AbstractC8314036n>> map = LIZIZ;
                List<AbstractC8314036n> arrayList = map.get(logFeatureProviderConfig.getLogEvent());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(logFeatureProviderConfig.getLogEvent(), arrayList);
                }
                arrayList.add(new C8317036q(logFeatureProviderConfig, scene));
            }
        }
        LogLogicFeatures.LIZ.getClass();
        ArrayList arrayList2 = new ArrayList();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_LogLogicFeatures = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_LogLogicFeatures(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_LogLogicFeatures, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_LogLogicFeatures.iterator();
        while (it.hasNext()) {
            List<AbstractC8318036r> listLIZ = ((LogLogicFeatures) it.next()).LIZ();
            if (listLIZ != null) {
                arrayList2.addAll(listLIZ);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            AbstractC8318036r abstractC8318036r = (AbstractC8318036r) it2.next();
            Map<String, List<AbstractC8318036r>> map2 = LIZJ;
            List<AbstractC8318036r> arrayList3 = map2.get(abstractC8318036r.LJIIIZ());
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
                map2.put(abstractC8318036r.LJIIIZ(), arrayList3);
            }
            arrayList3.add(abstractC8318036r);
        }
    }

    public final void onEvent(String str, JSONObject jSONObject) {
        String strOptString;
        String string;
        Object objOpt;
        if (str == null) {
            return;
        }
        List<AbstractC8314036n> list = (List) ((LinkedHashMap) LIZIZ).get(str);
        if (list != null) {
            for (AbstractC8314036n abstractC8314036n : list) {
                ArrayList<String> arrayList = abstractC8314036n.b.LIZ;
                Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                if (arrayList.isEmpty()) {
                    arrayList.addAll(abstractC8314036n.e);
                }
                Iterator it = ((LinkedHashMap) abstractC8314036n.d).entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (jSONObject == null || (objOpt = jSONObject.opt((String) entry.getValue())) == null || (string = objOpt.toString()) == null) {
                            string = "";
                        }
                        if (StringsKt__StringsKt.isBlank(string)) {
                            arrayList.clear();
                            break;
                        }
                        arrayList.set(((Number) entry.getKey()).intValue(), string);
                    } else {
                        List<String> list2 = ((C8317036q) abstractC8314036n).f;
                        if (list2 != null && (!list2.isEmpty())) {
                            if (Intrinsics.areEqual(abstractC8314036n.c, "json")) {
                                Iterator<String> it2 = list2.iterator();
                                JSONObject jSONObject2 = jSONObject;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    if (jSONObject2 == null || (strOptString = jSONObject2.optString(it2.next())) == null) {
                                        strOptString = "";
                                    }
                                    if (StringsKt__StringsKt.isBlank(strOptString)) {
                                        break;
                                    }
                                    if (it2.hasNext()) {
                                        try {
                                            jSONObject2 = new JSONObject(strOptString);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.co.app95", "decj", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } else {
                                        abstractC8314036n.a.LIZ(strOptString);
                                        break;
                                    }
                                }
                            }
                        } else {
                            abstractC8314036n.a.LIZ(Boolean.TRUE);
                        }
                    }
                }
            }
        }
        List list3 = (List) ((LinkedHashMap) LIZJ).get(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list3 != null) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                ((AbstractC8318036r) it3.next()).LJIIJ(jCurrentTimeMillis, jSONObject);
            }
        }
    }
}
