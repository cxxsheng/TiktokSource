package X;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970280bFP {
    public static void LIZ(String reason, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Pair[] pairArr = new Pair[2];
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        pairArr[0] = TuplesKt.to("is_show", String.valueOf(i));
        pairArr[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason);
        C1866710yZG.LJFF("rec_user_im_refactor_check_show", MapsKt__MapsKt.mapOf(pairArr));
    }
}
