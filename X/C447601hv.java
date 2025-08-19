package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_search_sug_guess_word")
/* renamed from: X.01hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C447601hv {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!Intrinsics.areEqual(enterFrom, "search_live_product") || ABManager.getInstance().getIntValue(true, "live_search_sug_guess_word", 31744, 0) != 0) {
            return false;
        }
        return true;
    }
}
