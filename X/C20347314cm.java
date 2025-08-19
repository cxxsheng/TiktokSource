package X;

import X.C20347514co;
import X.RunnableC20347614cp;
import android.database.DataSetObserver;
import android.text.TextUtils;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.FeedCacheQuickAsyncInitExp;
import com.ss.android.ugc.aweme.experiment.ViewHolderBootPreloadExp;
import com.ss.android.ugc.aweme.experiment.ViewHolderSlidePreloadExp;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.ForwardSupportedFullFeedPagerAdapter;
import com.ss.android.ugc.aweme.feed.adapter.LaunchContextAdapter;
import com.ss.android.ugc.aweme.feed.adapter.SlideContextAdapter;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.14cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20347314cm {
    public static boolean LIZ;
    public static WeakReference<AbstractFeedAdapter> LIZIZ;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.14cl] */
    public static void LIZ(String str, final ForwardSupportedFullFeedPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        boolean z = C1654410t2q.LIZJ;
        C1654410t2q.LIZJ = false;
        if (Intrinsics.areEqual(str, "homepage_hot") && z) {
            Lazy lazy = FeedCacheQuickAsyncInitExp.LIZ;
            if (((Number) lazy.getValue()).intValue() != 0) {
                FeedCacheLoader.LIZ.getClass();
                if (FeedCacheLoader.LJI(true) && (((Number) lazy.getValue()).intValue() != 1 || ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).hasView(R.layout.__res_0x7f0d0888))) {
                    ThreadLocal<Boolean> threadLocal = C1654410t2q.LIZIZ;
                    threadLocal.set(Boolean.TRUE);
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        adapter.LJJLIIIJLJLI(0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("callAsyncInit: ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilderCache.release(sb);
                        threadLocal.remove();
                    } catch (Throwable th) {
                        C1654410t2q.LIZIZ.remove();
                        throw th;
                    }
                }
            }
        }
        if (TextUtils.equals(str, "homepage_hot")) {
            if (ViewHolderBootPreloadExp.LIZIZ().LJ()) {
                if (ViewHolderBootPreloadExp.LIZIZ().LIZIZ() && !LIZ) {
                    LIZIZ = new WeakReference<>(adapter);
                } else {
                    LIZIZ = null;
                    C20347114ck.LIZIZ(ViewHolderBootPreloadExp.LIZ(), new LaunchContextAdapter(adapter));
                }
            }
            if (ViewHolderSlidePreloadExp.LIZ().LIZIZ()) {
                int iLJ = ViewHolderSlidePreloadExp.LIZ().LJ();
                final ALambdaS872S0100000_41 aLambdaS872S0100000_41 = new ALambdaS872S0100000_41(adapter, 166);
                final C20347514co c20347514co = new C20347514co(iLJ, new Runnable() { // from class: X.14cl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<C20347014cj> listInvoke = aLambdaS872S0100000_41.invoke();
                        if (listInvoke != null) {
                            C20347114ck.LIZIZ(listInvoke, new SlideContextAdapter(adapter));
                        }
                    }
                });
                adapter.w.registerObserver(new DataSetObserver() { // from class: com.ss.android.ugc.aweme.feed.adapter.FeedViewHolderLoader$PageObserver$registerListener$1
                    @Override // android.database.DataSetObserver
                    public final void onChanged() {
                        final VerticalViewPager verticalViewPager;
                        final C20347514co c20347514co2 = c20347514co;
                        AbstractFeedAdapter abstractFeedAdapter = c20347514co2.LIZJ;
                        if (abstractFeedAdapter != null) {
                            View view = abstractFeedAdapter.K;
                            if ((view instanceof VerticalViewPager) && (verticalViewPager = (VerticalViewPager) view) != null) {
                                verticalViewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: com.ss.android.ugc.aweme.feed.adapter.FeedViewHolderLoader$PageObserver$registerPageScrollListener$1
                                    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                    public final void onPageSelected(int i) {
                                        RunnableC20347614cp runnableC20347614cp;
                                        super.onPageSelected(i);
                                        C20347514co c20347514co3 = c20347514co2;
                                        if (i != c20347514co3.LJ && (runnableC20347614cp = c20347514co3.LJFF) != null) {
                                            runnableC20347614cp.c = true;
                                        }
                                        if (c20347514co3.LJI > c20347514co3.LIZ) {
                                            final VerticalViewPager verticalViewPager2 = verticalViewPager;
                                            TimonTransmit.android_view_View_post(verticalViewPager2, new Runnable() { // from class: X.14cq
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    verticalViewPager2.LJJIJIL(this);
                                                }
                                            });
                                        }
                                        C20347514co c20347514co4 = c20347514co2;
                                        if (i > c20347514co4.LJ && c20347514co4.LJI < c20347514co4.LIZ) {
                                            Runnable runnable = c20347514co4.LIZIZ;
                                            ALambdaS872S0100000_41 aLambdaS872S0100000_412 = new ALambdaS872S0100000_41(c20347514co4, 165);
                                            Intrinsics.checkNotNullParameter(runnable, "runnable");
                                            c20347514co4.LJFF = new RunnableC20347614cp(runnable, aLambdaS872S0100000_412);
                                            TimonTransmit.android_view_View_postDelayed(verticalViewPager, c20347514co2.LJFF, ViewHolderSlidePreloadExp.LIZ().LIZJ());
                                        }
                                        c20347514co2.LJ = i;
                                    }
                                });
                            }
                            c20347514co2.LIZJ = null;
                        }
                        if (c20347514co.LIZLLL || adapter.getCount() <= 1) {
                            return;
                        }
                        C20347514co c20347514co3 = c20347514co;
                        c20347514co3.LIZLLL = true;
                        RunnableC20347614cp runnableC20347614cp = c20347514co3.LJFF;
                        if (runnableC20347614cp != null) {
                            runnableC20347614cp.c = true;
                        }
                        Runnable runnable = c20347514co3.LIZIZ;
                        ALambdaS872S0100000_41 aLambdaS872S0100000_412 = new ALambdaS872S0100000_41(c20347514co3, 164);
                        Intrinsics.checkNotNullParameter(runnable, "runnable");
                        c20347514co3.LJFF = new RunnableC20347614cp(runnable, aLambdaS872S0100000_412);
                        View view2 = adapter.K;
                        if ((view2 instanceof VerticalViewPager) && view2 != null) {
                            TimonTransmit.android_view_View_postDelayed(view2, c20347514co.LJFF, ViewHolderSlidePreloadExp.LIZ().LIZLLL());
                        }
                    }
                });
                c20347514co.LIZJ = adapter;
            }
        }
    }
}
