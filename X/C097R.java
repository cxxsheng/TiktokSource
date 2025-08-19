package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.privacy.story.data.StoryDataLoader$loadData$2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.097R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C097R {
    public static void LIZ(Collection elements, List desList, List... lists) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(desList, "desList");
        Intrinsics.checkNotNullParameter(lists, "lists");
        for (List list : lists) {
            list.removeAll(elements);
        }
        desList.addAll(0, elements);
    }

    public static Object LIZIZ(C097R c097r, List list, List list2, boolean z, Function0 function0, Continuation continuation) {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new StoryDataLoader$loadData$2(c097r, list2, function0, new ArrayList(), new LinkedHashMap(), list, listEmptyList, z, null), continuation);
    }
}
