package X;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedDescFrameLayout;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19SL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SL {
    public final ScrollMentionTextView LIZ;
    public final ViewGroup LIZIZ;
    public final TextView LIZJ;
    public final ViewGroup LIZLLL;
    public final ViewGroup LJ;
    public final FeedDescFrameLayout LJFF;
    public ViewGroup LJI;
    public final ViewGroup LJII;
    public final ImageView LJIIIIZZ;
    public final TextView LJIIIZ;
    public final ViewGroup LJIIJ;
    public final ViewGroup LJIIJJI;
    public final TextView LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19SL)) {
            return false;
        }
        C19SL c19sl = (C19SL) obj;
        return Intrinsics.areEqual(this.LIZ, c19sl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19sl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19sl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19sl.LIZLLL) && Intrinsics.areEqual(this.LJ, c19sl.LJ) && Intrinsics.areEqual(this.LJFF, c19sl.LJFF) && Intrinsics.areEqual(this.LJI, c19sl.LJI) && Intrinsics.areEqual(this.LJII, c19sl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19sl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19sl.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19sl.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19sl.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19sl.LJIIL);
    }

    public final int hashCode() {
        ScrollMentionTextView scrollMentionTextView = this.LIZ;
        int iHashCode = (scrollMentionTextView == null ? 0 : scrollMentionTextView.hashCode()) * 31;
        ViewGroup viewGroup = this.LIZIZ;
        int iHashCode2 = (iHashCode + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31;
        TextView textView = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (textView == null ? 0 : textView.hashCode())) * 31;
        ViewGroup viewGroup2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (viewGroup2 == null ? 0 : viewGroup2.hashCode())) * 31;
        ViewGroup viewGroup3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (viewGroup3 == null ? 0 : viewGroup3.hashCode())) * 31;
        FeedDescFrameLayout feedDescFrameLayout = this.LJFF;
        int iHashCode6 = (iHashCode5 + (feedDescFrameLayout == null ? 0 : feedDescFrameLayout.hashCode())) * 31;
        ViewGroup viewGroup4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (viewGroup4 == null ? 0 : viewGroup4.hashCode())) * 31;
        ViewGroup viewGroup5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (viewGroup5 == null ? 0 : viewGroup5.hashCode())) * 31;
        ImageView imageView = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (imageView == null ? 0 : imageView.hashCode())) * 31;
        TextView textView2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (textView2 == null ? 0 : textView2.hashCode())) * 31;
        ViewGroup viewGroup6 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (viewGroup6 == null ? 0 : viewGroup6.hashCode())) * 31;
        ViewGroup viewGroup7 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (viewGroup7 == null ? 0 : viewGroup7.hashCode())) * 31;
        TextView textView3 = this.LJIIL;
        return iHashCode12 + (textView3 != null ? textView3.hashCode() : 0);
    }

    public final String toString() {
        return "Views(descTextView=" + this.LIZ + ", descContainView=" + this.LIZIZ + ", descToggleView=" + this.LIZJ + ", descToggleContainer=" + this.LIZLLL + ", descTagContainView=" + this.LJ + ", rootContainer=" + this.LJFF + ", videoDescBlock=" + this.LJI + ", durationContainer=" + this.LJII + ", durationIconView=" + this.LJIIIIZZ + ", durationTextView=" + this.LJIIIZ + ", tailContainer=" + this.LJIIJ + ", jxDurationContainer=" + this.LJIIJJI + ", jxDurationTextView=" + this.LJIIL + ')';
    }

    public C19SL(ScrollMentionTextView scrollMentionTextView, ViewGroup viewGroup, TextView textView, ViewGroup viewGroup2, ViewGroup viewGroup3, FeedDescFrameLayout feedDescFrameLayout, ViewGroup viewGroup4, ViewGroup viewGroup5, ImageView imageView, TextView textView2, ViewGroup viewGroup6, ViewGroup viewGroup7, TextView textView3) {
        this.LIZ = scrollMentionTextView;
        this.LIZIZ = viewGroup;
        this.LIZJ = textView;
        this.LIZLLL = viewGroup2;
        this.LJ = viewGroup3;
        this.LJFF = feedDescFrameLayout;
        this.LJI = viewGroup4;
        this.LJII = viewGroup5;
        this.LJIIIIZZ = imageView;
        this.LJIIIZ = textView2;
        this.LJIIJ = viewGroup6;
        this.LJIIJJI = viewGroup7;
        this.LJIIL = textView3;
    }
}
