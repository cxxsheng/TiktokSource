package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.03UU, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UU {
    public static final /* synthetic */ C03UU LIZ = new C03UU();
    public static final Map<String, Class<IBottomBarProvider>> LIZIZ;

    static {
        ServiceManager.get();
        Set<IBottomBarProvider> setCom_ss_android_ugc_aweme_feed_bottombar_provider_IBottomBarProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_bottombar_provider_IBottomBarProvider(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_feed_bottombar_provider_IBottomBarProvider, "ServiceManager.get().getServices(T::class.java)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_feed_bottombar_provider_IBottomBarProvider, 10)), 16));
        for (IBottomBarProvider iBottomBarProvider : setCom_ss_android_ugc_aweme_feed_bottombar_provider_IBottomBarProvider) {
            Pair pair = TuplesKt.to(iBottomBarProvider.LJIJJLI(), iBottomBarProvider.getClass());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LIZIZ = linkedHashMap;
    }

    public static InterfaceC1701670uH4 LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr == null || !c1025120cfr.isAdded() || c1025120cfr.getActivity() == null) {
            return null;
        }
        return (InterfaceC1701670uH4) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC1701670uH4.class);
    }
}
