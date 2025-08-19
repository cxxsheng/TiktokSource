package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0beR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985800beR {
    public static void LIZ(InterfaceC973680bKt interfaceC973680bKt, String str) {
        int tabCount;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(interfaceC973680bKt.getPageType()));
        eventMapBuilderNewBuilder.appendParam("tab_city", NearbyC2CardMobUtils.LJII(interfaceC973680bKt.getPageType()));
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            tabCount = topTabAbility.getTabCount() - topTabAbility.getTabPosition("homepage_groupon");
        } else {
            tabCount = -1;
        }
        eventMapBuilderNewBuilder.appendParam("tab_order", tabCount);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }
}
