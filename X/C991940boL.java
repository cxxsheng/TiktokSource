package X;

import Y.AObjectS161S0100000_23;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.ui.NearbyRespAllEventFrameLayout;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS638S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0boL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991940boL extends AbstractC991990boQ {
    public final int r;
    public NearbyC2LynxPresenter s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2773t;
    public final ViewOnLayoutChangeListenerC991960boN u;

    @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
    public final InterfaceC997150bwk LLJILJILJ() {
        Log.INSTANCE.d("NearbyC2LynxViewHolder", "getNearbyC2PlayContext...");
        return this.s;
    }

    @Override // X.AbstractC988070bi6, X.AbstractC988250biO, X.InterfaceC988140biD
    public final void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        if (this.r == GrouponColumn.FULL.getValue()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
            }
        }
    }

    @Override // X.AbstractC988070bi6
    public final void release() {
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel;
        MutableLiveData<String> mutableLiveData;
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel2;
        MutableLiveData<Boolean> mutableLiveData2;
        super.release();
        ViewOnLayoutChangeListenerC991960boN viewOnLayoutChangeListenerC991960boN = this.u;
        if (viewOnLayoutChangeListenerC991960boN != null) {
            this.itemView.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC991960boN);
        }
        NearbyC2LynxPresenter nearbyC2LynxPresenter = this.s;
        if (nearbyC2LynxPresenter != null) {
            AObjectS161S0100000_23 aObjectS161S0100000_23 = nearbyC2LynxPresenter.C;
            if (aObjectS161S0100000_23 != null && (nearbyC2BridgeViewModel2 = nearbyC2LynxPresenter.v) != null && (mutableLiveData2 = nearbyC2BridgeViewModel2.n) != null) {
                mutableLiveData2.removeObserver(aObjectS161S0100000_23);
            }
            AObjectS161S0100000_23 aObjectS161S0100000_232 = nearbyC2LynxPresenter.D;
            if (aObjectS161S0100000_232 != null && (nearbyC2BridgeViewModel = nearbyC2LynxPresenter.v) != null && (mutableLiveData = nearbyC2BridgeViewModel.o) != null) {
                mutableLiveData.removeObserver(aObjectS161S0100000_232);
            }
            NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout = nearbyC2LynxPresenter.q;
            if (nearbyRespAllEventFrameLayout != null && NearbyRespAllEventFrameLayout.LJIILJJIL()) {
                nearbyRespAllEventFrameLayout.LJIIJ();
            }
            NearbyC2BulletCard nearbyC2BulletCard = nearbyC2LynxPresenter.r;
            if (nearbyC2BulletCard != null) {
                C996690bw0 c996690bw0 = nearbyC2BulletCard.h;
                if (c996690bw0 != null) {
                    c996690bw0.release();
                }
                nearbyC2BulletCard.h = null;
            }
        }
    }

    @Override // X.AbstractC991990boQ, X.AbstractC988070bi6
    public final void o2(C988080bi7 group) {
        Intrinsics.checkNotNullParameter(group, "group");
        super.o2(group);
        Log.INSTANCE.d("NearbyC2LynxViewHolder", "registerPresenters...");
        NearbyC2LynxPresenter nearbyC2LynxPresenter = new NearbyC2LynxPresenter(this.h, this, this);
        this.s = nearbyC2LynxPresenter;
        group.LIZLLL(nearbyC2LynxPresenter);
        NearbyC2FeedbackPresent nearbyC2FeedbackPresent = new NearbyC2FeedbackPresent(this, this);
        nearbyC2FeedbackPresent.o = new ALambdaS638S0200000_23(this, nearbyC2FeedbackPresent, 0);
        group.LIZLLL(nearbyC2FeedbackPresent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0boN, android.view.View$OnLayoutChangeListener] */
    public C991940boL(AbsCard mDisplayListener, final View itemView, final C985910bec vhContext, int i) {
        super(itemView, vhContext, mDisplayListener);
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.r = i;
        ?? r0 = new View.OnLayoutChangeListener() { // from class: X.0boN
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                NearbyC2LynxPresenter nearbyC2LynxPresenter;
                final int childLayoutPosition;
                int i10 = i9 - i7;
                int i11 = i5 - i3;
                if (i10 != 0 && i11 != i10) {
                    C991940boL c991940boL = this.a;
                    if (c991940boL.f2773t) {
                        c991940boL.f2773t = false;
                        try {
                            final RecyclerView recyclerView = vhContext.LJIIIIZZ;
                            if (recyclerView != null) {
                                View view2 = itemView;
                                Integer num = c991940boL.c;
                                if (num != null) {
                                    childLayoutPosition = num.intValue();
                                } else {
                                    childLayoutPosition = recyclerView.getChildLayoutPosition(view2);
                                }
                                if (!recyclerView.isComputingLayout() && recyclerView.getScrollState() == 0) {
                                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                                    if (adapter != null) {
                                        adapter.notifyItemChanged(childLayoutPosition, "payload_lynx_card_size_change");
                                    }
                                    recyclerView.invalidateItemDecorations();
                                } else {
                                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0boW
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                                            if (adapter2 != null) {
                                                adapter2.notifyItemChanged(childLayoutPosition, "payload_lynx_card_size_change");
                                            }
                                            recyclerView.invalidateItemDecorations();
                                        }
                                    });
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.hol.NearbyC2LynxViewHolder$1", "onLayoutChange", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                }
                if (i11 > 0) {
                    Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
                    if (!NearbyC2FeedPreRenderExp.LJIIIZ && (nearbyC2LynxPresenter = this.a.s) != null) {
                        nearbyC2LynxPresenter.LJJIIJ(i11);
                    }
                }
            }
        };
        this.u = r0;
        itemView.addOnLayoutChangeListener(r0);
    }
}
