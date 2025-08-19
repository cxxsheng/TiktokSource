package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Ct7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331980Ct7 extends C0D60<C327490Cls> implements InterfaceC327120ClH {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;
    public IECMallFeedComponent f;
    public boolean g;
    public boolean h;
    public boolean i;
    public C08RJ j;

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        return this.itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    public final void h2() {
        if (this.e.pl1().LJJIIZI) {
            IECMallFeedComponent iECMallFeedComponent = this.f;
            if (iECMallFeedComponent != null) {
                iECMallFeedComponent.initOrRefreshWithBehavior("product_detail_click_recommend");
                return;
            }
            return;
        }
        IECMallFeedComponent iECMallFeedComponent2 = this.f;
        if (iECMallFeedComponent2 == null) {
            return;
        }
        iECMallFeedComponent2.initOrRefreshWithBehavior("product_detail_scroll_to_gyl");
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.h) {
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.widgets.AnchorV4GuessULikeSDKView");
            this.j = (C08RJ) view;
            if (this.f == null) {
                Lazy<Boolean> lazy = GULShowManager.LIZJ;
                this.f = C361400DzT.LIZ(this.e, this.d, null);
            }
            IECMallFeedComponent iECMallFeedComponent = this.f;
            if (iECMallFeedComponent != null) {
                iECMallFeedComponent.setFeedStateListener(new IECMallFeedStateListener() { // from class: X.0Ct8
                    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener
                    public final void onFeedStateChanged(ECMallFeedState state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        int i = C588360Mvf.LIZ[state.ordinal()];
                        if (i != 1) {
                            if (i != 4 && i != 5) {
                                return;
                            }
                            C331980Ct7 c331980Ct7 = this.LIZ;
                            if (c331980Ct7.i) {
                                return;
                            }
                            C08RJ c08rj = c331980Ct7.j;
                            if (c08rj != null) {
                                ViewGroup.LayoutParams layoutParams = c08rj.getLayoutParams();
                                layoutParams.height = -1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08rj, layoutParams);
                            }
                            if (this.LIZ.e.pl1().LJIJJ) {
                                this.LIZ.e.dm1();
                                this.LIZ.e.pl1().LJIJJ = false;
                            }
                            this.LIZ.e.pl1().LJIJJLI = true;
                            final C331980Ct7 c331980Ct72 = this.LIZ;
                            TimonTransmit.android_view_View_post(c331980Ct72.itemView, new Runnable() { // from class: X.0CtE
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IECMallFeedComponent iECMallFeedComponent2 = c331980Ct72.f;
                                    if (iECMallFeedComponent2 != null) {
                                        iECMallFeedComponent2.refreshLayout();
                                    }
                                }
                            });
                            this.LIZ.i = true;
                            return;
                        }
                        C331980Ct7 c331980Ct73 = this.LIZ;
                        if (c331980Ct73.g) {
                            return;
                        }
                        c331980Ct73.g = true;
                        c331980Ct73.h2();
                    }
                });
            }
            if (this.e.pl1().LJIJJLI) {
                C08RJ c08rj = this.j;
                if (c08rj != null) {
                    ViewGroup.LayoutParams layoutParams = c08rj.getLayoutParams();
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08rj, layoutParams);
                }
            } else {
                h2();
            }
            IECMallFeedComponent iECMallFeedComponent2 = this.f;
            if (iECMallFeedComponent2 != null) {
                ViewGroup viewGroup = this.b;
                Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView");
                ECCoordinatorRecyclerView eCCoordinatorRecyclerView = (ECCoordinatorRecyclerView) viewGroup;
                eCCoordinatorRecyclerView.setSecondaryScrollView(iECMallFeedComponent2.getFeedView());
                eCCoordinatorRecyclerView.setSecondaryViewContainer(iECMallFeedComponent2.getView());
                C08RJ c08rj2 = this.j;
                if (c08rj2 != null && c08rj2.a == null) {
                    RecyclerView feedView = iECMallFeedComponent2.getFeedView();
                    if (feedView != null) {
                        feedView.setOverScrollMode(2);
                    }
                    View view2 = iECMallFeedComponent2.getView();
                    if (view2 != null) {
                        ViewParent parent = view2.getParent();
                        if (parent != null && (parent instanceof ViewGroup)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view2);
                        }
                        c08rj2.addView(view2);
                    }
                    c08rj2.a = iECMallFeedComponent2;
                    c08rj2.b = iECMallFeedComponent2.getFeedView();
                }
                this.h = true;
            }
        }
        VisibleLogManager.LIZ(this.c, this, item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C331980Ct7(ViewGroup theView, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM anchorV4VM, IECMallFeedComponent iECMallFeedComponent) {
        super(new C08RJ(context), false);
        Intrinsics.checkNotNullParameter(theView, "theView");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.b = theView;
        this.c = logManager;
        this.d = context;
        this.e = anchorV4VM;
        this.f = iECMallFeedComponent;
    }
}
