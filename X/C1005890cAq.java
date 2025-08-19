package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.0cAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005890cAq {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return true;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, fragmentActivity);
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
        if (interfaceC1005800cAh == null || !interfaceC1005800cAh.isUnderRecommendFeed(false) || !abstractC21647719h2LIZ.isCurrentPager("page_feed")) {
            return true;
        }
        return false;
    }
}
