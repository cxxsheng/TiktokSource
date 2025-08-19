package com.bytedance.android.ec.common.impl.sku.module;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.module.SafeguardModeModule;
import com.bytedance.android.ec.common.impl.sku.view.SkuContentsLayout;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.sku.ContentInfo;
import com.bytedance.android.ec.model.sku.SafeguardComponent;
import com.bytedance.android.ec.model.sku.TextObject;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class SafeguardModeModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SafeguardModeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new QFragmentPresenter(fragment) { // from class: X.0DgC
                public SkuViewModel a;
                public TextView b;
                public SkuContentsLayout c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                public final void onBind(QModel qModel) {
                    SafeguardComponent safeguardComponent;
                    List<ContentInfo> contents;
                    List<ContentInfo> headers;
                    ContentInfo contentInfo;
                    TextObject textObject;
                    String text;
                    Typeface typeface;
                    this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
                    this.b = (TextView) getQuery().find(R.id._2_s_res_0x7f0abe28).view();
                    this.c = (SkuContentsLayout) getQuery().find(R.id.pr__res_0x7f0a68ee).view();
                    SkuViewModel skuViewModel = this.a;
                    SkuViewModel skuViewModel2 = null;
                    if (skuViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel = null;
                    }
                    SkuInfoVO value = skuViewModel.a.getValue();
                    if (value != null) {
                        safeguardComponent = value.getSafeguardComponent();
                    } else {
                        safeguardComponent = null;
                    }
                    if (safeguardComponent != null && (headers = safeguardComponent.getHeaders()) != null && (contentInfo = (ContentInfo) CollectionsKt___CollectionsKt.firstOrNull((List) headers)) != null && (textObject = contentInfo.getTextObject()) != null && (text = textObject.getText()) != null) {
                        TextView textView = this.b;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("header");
                            textView = null;
                        }
                        textView.setText(text);
                        String fontColor = textObject.getFontColor();
                        if (fontColor != null) {
                            try {
                                TextView textView2 = this.b;
                                if (textView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("header");
                                    textView2 = null;
                                }
                                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.pre.saf27", "inheav", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        Integer fontSize = textObject.getFontSize();
                        if (fontSize != null) {
                            int iIntValue = fontSize.intValue();
                            TextView textView3 = this.b;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("header");
                                textView3 = null;
                            }
                            textView3.setTextSize(iIntValue);
                        }
                        Boolean bold = textObject.getBold();
                        if (bold != null) {
                            boolean zBooleanValue = bold.booleanValue();
                            TextView textView4 = this.b;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("header");
                                textView4 = null;
                            }
                            if (zBooleanValue) {
                                typeface = Typeface.DEFAULT_BOLD;
                            } else {
                                typeface = Typeface.DEFAULT;
                            }
                            textView4.setTypeface(typeface);
                        }
                        TextView textView5 = this.b;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("header");
                            textView5 = null;
                        }
                        textView5.setGravity(16);
                    }
                    if (safeguardComponent != null && (contents = safeguardComponent.getContents()) != null) {
                        TextView textView6 = this.b;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("header");
                            textView6 = null;
                        }
                        textView6.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                        TextView textView7 = this.b;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("header");
                            textView7 = null;
                        }
                        int screenWidth = (((ScreenUtils.getScreenWidth(getQContext().context()) - textView7.getMeasuredWidth()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        SkuContentsLayout skuContentsLayout = this.c;
                        if (skuContentsLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contents");
                            skuContentsLayout = null;
                        }
                        SkuViewModel skuViewModel3 = this.a;
                        if (skuViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            skuViewModel2 = skuViewModel3;
                        }
                        skuContentsLayout.LIZ(contents, screenWidth, skuViewModel2);
                        return;
                    }
                    getQContext().getUiManager().setVisibility(SafeguardModeModule.class, 8);
                }
            };
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeguardModeModule(View rootView) {
        super(R.id.i6__res_0x7f0a3ebe);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
