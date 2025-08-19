package X;

import Y.AComparatorS78S0000000_25;
import com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager;
import com.ss.android.ugc.aweme.closefriends.colorring.MomentColorRingStatusManager;
import com.ss.android.ugc.aweme.closefriends.colorring.StoryColorRingStatusManager;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentStoryMixExp;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788940wXp {
    public static final /* synthetic */ int LIZ = 0;

    public static BaseColorRingStatusManager LIZIZ() {
        if (((Boolean) MomentStoryMixExp.LIZ.getValue()).booleanValue()) {
            return StoryColorRingStatusManager.LJ;
        }
        return MomentColorRingStatusManager.LJII;
    }

    public static List LIZ(List items, List drafts, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        if (z) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(drafts);
            arrayList.addAll(items);
            return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(41));
        }
        return items;
    }
}
