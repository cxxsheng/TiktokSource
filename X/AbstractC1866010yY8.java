package X;

import Y.ACallableS18S0100100_36;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yY8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1866010yY8 extends CommonPageFragment implements IMPadComponent {
    public long c = -1;
    public Object d;

    public String AV() {
        return null;
    }

    public boolean BV() {
        return false;
    }

    public abstract String CV();

    public String EV() {
        return null;
    }

    public String FV() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public final float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public final PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public final Object getPointer() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/chat/ImAnalyzedFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImAnalyzedFragment";
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    public String uV() {
        return null;
    }

    public String vV() {
        return null;
    }

    public String wV() {
        return null;
    }

    public String xV() {
        return null;
    }

    public String zV() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public final Object getHandle() {
        return this.d;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadTopBarDialogAdapter;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return C1843260xxR.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    public final void GV() {
        this.c = System.currentTimeMillis();
        C1866390yYk.LIZ(getContext(), CV(), vV());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (getUserVisibleHint() && !BV()) {
            HV();
        }
    }

    public final void HV() {
        String pageTag = CV();
        Intrinsics.checkNotNullParameter(pageTag, "pageTag");
        if (Intrinsics.areEqual(C1866390yYk.LIZJ, pageTag)) {
            PthreadTimer pthreadTimer = C1866390yYk.LIZIZ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            C1866390yYk.LIZJ = null;
        }
        if (this.c != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                Task.call(new ACallableS18S0100100_36(jCurrentTimeMillis, this, 1), C1866710yZG.LIZ());
            }
            this.c = -1L;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getActivity() instanceof BaseImSlideActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity");
            ((BaseImSlideActivity) activity).setReportsStayTime(false);
        }
        if (getUserVisibleHint() && !BV()) {
            GV();
        }
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public final void setHandle(Object obj) {
        this.d = obj;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PlatformAbility.LIZIZ.getPad().LJIIL(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        setUserVisibleHint(!z);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!BV()) {
            if (getUserVisibleHint()) {
                C1866040yYB.LIZ(CV());
                GV();
            } else {
                C1866040yYB.LIZIZ(CV());
                HV();
            }
        }
    }
}
