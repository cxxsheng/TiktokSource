package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297750jla extends C0LOB implements InterfaceC551280Lcx {
    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
        Boolean boolValueOf;
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        IFeedSlidesPhotosVM feedSlidesPhotosVM2;
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        if (awemeLJIJJ == null || !C21629519e6.LJJJIL(awemeLJIJJ)) {
            return;
        }
        String strLIZ = C549580LaD.LIZ(LJIILL());
        int iLJI = C0G0D.LJI(SlidesUtils.LIZLLL(awemeLJIJJ, C549580LaD.LIZ(LJIILL())));
        int iLJI2 = C0G0D.LJI(Integer.valueOf(awemeLJIJJ.photosCurPos)) + 1;
        IFeedViewHolder iFeedViewHolderLJIL = LJIILL().Iw().LJIL();
        Boolean boolValueOf2 = null;
        if (iFeedViewHolderLJIL != null && (feedSlidesPhotosVM2 = iFeedViewHolderLJIL.getFeedSlidesPhotosVM()) != null) {
            boolValueOf = Boolean.valueOf(feedSlidesPhotosVM2.gb1());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        IFeedViewHolder iFeedViewHolderLJIL2 = LJIILL().Iw().LJIL();
        if (iFeedViewHolderLJIL2 != null && (feedSlidesPhotosVM = iFeedViewHolderLJIL2.getFeedSlidesPhotosVM()) != null) {
            boolValueOf2 = Boolean.valueOf(feedSlidesPhotosVM.X71());
        }
        PhotosStatistics.LIZ(new EndMultiPhotoConsumeEvent$Params(awemeLJIJJ, strLIZ, iLJI, iLJI2, zLIZLLL, C0G0D.LIZLLL(boolValueOf2), null, 0, 448));
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }
}
