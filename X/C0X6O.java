package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.commercialize.utils.AdFeedRankUtils$traceAdRankFragmentPanel$1;
import com.ss.android.ugc.aweme.commercialize.utils.AdRankPanelDeduplicationAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X6O, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X6O {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List currentItemList, List deleteAdAweme) {
        Intrinsics.checkNotNullParameter(currentItemList, "currentItemList");
        Intrinsics.checkNotNullParameter(deleteAdAweme, "deleteAdAweme");
        if (!((Boolean) AdRankPanelDeduplicationAB.LIZ.getValue()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentItemList, 10));
        Iterator it = currentItemList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Aweme) it.next()).getAid());
        }
        HashSet hashSet = new HashSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (hashSet.size() == currentItemList.size()) {
            return null;
        }
        int size = currentItemList.size();
        for (int i = 0; i < size; i++) {
            Aweme aweme = (Aweme) currentItemList.get(i);
            if (!hashSet.remove(aweme.getAid())) {
                ((ArrayList) deleteAdAweme).add(aweme);
            } else {
                arrayList2.add(aweme);
            }
        }
        return arrayList2;
    }

    public static void LIZIZ(String eventName, List list) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(list, "list");
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(eventName, MapsKt__MapsKt.mapOf(TuplesKt.to("status", "panel_deduplication_result"), TuplesKt.to("deduplication_item_count", String.valueOf(list.size())), TuplesKt.to("cur_item_list", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (AdFeedRankUtils$traceAdRankFragmentPanel$1) new Function1<Aweme, CharSequence>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.AdFeedRankUtils$traceAdRankFragmentPanel$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Aweme aweme) {
                    Aweme it = aweme;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String aid = it.getAid();
                    if (aid == null) {
                        return "";
                    }
                    return aid;
                }
            }, 30, null))));
        }
    }
}
