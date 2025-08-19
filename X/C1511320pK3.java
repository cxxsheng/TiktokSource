package X;

import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import java.util.LinkedHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pK3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511320pK3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String url, String str, String str2, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(url, "url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        linkedHashMap.put("status", str3);
        linkedHashMap.put("url", url);
        linkedHashMap.put("duration", String.valueOf(j));
        if (str != null) {
            linkedHashMap.put("message", str);
        }
        if (str2 == null || str2.length() == 0) {
            LiveLocalLifeUtil.LIZ.getClass();
            str2 = LiveLocalLifeUtil.LJI();
        }
        linkedHashMap.put("gecko_id", str2);
        C1002310c54.LIZJ("live_life_lynx_view_load", MapsKt__MapsKt.toMap(linkedHashMap));
    }
}
