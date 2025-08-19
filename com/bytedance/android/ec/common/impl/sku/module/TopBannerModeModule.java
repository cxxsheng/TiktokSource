package com.bytedance.android.ec.common.impl.sku.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.module.TopBannerModeModule;
import com.bytedance.android.ec.common.impl.sku.view.SkuContentsLayout;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopBannerModeModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TopBannerModeModule";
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
            return new QFragmentPresenter(fragment) { // from class: X.0DgB
                public SkuViewModel a;
                public LinearLayout b;
                public SkuContentsLayout c;
                public final C348070Ddy d;

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                public final void onUnBind() {
                    super.onUnBind();
                    HalfPageFloatContainerManager.INSTANCE.removeContainerListener(this.d);
                    ECLogService.INSTANCE.tag("TopBannerModePresenter").i("onUnBind");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ddy] */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    this.d = new IHalfPageFloatContainerListener() { // from class: X.0Ddy
                        @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
                        public final void showResult(boolean z) {
                            if (z) {
                                getQContext().getUiManager().setVisibility(TopBannerModeModule.class, 0);
                            } else {
                                getQContext().getUiManager().setVisibility(TopBannerModeModule.class, 8);
                            }
                        }
                    };
                }

                /* JADX WARN: Removed duplicated region for block: B:54:0x0165  */
                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r14) {
                    /*
                        Method dump skipped, instructions count: 391
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C349440DgB.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
                }
            };
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopBannerModeModule(View rootView) {
        super(R.id.i7b);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
