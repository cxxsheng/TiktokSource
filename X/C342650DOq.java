package X;

import X.C0BCQ;
import X.C0DP7;
import X.C342650DOq;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.jedi.PullUpLoadMoreHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.shopping.feed.cardlist.contentcard.list.ContentCardInflowListAdapter;
import com.bytedance.android.shopping.feed.cardlist.contentcard.uidelegate.ContentCardInflowListDelegate$onLayoutListener$1;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342650DOq extends AbstractC342710DOw {
    public final InterfaceC1392405Qh d;
    public final RecyclerView e;
    public final ContentCardInflowListAdapter f;
    public final LinearLayoutManager g;
    public final ContentCardInflowListDelegate$onLayoutListener$1 h;

    @Override // X.AbstractC342710DOw
    public final RecyclerView LIZLLL() {
        return this.e;
    }

    @Override // X.AbstractC342710DOw, X.C0DOW
    public final void onDestroy() {
        super.onDestroy();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.e.getViewTreeObserver(), this.h);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(List<? extends Object> list) {
        List<? extends Object> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "list");
        ContentCardInflowListAdapter contentCardInflowListAdapter = this.f;
        contentCardInflowListAdapter.getClass();
        DiffableAdapter.DefaultImpls.submitList(contentCardInflowListAdapter, list2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.shopping.feed.cardlist.contentcard.uidelegate.ContentCardInflowListDelegate$onLayoutListener$1] */
    public C342650DOq(C342740DOz c342740DOz, Context context, Integer num, LifecycleOwner lifecycleOwner) throws Resources.NotFoundException {
        this.d = c342740DOz;
        RecyclerView recyclerView = new RecyclerView(context);
        this.e = recyclerView;
        ContentCardInflowListAdapter contentCardInflowListAdapter = new ContentCardInflowListAdapter(lifecycleOwner, num);
        this.f = contentCardInflowListAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
        this.g = linearLayoutManager;
        this.h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.shopping.feed.cardlist.contentcard.uidelegate.ContentCardInflowListDelegate$onLayoutListener$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C342650DOq c342650DOq = this.a;
                if (c342650DOq.g.findLastCompletelyVisibleItemPosition() < c342650DOq.f.getItemCount() - 1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.e.getViewTreeObserver(), this);
                    final C342650DOq c342650DOq2 = this.a;
                    c342650DOq2.f.p = null;
                    c342650DOq2.di(new C0DP7() { // from class: X.0DOs
                        @Override // X.C0DP7
                        public final void LIZ() {
                        }

                        @Override // X.C0DP7
                        public final void LIZIZ(int i) {
                            if (i != 0 && i != 1) {
                                return;
                            }
                            if ((c342650DOq2.f.getItemCount() - 1) - c342650DOq2.g.findLastVisibleItemPosition() > 2) {
                                return;
                            }
                            c342650DOq2.d.fi(null);
                        }
                    });
                    return;
                }
                C342650DOq c342650DOq3 = this.a;
                c342650DOq3.f.p = new ALambdaS838S0100000_7(c342650DOq3, 556);
                C342650DOq c342650DOq4 = this.a;
                ContentCardInflowListAdapter contentCardInflowListAdapter2 = c342650DOq4.f;
                RecyclerView recyclerView2 = c342650DOq4.e;
                contentCardInflowListAdapter2.getClass();
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                C0BCQ c0bcq = contentCardInflowListAdapter2.o;
                if (c0bcq != null) {
                    View view = c0bcq.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
                    LoadMoreStatusView loadMoreStatusView = (LoadMoreStatusView) view;
                    if (!TextUtils.equals(c0bcq.a.getText(), c0bcq.a.getResources().getString(R.string.__res_0x7f117258))) {
                        c0bcq.a.setText(R.string.__res_0x7f117258);
                    }
                    loadMoreStatusView.showECError();
                    if (c0bcq.b == null) {
                        c0bcq.b = new PullUpLoadMoreHelper(recyclerView2, c0bcq.c.p);
                    }
                    PullUpLoadMoreHelper pullUpLoadMoreHelper = c0bcq.b;
                    if (pullUpLoadMoreHelper != null) {
                        pullUpLoadMoreHelper.setWaitingToLoadMore(true);
                    }
                }
                contentCardInflowListAdapter2.a = 2;
            }
        };
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(contentCardInflowListAdapter);
        recyclerView.setItemAnimator(null);
        String string = PluginResourcesKt.pluginContext(context, true).getResources().getString(R.string.__res_0x7f114e4c);
        TextView textView = contentCardInflowListAdapter.e;
        if (textView != null) {
            textView.setText(string);
        }
        contentCardInflowListAdapter.d = string;
        ECDuxLoadingAnimationView eCDuxLoadingAnimationView = new ECDuxLoadingAnimationView(context, null, 6);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDuxLoadingAnimationView, layoutParams);
        contentCardInflowListAdapter.n = eCDuxLoadingAnimationView;
        contentCardInflowListAdapter.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginContext(context, true).getResources(), R.color.__res_0x7f061b40);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), this.h);
    }
}
