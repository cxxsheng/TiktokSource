package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.module.TrustTagsModule;
import com.bytedance.android.ec.core.sku.CommonMarqueeView;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349460DgD extends QFragmentPresenter {
    public SkuViewModel a;
    public CommonMarqueeView b;
    public final C349470DgE c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        HalfPageFloatContainerManager.INSTANCE.removeContainerListener(this.c);
        CommonMarqueeView commonMarqueeView = this.b;
        if (commonMarqueeView != null) {
            commonMarqueeView.setOnViewExposedListener(null);
        }
        CommonMarqueeView commonMarqueeView2 = this.b;
        if (commonMarqueeView2 != null) {
            commonMarqueeView2.LIZLLL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0DgE] */
    public C349460DgD(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = new IHalfPageFloatContainerListener() { // from class: X.0DgE
            @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
            public final void showResult(boolean z) {
                if (z) {
                    this.LIZ.getQContext().getUiManager().setVisibility(TrustTagsModule.class, 0);
                } else {
                    this.LIZ.getQContext().getUiManager().setVisibility(TrustTagsModule.class, 8);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x022b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0125 A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r18) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C349460DgD.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
