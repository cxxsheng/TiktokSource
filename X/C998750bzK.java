package X;

import Y.ACListenerS60S0100000_23;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998750bzK extends C09CB {
    public final View d;
    public final View e;
    public final InterfaceC973680bKt f;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2679;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C985090bdI;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(final View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        DuxVacantView duxVacantView = (DuxVacantView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._47k_res_0x7f0ac9f7);
        if (duxVacantView != null) {
            Context context = duxVacantView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxVacantView.setStatusImage(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0816fe));
            duxVacantView.getTitleView().setText(duxVacantView.getContext().getString(R.string.__res_0x7f1161bf));
            duxVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxVacantView.getContext().getResources(), R.color.__res_0x7f0614aa));
            duxVacantView.getDescView().setText(duxVacantView.getContext().getString(R.string.__res_0x7f116176));
            duxVacantView.getDescView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxVacantView.getContext().getResources(), R.color.__res_0x7f0614a9));
            duxVacantView.getBtnView().setText(duxVacantView.getContext().getString(R.string.__res_0x7f1161da));
            duxVacantView.getBtnView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxVacantView.getContext().getResources(), R.color.__res_0x7f0614a8));
            duxVacantView.getBtnView().setBackgroundTintList(AppCompatResources.getColorStateList(duxVacantView.getContext(), R.color.__res_0x7f0609e2));
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.setOnGuideBtnClickListener(new ACListenerS60S0100000_23(this, 14));
        }
        View view = this.e;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0btx
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int height;
                    int i9 = i8 - i6;
                    int i10 = i4 - i2;
                    if (i9 != i10) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLayoutChangeListener oldHeight: ");
                        sb.append(i9);
                        sb.append(" , newHeight: ");
                        sb.append(i10);
                        CrashlyticsWrapper.log("NearbyC2 NearbyC2ErrorCard", StringBuilderCache.release(sb));
                        C998750bzK c998750bzK = this.a;
                        View view3 = itemView;
                        c998750bzK.getClass();
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        int height2 = c998750bzK.d.getHeight();
                        View view4 = c998750bzK.e;
                        if (view4 != null) {
                            height = view4.getHeight();
                        } else {
                            height = 0;
                        }
                        layoutParams.height = height2 - height;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardInvisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardVisiblePercent : visible ");
        sb.append(f);
        CrashlyticsWrapper.log("NearbyC2 NearbyC2ErrorCard", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardVisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardVisiblePercent : visible ");
        sb.append(f);
        CrashlyticsWrapper.log("NearbyC2 NearbyC2ErrorCard", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        int height;
        if (c2ItemViewHolder == null) {
            return;
        }
        View itemView = c2ItemViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        int height2 = this.d.getHeight();
        View view = this.e;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        layoutParams.height = height2 - height;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
    }

    public C998750bzK(View rootView, View view, InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.d = rootView;
        this.e = view;
        this.f = c2Context;
    }
}
