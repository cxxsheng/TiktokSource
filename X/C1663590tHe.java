package X;

import com.bytedance.android.horizon.adapter.HorizonProviderConfig;
import com.bytedance.android.horizon.adapter.IHorizonProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExt;
import com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExtKt;
import com.ss.android.ugc.aweme.horizon.holder.FeedHorizonPresenterHolderExt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663590tHe {
    public static final void LIZ(HorizonProviderConfig horizonProviderConfig) {
        Intrinsics.checkNotNullParameter(horizonProviderConfig, "<this>");
        Set<FeedHorizonHolderExt> services = ServiceManager.get().getServices(FeedHorizonHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (FeedHorizonHolderExt feedHorizonHolderExt : services) {
            String id = feedHorizonHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonHolderExt);
            arrayList.add(TuplesKt.to(id, FeedHorizonHolderExtKt.convert(feedHorizonHolderExt)));
        }
        Set<FeedHorizonPresenterHolderExt> services2 = ServiceManager.get().getServices(FeedHorizonPresenterHolderExt.class, true);
        Intrinsics.checkNotNullExpressionValue(services2, "getServices(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
        for (FeedHorizonPresenterHolderExt feedHorizonPresenterHolderExt : services2) {
            String id2 = feedHorizonPresenterHolderExt.getId();
            Intrinsics.checkNotNull(feedHorizonPresenterHolderExt);
            arrayList2.add(TuplesKt.to(id2, FeedHorizonHolderExtKt.convert(feedHorizonPresenterHolderExt)));
        }
        arrayList.addAll(arrayList2);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02CT
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                }
            });
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            horizonProviderConfig.registerHolder((IHorizonProvider) ((Pair) it.next()).getSecond());
        }
    }
}
