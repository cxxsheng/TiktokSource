package com.bytedance.android.ec.store.sortbar;

import X.C363000E4x;
import X.C597300NOb;
import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class HorizonFilterItemPresenter extends QFragmentPresenter {
    public final Function1<QModel, Unit> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C597300NOb c597300NOb;
        if ((qModel instanceof C597300NOb) && (c597300NOb = (C597300NOb) qModel) != null) {
            ((TextView) this.c.getValue()).setText(c597300NOb.LIZIZ());
            this.e = c597300NOb.c;
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (this.e) {
                ((TextView) this.c.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060b46));
                gradientDrawable.setStroke(RangesKt___RangesKt.coerceAtLeast(ECDensityUtil.INSTANCE.getDp(Double.valueOf(0.5d)), 1), C363000E4x.LIZLLL(R.color.__res_0x7f060b46, getQContext().context()));
                gradientDrawable.setColor(C363000E4x.LIZLLL(R.color.__res_0x7f060b48, getQContext().context()));
            } else {
                ((TextView) this.c.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060b24));
                gradientDrawable.setColor(C363000E4x.LIZLLL(R.color.__res_0x7f060b47, getQContext().context()));
            }
            gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(4));
            View view = (View) this.d.getValue();
            Intrinsics.checkNotNullParameter(view, "<this>");
            view.setBackground(gradientDrawable);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS16S0200000_2(this, c597300NOb, 9));
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b741019.c902181", null);
            btmItemBuilder.withPageFinder(PageFinder.via(getFragment()));
            String strObtainEventBtmParams = btmItemBuilder.obtainEventBtmParams();
            if (!CollectionsKt___CollectionsKt.contains(((ShopAggregatePageProductViewModel) this.b.getValue()).j, c597300NOb.LIZ())) {
                String strLIZ = c597300NOb.LIZ();
                if (strLIZ != null) {
                    ((ShopAggregatePageProductViewModel) this.b.getValue()).j.add(strLIZ);
                }
                ((BaseViewModel) this.b.getValue()).doEventAction("store_discount_filter_button_show", TuplesKt.to("activity_id", c597300NOb.LIZ()), TuplesKt.to("name", c597300NOb.LIZIZ()), TuplesKt.to("btm_id", strObtainEventBtmParams));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HorizonFilterItemPresenter(Fragment fragment, Function1<? super QModel, Unit> function1) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = function1;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 63));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 61));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 62));
    }
}
