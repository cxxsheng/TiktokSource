package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.lynx.jsbridge.LynxModule;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909630zgU {
    public static final Map<String, Pair<Class<? extends LynxModule>, Object>> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Dito", new Pair(DitoLynxNativeModule.class, null));
        return linkedHashMap;
    }

    public static final Map<String, Object> LIZJ(BaseDitoView<?> baseDitoView) {
        int i;
        String pageId;
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("dito_node_tag", baseDitoView.LJJIJIIJI());
        DitoPageInfo ditoPageInfo = baseDitoView.getDitoViewModel().f;
        String id = null;
        if (ditoPageInfo != null) {
            id = ditoPageInfo.getId();
        }
        String str = "";
        if (id == null) {
            id = "";
        }
        pairArr[1] = TuplesKt.to("dito_page_entity_id", id);
        DitoPageInfo ditoPageInfo2 = baseDitoView.getDitoViewModel().f;
        if (ditoPageInfo2 != null && (pageId = ditoPageInfo2.getPageId()) != null) {
            str = pageId;
        }
        pairArr[2] = TuplesKt.to("dito_page_id", str);
        pairArr[3] = TuplesKt.to("dito_page_key", baseDitoView.getDitoViewModel().e);
        BaseDitoModel model = baseDitoView.getModel();
        if (model != null) {
            i = model.LIZJ;
        } else {
            i = -1;
        }
        pairArr[4] = TuplesKt.to("estimated_first_screen_distance_from_screen_top", Integer.valueOf(i));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static final Boolean LIZLLL(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        boolean zAreEqual = true;
        if (obj instanceof String) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = ((String) obj).toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, "true")) {
                zAreEqual = Intrinsics.areEqual(lowerCase, ProfileManager.VERSION);
            }
            return Boolean.valueOf(zAreEqual);
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(Intrinsics.areEqual(obj, (Object) 1));
        }
        return null;
    }

    public static final void LIZ(BaseDitoView<?> baseDitoView, LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        Map<String, Object> mapLIZJ = LIZJ(baseDitoView);
        Map<String, Object> customGlobalProps = lynxLoadConfig.getCustomGlobalProps();
        if (customGlobalProps != null) {
            customGlobalProps.putAll(mapLIZJ);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        lynxLoadConfig.setCustomGlobalProps(mapLIZJ);
    }

    public static final Map<String, Object> LJ(C1907990zdq c1907990zdq, boolean z) {
        Intrinsics.checkNotNullParameter(c1907990zdq, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("contentOffset", Integer.valueOf(C1906080zal.LIZIZ(Integer.valueOf(c1907990zdq.LIZLLL)) + C1906080zal.LIZIZ(Integer.valueOf(c1907990zdq.LJII))));
        linkedHashMap.put("fixedTotalScrollY", Integer.valueOf(C1906080zal.LIZIZ(Integer.valueOf(c1907990zdq.LIZLLL))));
        if (z) {
            linkedHashMap.put("ditoBodyScrollDy", Integer.valueOf(C1906080zal.LIZIZ(Integer.valueOf(c1907990zdq.LIZIZ))));
        }
        return linkedHashMap;
    }
}
