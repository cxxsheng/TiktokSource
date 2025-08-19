package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05J3, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05J3 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown urgeCommitType: ");
                    sb.append(i);
                    C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                    return "unknown";
                }
                return "setting";
            }
            return "actionbar";
        }
        return "notice";
    }

    public static void LIZIZ(int i, String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1866710yZG.LJFF("urge_reply_guide_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", LIZ(i)), TuplesKt.to("action_type", actionType)));
    }
}
