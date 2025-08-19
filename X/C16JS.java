package X;

import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.16JS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16JS extends C168Y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16JS(String str, SearchTab tabId, boolean z, boolean z2, boolean z3, boolean z4) throws JSONException {
        super("publish_poi_card_click");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        put("enter_from", "poi_choose_page");
        put("poi_id", str == null ? "" : str);
        put("tab_id", Integer.valueOf(tabId.getValue()));
        put("is_click_product_label", Integer.valueOf(z ? 1 : 0));
        put("is_has_product_label", Integer.valueOf(z2 ? 1 : 0));
        put("is_fe", Integer.valueOf(z3 ? 1 : 0));
        put("is_mall", Integer.valueOf(z4 ? 1 : 0));
    }
}
