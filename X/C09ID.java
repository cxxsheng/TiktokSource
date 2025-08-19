package X;

import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ID, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09ID extends CommonPageFragment {
    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad/PadRelatedVideoEmptyFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadRelatedVideoEmptyFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtDefaultView dmtDefaultView = (DmtDefaultView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vv2);
        if (dmtDefaultView != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f11752f);
            builder.desc(R.string.__res_0x7f117530);
            builder.LIZ(ButtonStyle.SOLID, "登录", new ACListenerS16S0200000_2(view, this, 2));
            dmtDefaultView.setStatus(builder.build());
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c5e, viewGroup, false);
    }
}
