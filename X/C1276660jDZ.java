package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276660jDZ extends AbstractC1268480j0N implements InterfaceC1276680jDb {
    public final String a = "FeedScenario";

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return this.a;
    }

    @Override // X.InterfaceC1276680jDb
    public final void LJIILL() {
        LJJJIL().LJ("on_feed_load_more_end", null);
        onEvent(this.a, 0, "onLoadMoreEnd", null);
    }

    @Override // X.InterfaceC1276680jDb
    public final void LJIIJ(int i) {
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("load_more_type", Integer.valueOf(i)));
        LJJJIL().LJ("on_feed_load_more", mapMapOf);
        onEvent(this.a, 0, "onLoadMore", mapMapOf);
    }

    @Override // X.InterfaceC1276680jDb
    public final void LJIIL(String tabId, String refreshType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("tab_id", tabId), TuplesKt.to("refresh_type", refreshType));
        LJJJIL().LJ("on_feed_refresh_end", mapMapOf);
        onEvent(this.a, 0, "onRefreshEnd", mapMapOf);
    }

    @Override // X.InterfaceC1276680jDb
    public final void LJIJJLI(String tabId, String refreshType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("tab_id", tabId), TuplesKt.to("refresh_type", refreshType));
        LJJJIL().LJ("on_feed_refresh", mapMapOf);
        onEvent(this.a, 0, "onRefresh", mapMapOf);
    }
}
