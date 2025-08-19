package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommodityUIInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887540Yl3 {
    public static final void LIZ(RecyclerView.ViewHolder holder, int i, SearchAggregateCommodity searchAggregateCommodity, SearchBackgroundConfig searchBackgroundConfig) {
        CommodityUIInfo uiInfo;
        Integer numValueOf;
        int resultBackgroundBlankOffset;
        boolean z;
        int iLIZ;
        CommodityUIInfo uiInfo2;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        CommodityUIInfo uiInfo3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (searchBackgroundConfig != null) {
            int i2 = 0;
            if (searchAggregateCommodity != null && (uiInfo = searchAggregateCommodity.getUiInfo()) != null && uiInfo.isInBackground() == 1) {
                CommodityUIInfo uiInfo4 = searchAggregateCommodity.getUiInfo();
                if (uiInfo4 != null) {
                    numValueOf = Integer.valueOf(uiInfo4.getCardCornerType());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        View itemView = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        C0YN2.LJIIJ(itemView, 16, true, true, false, false);
                    } else if (numValueOf.intValue() == 2) {
                        View itemView2 = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        C0YN2.LJIIJ(itemView2, 16, false, false, true, true);
                    } else if (numValueOf.intValue() == 3) {
                        View itemView3 = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                        C0YN2.LJIIJ(itemView3, 16, true, true, true, true);
                    } else if (numValueOf.intValue() == 0) {
                        View itemView4 = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                        C0YN2.LJIIJ(itemView4, 16, false, false, false, false);
                    }
                }
                if (searchAggregateCommodity != null && (uiInfo3 = searchAggregateCommodity.getUiInfo()) != null && uiInfo3.isInRectangleBackground() == 1) {
                    holder.itemView.setBackgroundResource(R.color.BGPrimary);
                }
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    if (i == 0 && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null) {
                        resultBackgroundBlankOffset = searchResultBackgroundConfig.getResultBackgroundBlankOffset();
                    } else {
                        resultBackgroundBlankOffset = 0;
                    }
                    if (searchAggregateCommodity != null && (uiInfo2 = searchAggregateCommodity.getUiInfo()) != null && uiInfo2.getCardCornerType() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i3 = 8;
                    if (z) {
                        iLIZ = (int) C938603ev.LIZ(8);
                    } else {
                        iLIZ = 0;
                    }
                    CommodityUIInfo uiInfo5 = searchAggregateCommodity.getUiInfo();
                    if (uiInfo5 != null && uiInfo5.isInRectangleBackground() == 1) {
                        i2 = 8;
                    } else {
                        i3 = 0;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) C938603ev.LIZ(i2), (int) C938603ev.LIZ(resultBackgroundBlankOffset), (int) C938603ev.LIZ(i3), iLIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, layoutParams);
                }
            }
        }
    }
}
