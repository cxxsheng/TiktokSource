package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kBD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1313640kBD extends AbstractC1314610kCm implements InterfaceC1313670kBG {
    public DmtStatusView d;
    public TeenagerModePresenter e;
    public String f;

    public abstract void CV();

    @Override // X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockCheckFragment";
    }

    @Override // X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TimeLockCheckFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        TeenagerModePresenter teenagerModePresenter = this.e;
        if (teenagerModePresenter != null) {
            teenagerModePresenter.LIZJ = null;
        }
    }

    public void onFailed() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.d) != null) {
            dmtStatusView.reset();
        }
        this.c.setText((CharSequence) null);
    }

    public void onSuccess() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.d) != null) {
            dmtStatusView.reset();
        }
        CV();
    }

    @Override // X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.d = dmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        }
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        this.e = teenagerModePresenter;
        teenagerModePresenter.LIZJ = this;
    }

    public final void BV(Integer num, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            DmtStatusView dmtStatusView = this.d;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            TeenagerModePresenter teenagerModePresenter = this.e;
            if (teenagerModePresenter != null) {
                if (str == null) {
                    str = "";
                }
                teenagerModePresenter.LIZ(num, str, str2);
            }
        }
    }
}
