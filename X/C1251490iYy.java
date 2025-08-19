package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251490iYy {
    public static boolean LIZ;

    public static void LIZ(String str, String str2, Map map) {
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", str), TuplesKt.to("message", str2));
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("ad_quick_slide_card_preload", mapHashMapOf);
        }
    }
}
