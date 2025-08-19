package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187060gt3 extends AbstractC1186690gsS implements InterfaceC1187090gt6 {
    public static final /* synthetic */ int h = 0;
    public final View f;
    public final SmartImageView g;

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        IMExtKt.LJIILJJIL(this.a, 0);
        IMExtKt.setLeftMargin(this.a, 0);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        boolean z;
        IconStruct defaultHeadIcon;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        StyleItem styleItem = renderItem.getStyleItem();
        if (styleItem != null && styleItem.getDefaultHeadIcon() != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(8);
            }
            SmartImageView smartImageView = this.g;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            SmartImageView smartImageView2 = this.g;
            if (smartImageView2 != null) {
                StyleItem styleItem2 = renderItem.getStyleItem();
                if (styleItem2 != null) {
                    defaultHeadIcon = styleItem2.getDefaultHeadIcon();
                } else {
                    defaultHeadIcon = null;
                }
                LJJI(smartImageView2, defaultHeadIcon);
            }
        } else {
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            SmartImageView smartImageView3 = this.g;
            if (smartImageView3 != null) {
                smartImageView3.setVisibility(8);
            }
            View view3 = this.f;
            if (view3 != null) {
                LJJIIZ(view3, renderItem.getWidth(), renderItem.getHeight());
            }
            Integer uiMode = renderItem.getUiMode();
            if (uiMode != null) {
                if (renderItem.getNewStyleWithTab()) {
                    View view4 = this.f;
                    if (view4 != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(8));
                        Context context = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        gradientDrawable.setColor(C1184560gp1.LIZIZ(context, R.color.__res_0x7f0600f2, uiMode.intValue(), false));
                        view4.setBackground(gradientDrawable);
                    }
                } else {
                    View view5 = this.f;
                    if (view5 != null) {
                        Context context2 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        view5.setBackgroundColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f0600f2, uiMode.intValue(), false));
                    }
                }
            }
        }
        LJJIIZ(this.a, renderItem.getWidth(), renderItem.getHeight());
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJI(viewModel, renderItem);
        Integer uiMode = renderItem.getUiMode();
        if (uiMode != null) {
            int iIntValue = uiMode.intValue();
            View view = this.f;
            if (view != null) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.__res_0x7f0600f2, iIntValue, false));
            }
            SmartImageView smartImageView = this.g;
            if (smartImageView != null) {
                Context context2 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                smartImageView.setBackgroundColor(C1184560gp1.LIZIZ(context2, R.color.transparent, iIntValue, false));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187060gt3(View itemView, View view, SmartImageView smartImageView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = view;
        this.g = smartImageView;
    }
}
