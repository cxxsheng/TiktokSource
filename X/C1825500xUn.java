package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcherController;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.page.adapter.CategoryGenericEffectAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS49S0001000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825500xUn extends CategoryGenericEffectAdapter {
    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final BaseStickerViewHolder<GenericEffectPanelModel> LLLLLJLJLL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0RWZ(parent, 11);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final BaseStickerViewHolder<GenericEffectPanelModel> LLLLLJIL(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e22, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new BaseStickerViewHolder<GenericEffectPanelModel>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0xV5
            public final View a;
            public final View b;
            public final TextView c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_t_res_0x7f0a5325);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_v);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
            public final void bindDataActual(GenericEffectPanelModel genericEffectPanelModel, int i) {
                GenericEffectPanelModel data = genericEffectPanelModel;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data instanceof C1825690xV6) {
                    ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    C1825690xV6 c1825690xV6 = (C1825690xV6) data;
                    Integer num = c1825690xV6.LJIIJ;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        this.c.setVisibility(0);
                        this.c.setText(this.a.getContext().getText(iIntValue));
                    } else {
                        this.c.setVisibility(8);
                    }
                    LiveDataWrapper.STATUS status = c1825690xV6.LJIIIZ;
                    LiveDataWrapper.STATUS status2 = LiveDataWrapper.STATUS.LOADING;
                    if (status != status2 && status != LiveDataWrapper.STATUS.ERROR) {
                        marginLayoutParams.width = -1;
                        marginLayoutParams.height = -2;
                        marginLayoutParams.bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                        this.b.setVisibility(8);
                        return;
                    }
                    marginLayoutParams.width = -1;
                    marginLayoutParams.height = C427150GiE.LIZ(56.0d);
                    marginLayoutParams.bottomMargin = C427150GiE.LIZ(10.0d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                    if (c1825690xV6.LJIIIZ == status2) {
                        this.b.setVisibility(0);
                    } else {
                        this.b.setVisibility(8);
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    /* renamed from: LLLLLLLLLL, reason: merged with bridge method [inline-methods] */
    public final GenericEffectPanelModel getItem(int i) {
        if (i == getItemCount() - 1) {
            return (GenericEffectPanelModel) this.f;
        }
        return (GenericEffectPanelModel) super.getItem(i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final boolean LLLLL(int i) {
        String str;
        if (!super.LLLLL(i)) {
            GenericEffectPanelModel item = getItem(i);
            String str2 = null;
            if (item != null) {
                str = item.LIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "title_favorite_sticker")) {
                GenericEffectPanelModel item2 = getItem(i);
                if (item2 != null) {
                    str2 = item2.LIZ;
                }
                if (!Intrinsics.areEqual(str2, "title_used_sticker")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.adapter.CategoryGenericEffectAdapter
    public final void LLLLLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        final ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 545);
        registry.LIZ(new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectAdapter$registerTitle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return aLambdaS920S0100000_36.invoke(Integer.valueOf(num.intValue()));
            }
        }, new ALambdaS49S0001000_36(R.string.__res_0x7f115b95, 2));
        final ALambdaS920S0100000_36 aLambdaS920S0100000_362 = new ALambdaS920S0100000_36(this, 546);
        registry.LIZ(new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectAdapter$registerTitle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return aLambdaS920S0100000_362.invoke(Integer.valueOf(num.intValue()));
            }
        }, new ALambdaS49S0001000_36(R.string.__res_0x7f1173af, 2));
        super.LLLLLLLLL(registry);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1825500xUn(IGenericEffectDataManager stickerDataManager, FavoriteGenericEffectViewModel listViewModel, C1825290xUS listViewConfigure, AutoUseGenericEffectMatcherController autoUseGenericEffectMatcherController, GenericEffectPanelActions genericEffectPanelActions, GenericEffectDependency$Optional optionalDependency, GenericEffectCategoryModel genericEffectCategoryModel) {
        super(stickerDataManager, listViewModel, listViewConfigure, autoUseGenericEffectMatcherController, genericEffectPanelActions, optionalDependency, genericEffectCategoryModel, UserPublishActiveness.INVALID_VALUE);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
    }
}
