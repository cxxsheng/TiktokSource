package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231620i2v {
    public static final Map<String, String> LIZ(C1231630i2w param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("interest_label", param.LIZLLL);
        if (param.LJFF) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("is_multi_label", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}
