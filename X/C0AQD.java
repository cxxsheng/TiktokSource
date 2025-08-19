package X;

import com.bytedance.android.live.profit.vote.IGiftVoteResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQD {
    public static final List<C0AQE> LIZ(List<? extends IGiftVoteResult> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IGiftVoteResult iGiftVoteResult : list) {
                Intrinsics.checkNotNullParameter(iGiftVoteResult, "<this>");
                arrayList.add(new C0AQE(iGiftVoteResult.getCount(), iGiftVoteResult.getGiftId(), iGiftVoteResult.getGiftName(), iGiftVoteResult.getText(), iGiftVoteResult.getIcon()));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
