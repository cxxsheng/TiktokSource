package X;

import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.DoubleFeedLoadMoreStatus;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208810hS8 extends BaseModule implements InterfaceC1216770hey {
    public final boolean d = true;

    @Override // X.InterfaceC1216770hey
    public final void N(View view, FeedStructModel model, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1216770hey
    public final boolean LLIL() {
        return this.d;
    }

    public static boolean I0(FeedStructModel feedStructModel) {
        Object data;
        C1208790hS6 c1208790hS6;
        C1208820hS9 c1208820hS9;
        BusinessDataItem businessDataItem;
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus = null;
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof C1208790hS6) && (c1208790hS6 = (C1208790hS6) data) != null && (c1208820hS9 = c1208790hS6.k) != null) {
            doubleFeedLoadMoreStatus = c1208820hS9.LIZLLL;
        }
        if (doubleFeedLoadMoreStatus == DoubleFeedLoadMoreStatus.NO_MORE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1216770hey
    public final void LLJILJIL(View view, FeedStructModel model, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1216770hey
    public final void w(View view, FeedStructModel model, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1216770hey
    public final int LJJLIIIJILLIZJL(View view, FeedStructModel model, List list) {
        String cardTypeName;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(list, "list");
        RenderInfoItem renderInfoItem = model.getRenderInfoItem();
        if (renderInfoItem != null) {
            cardTypeName = renderInfoItem.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        if (Intrinsics.areEqual(cardTypeName, "double_feed_bottom_load_more_card") && !I0(model)) {
            return 0;
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1216770hey
    public final int LLJJLIIIJLLLLLLLZ(View view, FeedStructModel model, List list) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(list, "list");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1216770hey
    public final boolean LLIIIJ(View view, FeedStructModel model, List<FeedStructModel> list, int i) {
        String cardTypeName;
        RenderInfoItem renderInfoItem;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(list, "list");
        if (i >= list.size() - 1) {
            return false;
        }
        FeedStructModel feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(list, i + 1);
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            cardTypeName = renderInfoItem.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        if (Intrinsics.areEqual(cardTypeName, "double_feed_bottom_load_more_card") && !I0(feedStructModel)) {
            return true;
        }
        return false;
    }
}
