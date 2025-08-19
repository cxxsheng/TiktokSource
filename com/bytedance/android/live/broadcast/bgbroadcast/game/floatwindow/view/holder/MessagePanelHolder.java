package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder;

import X.C1457080nuZ;
import X.C1458180nwL;
import X.C1458250nwS;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1458260nwT;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.ui.GameMsgLinearLayoutManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MessagePanelHolder extends RecyclerView.ViewHolder implements InterfaceC1458260nwT {
    public final Context a;
    public final View b;
    public final RecyclerView c;
    public final TextView d;
    public final C1457080nuZ e;
    public final CompositeDisposable f;

    @Override // X.InterfaceC1458260nwT
    public final List<View> e1() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView.ViewHolder getViewHolder() {
        return this;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView LLLLII() {
        return this.c;
    }

    @Override // X.InterfaceC1458260nwT
    public final View getRootView() {
        return this.b;
    }

    @Override // X.InterfaceC1458260nwT
    public final MenuType getType() {
        return MenuType.MESSAGE;
    }

    @Override // X.InterfaceC1458260nwT
    public final void onHide() {
        FloatWindowDebugLog.LIZIZ("MessagePanelHolder", "onHide");
        this.f.clear();
    }

    @Override // X.InterfaceC1458260nwT
    public final void bind() {
        this.c.setLayoutManager(new GameMsgLinearLayoutManager(this.a));
        this.c.setItemAnimator(null);
        this.c.setAdapter(new C1458180nwL(this.a, this.e.ml1().getValue()));
        this.c.addItemDecoration(new C1458250nwS(C1621630sBy.LIZJ(3.0f)));
        this.d.setText("暂无消息");
        this.d.setVisibility(0);
        this.c.setVisibility(8);
    }

    @Override // X.InterfaceC1458260nwT
    public final void onShow() {
        FloatWindowDebugLog.LIZIZ("MessagePanelHolder", "onShow");
        int size = this.e.ml1().getValue().size();
        if (size != 0) {
            this.d.setVisibility(8);
            this.c.setVisibility(0);
        }
        RecyclerView.Adapter adapter = this.c.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.c.smoothScrollToPosition(size - 1);
        this.e.il1().setValue(Long.valueOf(size));
        RxUtilKt.LIZIZ(this.e.nl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 51), 42)), this.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessagePanelHolder(FragmentActivity context, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = context;
        this.b = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._18p_res_0x7f0ab734);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.e = (C1457080nuZ) c1627510sLSLJFF;
        this.f = new CompositeDisposable();
    }
}
