package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0guj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188100guj {
    public static final /* synthetic */ int LIZIZ = 0;
    public C1188080guh LIZ;

    public final void LIZIZ() {
        C1188080guh c1188080guh = this.LIZ;
        Intrinsics.checkNotNull(c1188080guh, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.result.panel.PhotoSearchFilterPanel");
        c1188080guh.getClass();
        for (View view : DitoUIUtils.INSTANCE.getChildren(c1188080guh.LJI)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.widget.AppBarPinLinearLayout.LayoutParams");
            C1194030h4I c1194030h4I = (C1194030h4I) layoutParams;
            c1194030h4I.LIZ = c1194030h4I.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, c1194030h4I);
        }
    }

    public final void LIZJ() {
        boolean z;
        C1188080guh c1188080guh = this.LIZ;
        Intrinsics.checkNotNull(c1188080guh, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.result.panel.PhotoSearchFilterPanel");
        c1188080guh.getClass();
        for (View view : DitoUIUtils.INSTANCE.getChildren(c1188080guh.LJI)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.widget.AppBarPinLinearLayout.LayoutParams");
            C1194030h4I c1194030h4I = (C1194030h4I) layoutParams;
            if (!c1194030h4I.LIZJ && !c1194030h4I.LIZIZ) {
                z = false;
            } else {
                z = true;
            }
            c1194030h4I.LIZ = z;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, c1194030h4I);
        }
    }

    public final void LIZ(SearchAggregateCommodity searchAggregateCommodity) {
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        RenderLine renderLine;
        List<RenderItem> renderItemList;
        SelectInfo selectInfo2;
        if (searchAggregateCommodity != null && (selectInfo2 = searchAggregateCommodity.getSelectInfo()) != null) {
            selectInfo2.setCardTitle(searchAggregateCommodity.getCardTitle());
        }
        SelectInfo selectInfo3 = null;
        if (searchAggregateCommodity != null) {
            selectInfo = searchAggregateCommodity.getSelectInfo();
        } else {
            selectInfo = null;
        }
        if (selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null && (renderLine = (RenderLine) CollectionsKt___CollectionsKt.getOrNull(renderInfo, 0)) != null && renderLine.getEnableCeiling() && (renderItemList = renderLine.getRenderItemList()) != null) {
            Iterator<T> it = renderItemList.iterator();
            while (it.hasNext()) {
                ((RenderItem) it.next()).setAvoidBoardBottomPadding(true);
            }
        }
        C1188080guh c1188080guh = this.LIZ;
        if (c1188080guh != null) {
            if (searchAggregateCommodity != null) {
                selectInfo3 = searchAggregateCommodity.getSelectInfo();
            }
            c1188080guh.LJIIZILJ(selectInfo3, false);
        }
    }
}
