package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900010ZCi {
    public static final int LIZ(FragmentActivity fragmentActivity, String str) {
        List<TabFeedModel> listM9;
        if (fragmentActivity != null && (listM9 = C1163990gHq.LIZ(fragmentActivity).m9()) != null) {
            int i = 0;
            for (Object obj : listM9) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((TabFeedModel) obj).tabType, str)) {
                    return i;
                }
                i = i2;
            }
        }
        return 0;
    }
}
