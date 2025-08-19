package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19384210lp extends UserPandaFragment implements InterfaceC19384410lr {
    public C19384310lq V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f3950X;

    /* renamed from: Y, reason: collision with root package name */
    public String f3951Y;
    public String Z;

    @Override // com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment, com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/core/PadUserPandaFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment, com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadUserPandaFragment";
    }

    @Override // X.InterfaceC19384410lr
    public final void l6() {
    }

    @Override // X.InterfaceC19384410lr
    public final int getLevel() {
        return this.W;
    }

    @Override // X.InterfaceC19384410lr
    public final long KL() {
        C19384310lq c19384310lq = this.V;
        if (c19384310lq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stayTimeHelper");
            c19384310lq = null;
        }
        if (c19384310lq.LIZ != -1) {
            c19384310lq.LIZIZ();
            c19384310lq.LIZJ();
        }
        return c19384310lq.LIZJ;
    }

    @Override // X.InterfaceC19384410lr
    public final long getStayTime() {
        C19384310lq c19384310lq = this.V;
        if (c19384310lq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stayTimeHelper");
            c19384310lq = null;
        }
        if (c19384310lq.LIZIZ != 0) {
            c19384310lq.LIZIZ();
            c19384310lq.LIZJ();
        }
        return c19384310lq.LIZLLL;
    }

    @Override // X.InterfaceC19384410lr
    public final void hj() {
        if (this.W != 0 && !this.f3950X) {
            this.f3950X = true;
            InterfaceC19384410lr.Z1.getClass();
            int i = C19384510ls.LIZIZ - 1;
            C19384510ls.LIZIZ = i;
            if (i < 0) {
                C19384510ls.LIZIZ = 0;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (C1DWW.LIZIZ.LIZ()) {
            clearData();
        }
        hj();
        C19384310lq c19384310lq = this.V;
        if (c19384310lq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stayTimeHelper");
            c19384310lq = null;
        }
        c19384310lq.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C19384310lq c19384310lq = this.V;
        if (c19384310lq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stayTimeHelper");
            c19384310lq = null;
        }
        c19384310lq.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        LiveData<C0XZ2> liveDataLJJI;
        C0XZ2 value;
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity)) != null && (value = liveDataLJJI.getValue()) != null && value.LIZ == value.LIZIZ) {
            return;
        }
        C19384310lq c19384310lq = this.V;
        if (c19384310lq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stayTimeHelper");
            c19384310lq = null;
        }
        c19384310lq.LIZ();
    }

    @Override // X.InterfaceC19384410lr
    public final boolean OE(Fragment fragment) {
        if (fragment instanceof C19384210lp) {
            C19384210lp c19384210lp = (C19384210lp) fragment;
            return qr(c19384210lp.f3951Y, c19384210lp.Z);
        }
        return Intrinsics.areEqual(this, fragment);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setUserVisibleHint(true);
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            c10tz.LJJIIZI(true);
        }
    }

    @Override // X.InterfaceC19384410lr
    public final boolean qr(String str, String str2) {
        if (str != null && Intrinsics.areEqual(str, this.f3951Y)) {
            return true;
        }
        if (str2 != null && Intrinsics.areEqual(str2, this.Z)) {
            return true;
        }
        return false;
    }
}
