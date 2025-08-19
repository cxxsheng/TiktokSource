package X;

import io.reactivex.disposables.Disposable;

/* renamed from: X.10FU, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10FU extends C1B2O implements Disposable {
    public final /* synthetic */ C1075160dyZ l = new C1075160dyZ();

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.l.dispose();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/learning/base/BaseFeedFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFeedFragment";
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.l.isDisposed();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        dispose();
        super.onDestroy();
    }
}
