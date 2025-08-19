package X;

import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229330hzE {
    public static final boolean LIZ(DetailPagePanelFlow detailPagePanelFlow, String str) {
        Intrinsics.checkNotNullParameter(detailPagePanelFlow, "<this>");
        if (DppPauseBottomWordExp.LIZ() && (detailPagePanelFlow instanceof C1230520i19)) {
            String str2 = ((C1230520i19) detailPagePanelFlow).u1;
            if ((StringExtKt.isNotNullOrEmpty(str) || StringExtKt.isNotNullOrEmpty(str2)) && !Intrinsics.areEqual(str2, str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
