package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.BaseViewService;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0q8Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542640q8Z extends BaseViewService {
    public C1543390q9m a;

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final IErrorView createErrorView(Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Context applicationContext = null;
        if (this.a == null) {
            return null;
        }
        IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZ(IAppContextDepend.class);
        if (iAppContextDepend != null) {
            applicationContext = iAppContextDepend.getApplicationContext();
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(applicationContext, 2.0f));
        layoutParams.gravity = 48;
        return layoutParams;
    }

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final ILoadingView createLoadingView(Context context, String type) {
        Boolean boolValueOf;
        final View viewCreateLoadingView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJJIIJ());
        } else {
            boolValueOf = null;
        }
        if (C0KXG.LIZ(boolValueOf)) {
            C1543390q9m c1543390q9m = new C1543390q9m(context);
            this.a = c1543390q9m;
            return c1543390q9m;
        }
        IAdWebViewDepend iAdWebViewDepend = (IAdWebViewDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdWebViewDepend.class));
        if (iAdWebViewDepend == null || (viewCreateLoadingView = iAdWebViewDepend.createLoadingView(context)) == null) {
            return null;
        }
        return new ILoadingView() { // from class: X.0ptn
            @Override // com.bytedance.ies.bullet.service.base.ILoadingView
            public final View getView() {
                return viewCreateLoadingView;
            }

            @Override // com.bytedance.ies.bullet.service.base.ILoadingView
            public final void hide() {
                ILoadingView.DefaultImpls.hide(this);
            }

            @Override // com.bytedance.ies.bullet.service.base.ILoadingView
            public final void show() {
                ILoadingView.DefaultImpls.show(this);
            }
        };
    }
}
