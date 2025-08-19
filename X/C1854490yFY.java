package X;

import Y.AObjectS173S0100000_36;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.userview.avatar.UserAvatarLogic$activeCallBack$2$1;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854490yFY implements InterfaceC19373510k6 {
    public IUserActiveViewModel LIZ;
    public String LIZIZ;
    public int LIZJ;
    public UserActiveFetchScene LIZLLL;
    public InterfaceC781030Ude LJ;
    public final AObjectS173S0100000_36 LJFF = new AObjectS173S0100000_36(this, 56);

    @Override // X.InterfaceC19373510k6
    public final void LJFF() {
        C09B3<Integer> c09b3Xu;
        IUserActiveViewModel iUserActiveViewModel = this.LIZ;
        if (iUserActiveViewModel != null && (c09b3Xu = iUserActiveViewModel.xu()) != null) {
            c09b3Xu.removeObserver(this.LJFF);
        }
        this.LIZ = null;
        this.LJ = null;
    }

    @Override // X.InterfaceC19373510k6
    public final Pair LIZ(String id, UserActiveFetchScene userActiveFetchScene) {
        Pair<Boolean, String> pairSE;
        Intrinsics.checkNotNullParameter(id, "id");
        IUserActiveViewModel iUserActiveViewModel = this.LIZ;
        if (iUserActiveViewModel == null || (pairSE = iUserActiveViewModel.SE(id, 0, userActiveFetchScene)) == null) {
            return new Pair(Boolean.FALSE, null);
        }
        return pairSE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(LifecycleOwner lifecycleOwner, UserActiveFetchScene scene) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZLLL = scene;
        if (lifecycleOwner instanceof Fragment) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            UserActiveFetchScene userActiveFetchScene = this.LIZLLL;
            imUserActiveServiceImplLIZ.getClass();
            this.LIZ = ImUserActiveServiceImpl.LJIILJJIL((Fragment) lifecycleOwner, userActiveFetchScene, false, false);
            return;
        }
        if (!(lifecycleOwner instanceof FragmentActivity)) {
            return;
        }
        Lazy<ImUserActiveServiceImpl> lazy2 = ImUserActiveServiceImpl.LIZ;
        ImUserActiveServiceImpl imUserActiveServiceImplLIZ2 = C396430FZm.LIZ();
        UserActiveFetchScene userActiveFetchScene2 = this.LIZLLL;
        imUserActiveServiceImplLIZ2.getClass();
        this.LIZ = ImUserActiveServiceImpl.LJIILIIL((Context) lifecycleOwner, userActiveFetchScene2, false, false);
    }

    @Override // X.InterfaceC19373510k6
    public final void LIZIZ(LifecycleOwner lifecycleOwner, String str, UserAvatarLogic$activeCallBack$2$1 userAvatarLogic$activeCallBack$2$1) {
        IUserActiveViewModel iUserActiveViewModel;
        C09B3<Integer> c09b3Xu;
        this.LIZIZ = str;
        this.LIZJ = 0;
        this.LJ = userAvatarLogic$activeCallBack$2$1;
        if (lifecycleOwner != null && (iUserActiveViewModel = this.LIZ) != null && (c09b3Xu = iUserActiveViewModel.xu()) != null) {
            c09b3Xu.observe(lifecycleOwner, this.LJFF);
        }
    }
}
