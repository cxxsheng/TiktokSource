package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1450, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1450 {
    public final Aweme LIZ;
    public final Fragment LIZIZ;
    public final FragmentActivity LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final ISimPlayer LJII;
    public VideoSurfaceHolder LJIIIIZZ;
    public final Function3<Aweme, View, View, Unit> LJIIIZ;
    public final Function2<Long, Long, Unit> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1450)) {
            return false;
        }
        AnonymousClass1450 anonymousClass1450 = (AnonymousClass1450) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1450.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1450.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1450.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1450.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1450.LJ) && this.LJFF == anonymousClass1450.LJFF && this.LJI == anonymousClass1450.LJI && Intrinsics.areEqual(this.LJII, anonymousClass1450.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass1450.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1450.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass1450.LJIIJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        FragmentActivity fragmentActivity = this.LIZJ;
        int iHashCode3 = (((((((((iHashCode2 + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31;
        ISimPlayer iSimPlayer = this.LJII;
        int iHashCode4 = (iHashCode3 + (iSimPlayer == null ? 0 : iSimPlayer.hashCode())) * 31;
        VideoSurfaceHolder videoSurfaceHolder = this.LJIIIIZZ;
        return ((((iHashCode4 + (videoSurfaceHolder != null ? videoSurfaceHolder.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "MLVideoMidAdParam(mAweme=" + this.LIZ + ", mFragment=" + this.LIZIZ + ", mActivity=" + this.LIZJ + ", mPreviousPage=" + this.LIZLLL + ", mEventType=" + this.LJ + ", mIsLandscape=" + this.LJFF + ", mBlurBgViewResId=" + this.LJI + ", mSimPlayer=" + this.LJII + ", mVideoSurfaceHolder=" + this.LJIIIIZZ + ", mResizeVideoFunc=" + this.LJIIIZ + ", mRecordProgressFunc=" + this.LJIIJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1450(Aweme aweme, Fragment fragment, FragmentActivity fragmentActivity, String mPreviousPage, String mEventType, boolean z, int i, ISimPlayer iSimPlayer, VideoSurfaceHolder videoSurfaceHolder, Function3<? super Aweme, ? super View, ? super View, Unit> mResizeVideoFunc, Function2<? super Long, ? super Long, Unit> mRecordProgressFunc) {
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(mResizeVideoFunc, "mResizeVideoFunc");
        Intrinsics.checkNotNullParameter(mRecordProgressFunc, "mRecordProgressFunc");
        this.LIZ = aweme;
        this.LIZIZ = fragment;
        this.LIZJ = fragmentActivity;
        this.LIZLLL = mPreviousPage;
        this.LJ = mEventType;
        this.LJFF = z;
        this.LJI = i;
        this.LJII = iSimPlayer;
        this.LJIIIIZZ = videoSurfaceHolder;
        this.LJIIIZ = mResizeVideoFunc;
        this.LJIIJ = mRecordProgressFunc;
    }
}
