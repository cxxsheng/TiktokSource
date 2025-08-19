package X;

import android.os.Bundle;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;

/* renamed from: X.0yY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1865950yY2 extends AbstractC1866010yY8 {
    @Override // X.AbstractC1866010yY8
    public String CV() {
        return "message_list";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/message2/BaseIMMessagesFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseIMMessagesFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        PlatformAbility.LIZIZ.getFrontier().LJFF(getContext());
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DefaultFlavorService.LIZIZ().LJIJJ();
    }

    @Override // X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        DefaultFlavorService.LIZIZ().LJIIZILJ(z);
    }
}
