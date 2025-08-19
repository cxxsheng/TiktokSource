package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DHQ implements C0DKQ {
    public final String LIZ;

    @Override // X.C0DKQ
    public final void LIZJ(String inflowMainCardLocation) {
        Intrinsics.checkNotNullParameter(inflowMainCardLocation, "inflowMainCardLocation");
    }

    public C0DHQ(String btm) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        this.LIZ = btm;
    }

    @Override // X.C0DKQ
    public final void LIZIZ(View view, C0DE8 c0de8, String inflowMainCardLocation) {
        Intrinsics.checkNotNullParameter(inflowMainCardLocation, "inflowMainCardLocation");
        Intrinsics.checkNotNullParameter(view, "view");
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm(this.LIZ);
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        btmModel.setPageFinder(pageFinderVia);
        C0DFV.LIZ(view, c0de8, btmModel);
    }

    @Override // X.C0DKQ
    public final void LIZ(BaseMainProductView clickView, C0DE8 c0de8, String inflowMainCardLocation, String clickArea) {
        ProductFeedViewModel productFeedViewModel;
        Fragment fragment;
        Context context;
        Intrinsics.checkNotNullParameter(inflowMainCardLocation, "inflowMainCardLocation");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (fragment = productFeedViewModel.g) != null && (context = fragment.getContext()) != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.TRUE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(c0de8, clickArea, null, null, bool, context, null);
        }
        C0DEM.LIZ(c0de8, clickArea, this.LIZ, inflowMainCardLocation, clickView, null);
    }
}
