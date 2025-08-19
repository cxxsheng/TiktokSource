package X;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.promo.ui.PromoHeadFeedAdapter;
import com.bytedance.android.shopping.inflow.promo.ui.vh.coupon.FeedCouponVH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343090DQi extends JediSimpleViewHolder<FeedCard> {
    public static final /* synthetic */ int h = 0;
    public final LifecycleOwner a;
    public final View b;
    public final TextView c;
    public final TextView d;
    public final RecyclerView e;
    public final int f;
    public final int g;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(FeedCard item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final void j2(C343170DQq config) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        String strLIZLLL = config.LIZLLL();
        String strLIZJ = config.LIZJ();
        C343210DQu c343210DQuLIZ = config.LIZ();
        if (c343210DQuLIZ != null) {
            strLIZ = c343210DQuLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        i2(strLIZLLL, strLIZJ, strLIZ);
    }

    public final void k2(List<FeedCard> feed) {
        Integer type;
        List<C343190DQs> listLJI;
        Intrinsics.checkNotNullParameter(feed, "feed");
        ArrayList arrayList = new ArrayList();
        FeedCard feedCard = (FeedCard) CollectionsKt___CollectionsKt.firstOrNull((List) feed);
        if (feedCard != null) {
            type = feedCard.getType();
        } else {
            type = null;
        }
        for (FeedCard feedCard2 : feed) {
            if (Intrinsics.areEqual(feedCard2.getType(), type)) {
                Integer type2 = feedCard2.getType();
                if (type2 != null && type2.intValue() == 12) {
                    C343070DQg store = feedCard2.getStore();
                    if (store != null && (listLJI = store.LJI()) != null && listLJI.size() >= 3) {
                        arrayList.add(feedCard2);
                    }
                } else {
                    arrayList.add(feedCard2);
                }
            }
        }
        RecyclerView.Adapter adapter = this.e.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.shopping.inflow.promo.ui.PromoHeadFeedAdapter");
        ((AbstractC328880Co7) adapter).submitList(arrayList);
    }

    public final void h2(FeedCard card, int i) {
        Intrinsics.checkNotNullParameter(card, "card");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.e.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition instanceof FeedCouponVH) {
            FeedCouponVH feedCouponVH = (FeedCouponVH) viewHolderFindViewHolderForAdapterPosition;
            feedCouponVH.getClass();
            if (Intrinsics.areEqual(card, feedCouponVH.c)) {
                feedCouponVH.onBind(card);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C343090DQi(View headUI, LifecycleOwner owner) {
        super(headUI);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(headUI, "headUI");
        this.a = owner;
        this.b = headUI;
        this.f = C357840Dtj.LIZIZ(12);
        this.g = C357840Dtj.LIZIZ(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(headUI, R.id._21e_res_0x7f0abc5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(headUI, R.id._21d_res_0x7f0abc5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(headUI, R.id.wn8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(headUI.getContext(), 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0DQj
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int i;
                Integer numValueOf;
                int i2;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    i = this.a.f;
                } else {
                    i = 0;
                }
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    numValueOf = Integer.valueOf(adapter.getItemCount());
                } else {
                    numValueOf = null;
                }
                if (childAdapterPosition == C337620D5h.LJI(numValueOf) - 1) {
                    i2 = this.a.f;
                } else {
                    i2 = this.a.g;
                }
                outRect.set(i, 0, i2, 0);
            }
        });
        PromoHeadFeedAdapter promoHeadFeedAdapter = new PromoHeadFeedAdapter(owner);
        promoHeadFeedAdapter.setShowFooter(false);
        recyclerView.setAdapter(promoHeadFeedAdapter);
    }

    public final void i2(String str, String str2, String str3) {
        Object objCreateFailure;
        TextView textView = this.c;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        TextView textView2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        textView2.setText(str2);
        if (str3 == null) {
            str3 = "";
        }
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.pro131.ui.vh.pro132", "ucon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf = Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = numValueOf;
        }
        this.d.setTextColor(((Number) objCreateFailure).intValue());
    }
}
