package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenMultiSegmentMaskView;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313090kAK {
    public final ViewGroup LIZ;
    public final TeenScrollMentionTextView LIZIZ;
    public final FrameLayout LIZJ;
    public final DuxTextView LIZLLL;
    public final TeenMultiSegmentMaskView LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1313090kAK)) {
            return false;
        }
        C1313090kAK c1313090kAK = (C1313090kAK) obj;
        return Intrinsics.areEqual(this.LIZ, c1313090kAK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1313090kAK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1313090kAK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1313090kAK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1313090kAK.LJ);
    }

    public final int hashCode() {
        ViewGroup viewGroup = this.LIZ;
        int iHashCode = (viewGroup == null ? 0 : viewGroup.hashCode()) * 31;
        TeenScrollMentionTextView teenScrollMentionTextView = this.LIZIZ;
        int iHashCode2 = (iHashCode + (teenScrollMentionTextView == null ? 0 : teenScrollMentionTextView.hashCode())) * 31;
        FrameLayout frameLayout = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (frameLayout == null ? 0 : frameLayout.hashCode())) * 31;
        DuxTextView duxTextView = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (duxTextView == null ? 0 : duxTextView.hashCode())) * 31;
        TeenMultiSegmentMaskView teenMultiSegmentMaskView = this.LJ;
        return iHashCode4 + (teenMultiSegmentMaskView != null ? teenMultiSegmentMaskView.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Views(descContainer=");
        sb.append(this.LIZ);
        sb.append(", descTv=");
        sb.append(this.LIZIZ);
        sb.append(", toggleContainer=");
        sb.append(this.LIZJ);
        sb.append(", toggleTv=");
        sb.append(this.LIZLLL);
        sb.append(", maskView=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1313090kAK(ViewGroup viewGroup, TeenScrollMentionTextView teenScrollMentionTextView, FrameLayout frameLayout, DuxTextView duxTextView, TeenMultiSegmentMaskView teenMultiSegmentMaskView) {
        this.LIZ = viewGroup;
        this.LIZIZ = teenScrollMentionTextView;
        this.LIZJ = frameLayout;
        this.LIZLLL = duxTextView;
        this.LJ = teenMultiSegmentMaskView;
    }
}
