package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondGlobalReportParams;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.container.full.NearbyFullThemeManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989720bkl implements InterfaceC992690bpY {
    public final /* synthetic */ C992410bp6 LIZ;
    public final /* synthetic */ NearbySkylightDiamondPresenterV2 LIZIZ;

    @Override // X.InterfaceC992690bpY
    public final boolean LIZ(AbsElement<?> card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tempo", "lynx"}).contains(card.LJIILL());
    }

    @Override // X.InterfaceC992740bpd
    public final Map<String, ? extends Object> LIZIZ(AbsElement card) {
        String current_location_city;
        Intrinsics.checkNotNullParameter(card, "card");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inject init data for ");
        sb.append(card.LJFF());
        StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C992410bp6 c992410bp6 = this.LIZ;
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = this.LIZIZ;
        NearbyDiamondGlobalReportParams nearbyDiamondGlobalReportParams = c992410bp6.LJIIIIZZ;
        if (nearbyDiamondGlobalReportParams != null) {
            current_location_city = nearbyDiamondGlobalReportParams.getCurrent_location_city();
        } else {
            current_location_city = null;
        }
        linkedHashMap.put("current_location_city", current_location_city);
        linkedHashMap.put("card_type", Integer.valueOf(card.LJI()));
        linkedHashMap.put("nearby_rcvd_dsl", Long.valueOf(nearbySkylightDiamondPresenterV2.LJJIII.LJII.LIZ));
        linkedHashMap.put("element_id", card.LJFF());
        linkedHashMap.put("is_dark_mode", Boolean.valueOf(NearbyFullThemeManager.LIZ()));
        linkedHashMap.put("nearby_request_mode", Integer.valueOf(NearbyFeedStyle.FULL.ordinal()));
        linkedHashMap.put("page_type", Integer.valueOf(C979750bUg.LJI(NearbyPageType.TAB_NEARBY)));
        return linkedHashMap;
    }

    public C989720bkl(C992410bp6 c992410bp6, NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2) {
        this.LIZ = c992410bp6;
        this.LIZIZ = nearbySkylightDiamondPresenterV2;
    }
}
