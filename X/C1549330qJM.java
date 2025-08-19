package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.views.BulletLoadView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549330qJM extends BaseBulletService implements IViewService {
    public static final C1549330qJM a = new C1549330qJM();

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final ILoadingView createLoadingView(Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return new BulletLoadView(context, null, 6, 0);
    }

    @Override // com.bytedance.ies.bullet.service.base.IViewService
    public final IErrorView createErrorView(final Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual("popup", type)) {
            return new C2257508mA(context);
        }
        final DmtStatusView dmtStatusView = new DmtStatusView(context);
        final DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        if (TiktokSkinHelper.isNightMode()) {
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        } else {
            dmtStatusView.setForceLightTheme(Boolean.TRUE);
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060005));
        }
        return new IErrorView() { // from class: X.08mH
            @Override // com.bytedance.ies.bullet.service.base.IErrorView
            public final void hide() {
                IErrorView.DefaultImpls.hide(this);
            }

            @Override // com.bytedance.ies.bullet.service.base.IErrorView
            public final void show() {
                IErrorView.DefaultImpls.show(this);
            }

            @Override // com.bytedance.ies.bullet.service.base.IErrorView
            public final View getView(Function0<Unit> function0, Function0<Unit> function02) {
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                builder.LIZLLL(R.drawable.__res_0x7f0840bf);
                builder.title(R.string.__res_0x7f110274);
                builder.desc(R.string.__res_0x7f110273);
                builder.button(ButtonStyle.BORDER, R.string.__res_0x7f110272, new ACListenerS40S0100000_2(function02, 4575));
                dmtDefaultView.setStatus(builder.build());
                dmtDefaultView.setVisibility(0);
                return dmtStatusView;
            }
        };
    }
}
