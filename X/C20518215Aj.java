package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceJX;
import com.ss.android.ugc.aweme.top.right.ITopRightEntranceService;
import com.ss.android.ugc.aweme.top.right.TopRightEntranceServiceDummy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15Aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20518215Aj {
    public static final Map<String, C14U8> LIZ;

    static {
        Class<? extends C20517915Ag> luckyBagEntrance;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        C20518315Ak c20518315Ak = C20518315Ak.LIZIZ;
        linkedHashMap.put("homepage_left_scan", new C14U8(c20518315Ak.LIZIZ(), 32));
        linkedHashMap.put("homepage_camera", new C14U8(c20518315Ak.LIZLLL(), 32));
        linkedHashMap.put("homepage_left_sidebar", new C14U8(C853650XUa.class, 32));
        linkedHashMap.put("homepage_left_sidebar_jx", new C14U8(HomeSideBarEntranceJX.class, 32));
        linkedHashMap.put("", new C14U8(c20518315Ak.LIZ(), 32));
        linkedHashMap.put("homepage_left_login", new C14U8(c20518315Ak.LIZJ(), 90));
        Class<?> searchEntranceClazz = SearchEntranceService.INSTANCE.getSearchEntranceClazz();
        Intrinsics.checkNotNull(searchEntranceClazz, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.homepage.cta.BaseTopCornerEntrance>");
        linkedHashMap.put("homepage_right_search", new C14U8(searchEntranceClazz, 32));
        Class<?> clsLIZJ = FamiliarTabService.INSTANCE.cornerExtensionsService().LIZJ();
        if (clsLIZJ != null) {
            linkedHashMap.put("homepage_left_extension_component", new C14U8(clsLIZJ, 32));
        }
        ITopRightEntranceService iTopRightEntranceServiceLIZ = TopRightEntranceServiceDummy.LIZ();
        if (iTopRightEntranceServiceLIZ != null && (luckyBagEntrance = iTopRightEntranceServiceLIZ.getLuckyBagEntrance()) != null) {
            linkedHashMap.put("homepage_lucky_bag", new C14U8(luckyBagEntrance, 32));
        }
    }

    public static int LIZ(String str) {
        int i;
        float fX3;
        C14U8 c14u8 = (C14U8) ((LinkedHashMap) LIZ).get(str);
        if (c14u8 != null) {
            i = c14u8.LIZIZ;
        } else {
            i = 32;
        }
        float f = i;
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            fX3 = c1fj4.x3();
        } else {
            fX3 = 1.0f;
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f * fX3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
