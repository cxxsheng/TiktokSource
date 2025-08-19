package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YK5, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YK5 {
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final List<C0YK6> LIZJ;

    public C0YK5(ViewGroup recommendContainer, CommodityContentRecommendListener listener) {
        Intrinsics.checkNotNullParameter(recommendContainer, "recommendContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = recommendContainer;
        this.LIZIZ = listener;
        this.LIZJ = new ArrayList();
    }

    public void LIZ(ProductRecommendInfo productRecommendInfo, ItemMobParam itemMobParam, int i) {
        this.LIZ.setVisibility(8);
        if (productRecommendInfo == null) {
            return;
        }
        this.LIZ.setVisibility(0);
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            C0YK6 c0yk6 = (C0YK6) it.next();
            if (c0yk6.LIZ(productRecommendInfo)) {
                View containerView = c0yk6.getContainerView();
                if (!Intrinsics.areEqual(containerView.getParent(), this.LIZ)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
                    this.LIZ.addView(containerView);
                }
                c0yk6.LIZIZ(productRecommendInfo, i);
                return;
            }
        }
        this.LIZ.setVisibility(8);
    }
}
