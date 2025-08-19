package com.bytedance.android.gamecp.business.comment.adapter;

import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1162204Zt;
import Y.AConsumerS126S0100000_39;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.view.GamePromoteCommonRatingBar;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteCommentDetailBarViewHolder extends RecyclerView.ViewHolder {
    public final Function2<String, String, Unit> a;
    public final TextView b;
    public final TextView c;
    public final GamePromoteCommonRatingBar d;
    public final View e;
    public final GamePromoteCommentViewModel f;
    public String g;

    public final void h2() {
        this.itemView.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = 0;
        marginLayoutParams.width = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
    }

    public final void i2() {
        this.itemView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = -2;
        marginLayoutParams.width = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
    }

    public final void k2() {
        InterfaceC1162204Zt<Double> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
        String value;
        InterfaceC1162204Zt<Double> interfaceC1162204ZtDl12;
        GamePromoteCommentViewModel gamePromoteCommentViewModel = this.f;
        TextView textView = this.b;
        GamePromoteCommonRatingBar gamePromoteCommonRatingBar = this.d;
        Double value2 = null;
        if (gamePromoteCommentViewModel != null && (interfaceC1162204ZtDl12 = gamePromoteCommentViewModel.dl1()) != null) {
            value2 = interfaceC1162204ZtDl12.getValue();
        }
        int iDoubleValue = 0;
        if (Intrinsics.areEqual(value2, 0.0d)) {
            if (gamePromoteCommonRatingBar != null) {
                gamePromoteCommonRatingBar.setProgress(0);
            }
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11981a);
            }
            if (gamePromoteCommentViewModel != null && (interfaceC1162204ZtCl1 = gamePromoteCommentViewModel.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && value.length() > 0 && textView != null) {
                textView.setText(value);
                return;
            }
            return;
        }
        if (gamePromoteCommonRatingBar != null) {
            if (gamePromoteCommentViewModel != null && (interfaceC1162204ZtDl1 = gamePromoteCommentViewModel.dl1()) != null) {
                iDoubleValue = (int) (interfaceC1162204ZtDl1.getValue().doubleValue() * 10);
            }
            gamePromoteCommonRatingBar.setProgress(iDoubleValue);
        }
        if (textView == null) {
            return;
        }
        textView.setText(R.string.__res_0x7f119884);
    }

    public final void j2(CompositeDisposable compositeDisposable) {
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        Observable<Boolean> observableOnValueChanged;
        if (compositeDisposable != null && (gamePromoteCommentViewModel = this.f) != null && (interfaceC1162204ZtEl1 = gamePromoteCommentViewModel.el1()) != null && (observableOnValueChanged = interfaceC1162204ZtEl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 16), 8));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GamePromoteCommentDetailBarViewHolder(View itemView, Function2<? super String, ? super String, Unit> function2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = function2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2hb_res_0x7f0ab930);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ve0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (GamePromoteCommonRatingBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._35n_res_0x7f0ac358);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(GamePromoteCommentViewModel.class);
        this.f = (GamePromoteCommentViewModel) (c1627510sLSLJFF instanceof GamePromoteCommentViewModel ? c1627510sLSLJFF : null);
    }
}
