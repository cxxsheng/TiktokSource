package X;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dN6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051930dN6 {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final Fragment LIZJ;
    public final CommentRoot<?> LIZLLL;
    public final List<CommentImageStruct> LJ;
    public final Function0<Unit> LJFF;
    public final String LJI;
    public final FeedPlayerContext LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;
    public final ImageView LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051930dN6)) {
            return false;
        }
        C1051930dN6 c1051930dN6 = (C1051930dN6) obj;
        return Intrinsics.areEqual(this.LIZ, c1051930dN6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1051930dN6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1051930dN6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1051930dN6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1051930dN6.LJ) && Intrinsics.areEqual(this.LJFF, c1051930dN6.LJFF) && Intrinsics.areEqual(this.LJI, c1051930dN6.LJI) && Intrinsics.areEqual(this.LJII, c1051930dN6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1051930dN6.LJIIIIZZ) && this.LJIIIZ == c1051930dN6.LJIIIZ && this.LJIIJ == c1051930dN6.LJIIJ && this.LJIIJJI == c1051930dN6.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1051930dN6.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        Fragment fragment2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (fragment2 == null ? 0 : fragment2.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        List<CommentImageStruct> list = this.LJ;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        FeedPlayerContext feedPlayerContext = this.LJII;
        int iHashCode7 = (((((((((iHashCode6 + (feedPlayerContext == null ? 0 : feedPlayerContext.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        ImageView imageView = this.LJIIL;
        return iHashCode7 + (imageView != null ? imageView.hashCode() : 0);
    }

    public final String toString() {
        return "EnterInnerFlowParams(activity=" + this.LIZ + ", listFragment=" + this.LIZIZ + ", keyboardFragment=" + this.LIZJ + ", commentRoot=" + this.LIZLLL + ", imageModel=" + this.LJ + ", exitCallback=" + this.LJFF + ", enterFrom=" + this.LJI + ", player=" + this.LJII + ", mediaType=" + this.LJIIIIZZ + ", isLandscape=" + this.LJIIIZ + ", initPosition=" + this.LJIIJ + ", showInDialog=" + this.LJIIJJI + ", imageView=" + this.LJIIL + ')';
    }

    public C1051930dN6(FragmentActivity activity, Fragment fragment, Fragment fragment2, CommentRoot<?> commentRoot, List<CommentImageStruct> list, Function0<Unit> exitCallback, String str, FeedPlayerContext feedPlayerContext, String mediaType, boolean z, int i, boolean z2, ImageView imageView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = fragment2;
        this.LIZLLL = commentRoot;
        this.LJ = list;
        this.LJFF = exitCallback;
        this.LJI = str;
        this.LJII = feedPlayerContext;
        this.LJIIIIZZ = mediaType;
        this.LJIIIZ = z;
        this.LJIIJ = i;
        this.LJIIJJI = z2;
        this.LJIIL = imageView;
    }
}
