package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;

/* renamed from: X.08kX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2247408kX<T> extends AmeBaseFragment implements Observer<C09BC> {
    public C1318760kJT c;

    public abstract int getLayoutId();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/arch/BaseListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BaseListFragment";
    }

    public abstract void initData();

    public abstract C033P uV();

    public abstract String vV();

    public abstract String wV();

    public abstract String xV();

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(C09BC c09bc) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.c == null) {
            this.c = C1318760kJT.Yk1(ViewModelProviders.of(this), this);
        }
        if (!TextUtils.isEmpty(wV())) {
            this.c.al1(wV(), this, false);
        }
        if (!TextUtils.isEmpty(xV())) {
            this.c.al1(xV(), this, false);
        }
        if (!TextUtils.isEmpty(vV())) {
            this.c.al1(vV(), this, false);
        }
        uV();
        initData();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, getLayoutId(), viewGroup, false);
    }
}
