package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.event.ECEventActionImpl;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592560N5v {
    public final ECEventActionImpl LIZ = new ECEventActionImpl();

    public final void LIZ(String tabId, int i, String str, String enterMethod, String btmId, Fragment fragment, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        ECEventActionImpl eCEventActionImpl = this.LIZ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_id", tabId), TuplesKt.to("tab_order", Integer.valueOf(i + 1)), TuplesKt.to("enter_from", str), TuplesKt.to("enter_method", enterMethod));
        if (map != null && !map.isEmpty()) {
            mapMutableMapOf.putAll(map);
        }
        eCEventActionImpl.LIZJ("enter_mall_tab", btmId, PageFinder.via(fragment), mapMutableMapOf);
    }

    public final void LIZIZ(String tabId, int i, String str, String enterMethod, String previousPage, long j, String str2, String btmId, Fragment fragment) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        this.LIZ.LIZJ("mall_tab_stay_time", btmId, PageFinder.via(fragment), MapsKt__MapsKt.mapOf(TuplesKt.to("tab_id", tabId), TuplesKt.to("tab_order", Integer.valueOf(i + 1)), TuplesKt.to("enter_from", str), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("previous_page", previousPage), TuplesKt.to("duration", Long.valueOf(j)), TuplesKt.to("report_reason", str2)));
    }
}
