package X;

import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorFixAnimationExperiment;
import com.ss.android.ugc.aweme.profile.experiment.ProfileRelationManageMoreBtnShow;
import com.ss.android.ugc.aweme.profile.experiment.ProfileRelationManageOptimizeEnable;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ZE, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZE extends C10ZK {
    public FrameLayout h;
    public final int i = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f07096f);

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderFunctionMoreOptionOther";
    }

    @Override // X.C10ZK
    public final void LJLIIIL() {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.h;
    }

    @Override // X.C10ZK
    public final List<TextView> LJJLJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C10ZK
    public final boolean canShow() {
        C10ZG c10zg;
        if (((Boolean) ProfileFunctionAreaRefactorFixAnimationExperiment.LIZ.getValue()).booleanValue() && (c10zg = (C10ZG) LJJIJ(C10ZG.class)) != null && !c10zg.f3929m) {
            return false;
        }
        Lazy lazy = ProfileRelationManageMoreBtnShow.LIZ;
        if (ProfileRelationManageMoreBtnShow.LIZ() && !ProfileRelationManageOptimizeEnable.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C10ZK
    public final void LJLI(float f) {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            PandaViewUtils.LJIILL(frameLayout, (int) (f * this.i));
        }
    }

    @Override // X.C10ZK
    public final void LJLIIL(boolean z) {
        if (z) {
            FrameLayout frameLayout = this.h;
            Lazy lazy = PandaViewUtils.LIZ;
            ViewUtils.LJIILLIIL(frameLayout);
        } else {
            FrameLayout frameLayout2 = this.h;
            Lazy lazy2 = PandaViewUtils.LIZ;
            ViewUtils.LJ(frameLayout2);
        }
        this.g = z;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vw4);
        } else {
            frameLayout = null;
        }
        this.h = frameLayout;
        if (this.f) {
            if (frameLayout != null) {
                Context context = C19308710Ze.LIZ;
                frameLayout.setBackgroundResource(R.drawable.__res_0x7f084edc);
            }
        } else if (frameLayout != null) {
            frameLayout.setBackgroundResource(C19308710Ze.LIZLLL());
        }
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS54S0100000_17(this, 38));
        }
        return this.h;
    }
}
