package X;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oKE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1472990oKE extends C04YA {
    public boolean c;
    public boolean d;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/openplatform/impl/miniappanchor/choose/page/base/MiniAppChooseBasePagerFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MiniAppChooseBasePagerFragment";
    }

    public abstract void loadData();

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.d = false;
        this.c = false;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && getUserVisibleHint() && this.c && !this.d) {
            loadData();
            this.d = true;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = true;
        if (getUserVisibleHint() && this.c && !this.d) {
            loadData();
            this.d = true;
        }
    }
}
