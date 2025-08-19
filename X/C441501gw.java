package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C441501gw {
    public static void LIZ(String cardType, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Pair[] pairArr = new Pair[3];
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[0] = TuplesKt.to("is_success", str2);
        pairArr[1] = TuplesKt.to("card_type", cardType);
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("msg", str);
        C1002310c54.LIZJ("groupon_client_ai_feed_preload", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
