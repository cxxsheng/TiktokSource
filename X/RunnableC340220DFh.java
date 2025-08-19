package X;

import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0DFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC340220DFh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ProductFeedViewModel a;
    public final /* synthetic */ InflowGuessFeedResponse b;
    public final /* synthetic */ String c;

    public RunnableC340220DFh(ProductFeedViewModel productFeedViewModel, InflowGuessFeedResponse inflowGuessFeedResponse, String str) {
        this.a = productFeedViewModel;
        this.b = inflowGuessFeedResponse;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProductFeedViewModel productFeedViewModel = this.a;
        InflowGuessFeedResponse inflowGuessFeedResponse = this.b;
        int iFl1 = productFeedViewModel.fl1(this.c);
        String str = this.c;
        productFeedViewModel.jl1(inflowGuessFeedResponse, iFl1, str, this.a.bl1(str));
    }
}
