package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder;

import X.C0XNL;
import X.C1457080nuZ;
import X.C1458190nwM;
import X.C1458250nwS;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1458260nwT;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.ui.GameMsgLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GiftPanelHolderV3 extends ConstraintLayout implements InterfaceC1458260nwT {
    public final Lazy a;
    public final Lazy b;
    public final C1457080nuZ c;
    public final CompositeDisposable d;

    @Override // X.InterfaceC1458260nwT
    public final List<View> e1() {
        return null;
    }

    @Override // android.view.View, X.InterfaceC1458260nwT
    public View getRootView() {
        return this;
    }

    @Override // X.InterfaceC1458260nwT
    public RecyclerView.ViewHolder getViewHolder() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public MenuType getType() {
        return MenuType.GIFT;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView LLLLII() {
        return getRecyclerView();
    }

    public final TextView getEmptyView() {
        return (TextView) this.b.getValue();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.a.getValue();
    }

    @Override // X.InterfaceC1458260nwT
    public final void onHide() {
        FloatWindowDebugLog.LIZIZ("GiftPanelHolder", "onHide");
        this.d.clear();
    }

    @Override // X.InterfaceC1458260nwT
    public final void bind() {
        getRecyclerView().setLayoutManager(new GameMsgLinearLayoutManager(getContext()));
        getRecyclerView().setItemAnimator(null);
        RecyclerView recyclerView = getRecyclerView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setAdapter(new C1458190nwM(context, this.c.kl1().getValue()));
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2.getItemDecorationCount() == 0) {
            recyclerView2.addItemDecoration(new C1458250nwS(C1621630sBy.LIZJ(3.0f)));
        }
        getEmptyView().setText("暂无礼物");
        getEmptyView().setVisibility(0);
        getRecyclerView().setVisibility(8);
        setVisibility(8);
    }

    @Override // X.InterfaceC1458260nwT
    public final void onShow() {
        FloatWindowDebugLog.LIZIZ("GiftPanelHolder", "onShow");
        this.c.el1().setValue(getRecyclerView());
        int size = this.c.kl1().getValue().size();
        if (size != 0) {
            getEmptyView().setVisibility(8);
            getRecyclerView().setVisibility(0);
        }
        RecyclerView.Adapter adapter = getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        getRecyclerView().smoothScrollToPosition(size - 1);
        RxUtilKt.LIZIZ(this.c.nl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 50), 41)), this.d);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.hol.GiftPanelHolderV3", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_holder_GiftPanelHolderV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftPanelHolderV3(FragmentActivity context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c0b, this, true);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 19));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 18));
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.c = (C1457080nuZ) c1627510sLSLJFF;
        this.d = new CompositeDisposable();
    }
}
