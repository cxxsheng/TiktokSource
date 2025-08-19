package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yY3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865960yY3 extends C1865950yY2 implements InterfaceC1866060yYD {
    @Override // X.InterfaceC1866060yYD
    public final void Ow() {
    }

    @Override // X.InterfaceC1866060yYD
    public final void WC(boolean z) {
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/session/rips/MessagesFragment3Fake";
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MessagesFragment3Fake";
    }

    @Override // X.InterfaceC1866060yYD
    public final void lI() {
    }

    @Override // X.InterfaceC1866060yYD
    public final void lg(String messageTabName) {
        Intrinsics.checkNotNullParameter(messageTabName, "messageTabName");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "onActivityResult", "fragment"));
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
    }

    @Override // X.InterfaceC1866060yYD
    public final void pn() {
    }

    @Override // X.InterfaceC1866060yYD
    public final void rP() {
    }

    @Override // X.InterfaceC1866060yYD
    public final void HA(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bfc, viewGroup, false);
    }
}
