package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.component.common.RootUIModule;
import com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0dyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1075090dyS extends ChainLifecycleFragment implements InterfaceC1071550dsk {
    public final QUIManager d = new QUIManager();

    public abstract int getLayoutId();

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/category/component/fragment/QuickFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "QuickFragment";
    }

    public List<QUIModule> subModules() {
        return null;
    }

    public QIPresenter uN() {
        return null;
    }

    public abstract C895710YyE vV();

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        this.d.unbind(RootUIModule.class);
        super.onDestroyView();
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d.bind(RootUIModule.class, vV());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        QUIManager qUIManager = this.d;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RootUIModule rootUIModule = new RootUIModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(rootUIModule, contextRequireContext, this, true);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
