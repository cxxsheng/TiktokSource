package X;

import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.Pair;

/* renamed from: X.0lFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354880lFj {
    public static final boolean LIZ(FeedItemFragmentVM feedItemFragmentVM) {
        boolean zBooleanValue;
        int iIntValue;
        if (feedItemFragmentVM == null) {
            return false;
        }
        Boolean value = feedItemFragmentVM.b.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Pair<Integer, Integer> value2 = feedItemFragmentVM.N5.getValue();
        if (value2 != null) {
            iIntValue = value2.getSecond().intValue();
        } else {
            iIntValue = 0;
        }
        if (zBooleanValue || iIntValue != 0) {
            return false;
        }
        return true;
    }
}
