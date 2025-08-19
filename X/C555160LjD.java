package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555160LjD extends PadBaseFragment implements InterfaceC202384140t {
    public boolean n;
    public DmtStatusView o;

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final int getLayoutResId() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/campaign/PadCampaignErrorFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadCampaignErrorFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "pad_campaign_error";
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        Task.delay(500L).continueWithTask((Continuation<Void, Task<TContinuationResult>>) new Continuation() { // from class: X.0LjE
            @Override // bolts.Continuation
            public final Object then(Task task) {
                EventBusWrapper.post(new C20222813xn());
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Drawable nightDrawable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.n = true;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup viewGroup = (ViewGroup) view;
        if (this.o == null && this.n && getContext() != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DmtStatusView dmtStatusView = new DmtStatusView(contextRequireContext);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(contextRequireContext);
            String string = contextRequireContext.getString(R.string.__res_0x7f1165de);
            String string2 = contextRequireContext.getString(R.string.__res_0x7f1165dd);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            Context context = getContext();
            if (context != null) {
                nightDrawable = ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf);
            } else {
                nightDrawable = null;
            }
            builder.placeHolderDrawable(nightDrawable);
            builder.LJFF(string);
            builder.LIZJ(string2);
            builder.needLimitedRefreshWhenFestival();
            builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
            builderCreateDefaultBuilder.setColorMode(1);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.setUseScreenHeight(contextRequireContext.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            this.o = dmtStatusView;
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(requireContext().getResources(), R.color.TextReverse));
        }
        viewGroup.addView(this.o, layoutParams);
        DmtStatusView dmtStatusView2 = this.o;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showError();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2041, viewGroup, false);
    }
}
