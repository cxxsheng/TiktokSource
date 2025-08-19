package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;

/* renamed from: X.0l5D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1348360l5D extends AbstractC828950WXa {
    @Override // X.AbstractC828950WXa
    public final String getEnterFrom() {
        return "teen_mode_message_tab";
    }

    @Override // X.AbstractC828950WXa, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/follow/ui/TeenagerMessagesFragment";
    }

    @Override // X.AbstractC828950WXa, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenagerMessagesFragment";
    }

    @Override // X.AbstractC828950WXa
    public final int uV() {
        return R.string.__res_0x7f118a7f;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            Feed0VVManagerUtils.LIZLLL(PAGE.NOTICE);
        }
    }
}
