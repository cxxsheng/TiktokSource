package X;

import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxNativeModule;
import com.lynx.jsbridge.LynxModule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914810zoq {
    public static final Map<String, Pair<Class<? extends LynxModule>, Object>> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Dito", new Pair(DitoLynxNativeModule.class, null));
        return linkedHashMap;
    }

    public static final Map<String, Object> LIZJ(BaseDitoView<?> baseDitoView) {
        String pageId;
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("dito_node_tag", baseDitoView.LJJIZ());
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
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static final void LIZ(BaseDitoView<?> baseDitoView, LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        Map<String, Object> mapLIZJ = LIZJ(baseDitoView);
        Map<String, Object> customGlobalProps = lynxLoadConfig.getCustomGlobalProps();
        if (customGlobalProps != null) {
            customGlobalProps.putAll(mapLIZJ);
        } else {
            lynxLoadConfig.setCustomGlobalProps(mapLIZJ);
        }
    }
}
