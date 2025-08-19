package X;

import android.content.Context;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderContentOptimize;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBar;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBarItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC866030XrS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchProgressBar a;
    public final /* synthetic */ int b;

    public RunnableC866030XrS(SearchProgressBar searchProgressBar, int i) {
        this.a = searchProgressBar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchProgressBarItem searchProgressBarItem;
        C866070XrW c866070XrW;
        ConcurrentLinkedQueue<SearchProgressBarItem> concurrentLinkedQueue;
        C866070XrW c866070XrW2;
        ConcurrentLinkedQueue<SearchProgressBarItem> concurrentLinkedQueue2;
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        SearchProgressBar searchProgressBar = this.a;
        int i2 = this.b;
        if (searchProgressBar.getMeasuredWidth() > 0) {
            int paddingStart = (int) ((((r1 - searchProgressBar.getPaddingStart()) - searchProgressBar.getPaddingEnd()) - (searchProgressBar.b * (i2 - 1))) / i2);
            if (searchProgressBar.i && paddingStart < (i = searchProgressBar.g)) {
                searchProgressBar.e = i;
                searchProgressBar.j = true;
            } else {
                searchProgressBar.e = paddingStart;
            }
        }
        SearchProgressBar searchProgressBar2 = this.a;
        int i3 = this.b;
        searchProgressBar2.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            if (SearchMixVideoViewHolderContentOptimize.LIZ() && (c866070XrW = searchProgressBar2.l) != null && (concurrentLinkedQueue = c866070XrW.a) != null && (!concurrentLinkedQueue.isEmpty()) && (c866070XrW2 = searchProgressBar2.l) != null && (concurrentLinkedQueue2 = c866070XrW2.a) != null && (searchProgressBarItem = concurrentLinkedQueue2.poll()) != null) {
                C864700XpJ c864700XpJ = searchProgressBar2.c;
                int i5 = c864700XpJ.LIZ;
                int i6 = c864700XpJ.LIZIZ;
                searchProgressBarItem.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchProgressBarItem.getContext(), i5);
                searchProgressBarItem.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchProgressBarItem.getContext(), i6);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(searchProgressBar2.e, searchProgressBar2.f);
                if (i4 != 0) {
                    layoutParams.setMarginStart((int) searchProgressBar2.b);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchProgressBarItem, layoutParams);
            } else {
                Context context = searchProgressBar2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                searchProgressBarItem = new SearchProgressBarItem(context);
                C864700XpJ c864700XpJ2 = searchProgressBar2.c;
                int i7 = c864700XpJ2.LIZ;
                int i8 = c864700XpJ2.LIZIZ;
                searchProgressBarItem.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchProgressBarItem.getContext(), i7);
                searchProgressBarItem.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchProgressBarItem.getContext(), i8);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(searchProgressBar2.e, searchProgressBar2.f);
                if (i4 != 0) {
                    layoutParams2.setMarginStart((int) searchProgressBar2.b);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchProgressBarItem, layoutParams2);
            }
            C0YN2.LJIIJ(searchProgressBarItem, 1, true, true, true, true);
            searchProgressBar2.addView(searchProgressBarItem);
        }
    }
}
