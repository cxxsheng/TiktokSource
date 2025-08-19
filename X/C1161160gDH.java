package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gDH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161160gDH extends BaseBulletService implements IViewService {
    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final IErrorView createErrorView(Context context, String str) {
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getErrorViewLayoutParams(String str) {
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(String str) {
        return IViewService.DefaultImpls.getTitleBarProvider(this, str);
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String str) {
        if (Intrinsics.areEqual("popup", str)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            return layoutParams;
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final ILoadingView createLoadingView(final Context context, String str) {
        if (Intrinsics.areEqual("popup", str)) {
            return new ILoadingView() { // from class: X.0ptm
                @Override // com.bytedance.ies.bullet.service.base.ILoadingView
                public final void hide() {
                    ILoadingView.DefaultImpls.hide(this);
                }

                @Override // com.bytedance.ies.bullet.service.base.ILoadingView
                public final void show() {
                    ILoadingView.DefaultImpls.show(this);
                }

                @Override // com.bytedance.ies.bullet.service.base.ILoadingView
                public final View getView() {
                    return C1543300q9d.LIZIZ(context);
                }
            };
        }
        return null;
    }
}
