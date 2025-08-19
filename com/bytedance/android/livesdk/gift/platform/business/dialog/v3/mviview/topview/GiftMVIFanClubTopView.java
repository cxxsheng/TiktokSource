package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1621630sBy;
import X.C1635900sYz;
import X.C1646450sq0;
import X.C1651330sxs;
import X.C17MI;
import X.C17X1;
import X.C17X2;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1162204Zt;
import X.InterfaceC1614080rzn;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopEmptyState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIFanClubTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopEmptyState, GiftAction> {
    public final DataCenter LJIIL;
    public HSImageView LJIILIIL;
    public ImageView LJIILJJIL;
    public RelativeLayout LJIILL;
    public ImageView LJIILLIIL;
    public TextView LJIIZILJ;
    public TextView LJIJ;
    public TextView LJIJI;
    public final C1651330sxs LJIJJ;
    public final InterfaceC1614080rzn LJIJJLI;
    public final CompositeDisposable LJIL;
    public C17MI LJJ;
    public ViewGroup LJJI;
    public ConstraintLayout LJJIFFI;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3c29;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        this.LJIL.dispose();
        ViewGroup viewGroup = this.LJJI;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        C17MI c17mi = this.LJJ;
        if (c17mi != null) {
            c17mi.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028d  */
    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIFanClubTopView.LJIILLIIL():void");
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(66);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState state) {
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIFanClubTopView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIL = dataCenter;
        this.LJIJJ = (C1651330sxs) C1646450sq0.LJIILLIIL.getValue(null, C1646450sq0.LIZ[15]);
        this.LJIJJLI = C1635900sYz.LIZJ();
        this.LJIL = new CompositeDisposable();
    }

    public final void LJIJI(Integer num, String str, String str2) {
        int i;
        InterfaceC1162204Zt<? extends C17X2> profile;
        C17X2 value;
        C17X1 c17x1;
        TextView textView;
        TextView textView2;
        if (str != null && (textView2 = this.LJIJI) != null) {
            textView2.setText(str);
        }
        if (str2 != null && (textView = this.LJIJ) != null) {
            textView.setText(str2);
        }
        if (num != null) {
            num.intValue();
            ImageView imageView = this.LJIILLIIL;
            if (imageView != null) {
                imageView.setImageResource(num.intValue());
            }
            TextView textView3 = this.LJIIZILJ;
            if (textView3 != null) {
                InterfaceC1614080rzn interfaceC1614080rzn = this.LJIJJLI;
                if (interfaceC1614080rzn != null && (profile = interfaceC1614080rzn.getProfile()) != null && (value = profile.getValue()) != null && (c17x1 = value.LIZ) != null) {
                    i = c17x1.LIZIZ;
                } else {
                    i = 0;
                }
                textView3.setText(String.valueOf(i));
            }
            TextView textView4 = this.LJIJ;
            if (textView4 != null) {
                textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f15));
            }
        }
    }
}
