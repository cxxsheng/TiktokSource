package X;

import com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray.GrayConfigChecker;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.lottie.LottieConfigChecker;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin.TabBarSkinConfigChecker;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20282214Hp {
    public static final Map<String, C561630Lte> LIZ;

    public static List LIZJ() {
        return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) LIZ).keySet());
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("tab_lottie", new C561630Lte(C807102yo.class, new LottieConfigChecker()));
        linkedHashMap.put("message_reach_config", new C561630Lte(C965040b6x.class, null));
        linkedHashMap.put("gray_mode_config", new C561630Lte(C20281014Hd.class, new GrayConfigChecker()));
        linkedHashMap.put("tabbar_skin_config", new C561630Lte(C20280914Hc.class, new TabBarSkinConfigChecker()));
        linkedHashMap.put("side_bar", new C561630Lte(C2003407mH.class, null));
        linkedHashMap.put("tab_config", new C561630Lte(C2023007pR.class, null));
        linkedHashMap.put("home_state_series_detect", new C561630Lte(C806902ym.class, null));
    }

    public static InterfaceC561440LtL LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C561630Lte c561630Lte = (C561630Lte) ((LinkedHashMap) LIZ).get(key);
        if (c561630Lte != null) {
            return c561630Lte.LIZIZ;
        }
        return null;
    }

    public static Class LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C561630Lte c561630Lte = (C561630Lte) ((LinkedHashMap) LIZ).get(key);
        if (c561630Lte != null) {
            return c561630Lte.LIZ;
        }
        return null;
    }
}
