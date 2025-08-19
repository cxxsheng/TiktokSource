package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Brb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305560Brb extends EzFooterViewHolder {
    public DuxTextView c;
    public DuxTextView d;
    public View e;
    public DoubleColorBallAnimationView f;

    public C305560Brb() {
        super(R.layout.__res_0x7f0d3535, false);
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void i2() {
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.d;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.f;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.stopAnimate();
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void k2() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(0);
        }
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.d;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.f;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.startAnimate();
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void j2(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
            }
            DuxTextView duxTextView2 = this.d;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.f;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.stopAnimate();
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.d;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(0);
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DuxTextView duxTextView4 = this.c;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.f;
        if (doubleColorBallAnimationView2 == null) {
            return;
        }
        doubleColorBallAnimationView2.stopAnimate();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.error_view);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.loading_view);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f83);
        this.f = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ezm);
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS43S0100000_6(this, 342));
        }
    }
}
