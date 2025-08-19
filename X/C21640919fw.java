package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.base.AnchorDescTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21640919fw {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final TextView LIZLLL;
    public final TextView LJ;
    public final View LJFF;
    public final View LJI;
    public final TextView LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21640919fw)) {
            return false;
        }
        C21640919fw c21640919fw = (C21640919fw) obj;
        return Intrinsics.areEqual(this.LIZ, c21640919fw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21640919fw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21640919fw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21640919fw.LIZLLL) && Intrinsics.areEqual(this.LJ, c21640919fw.LJ) && Intrinsics.areEqual(this.LJFF, c21640919fw.LJFF) && Intrinsics.areEqual(this.LJI, c21640919fw.LJI) && Intrinsics.areEqual(this.LJII, c21640919fw.LJII);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        View view2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (view3 == null ? 0 : view3.hashCode())) * 31;
        TextView textView = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (textView == null ? 0 : textView.hashCode())) * 31;
        TextView textView2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (textView2 == null ? 0 : textView2.hashCode())) * 31;
        View view4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (view5 == null ? 0 : view5.hashCode())) * 31;
        TextView textView3 = this.LJII;
        return iHashCode7 + (textView3 != null ? textView3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorAnimationViewParams(feedAnchorView=");
        sb.append(this.LIZ);
        sb.append(", frontFuncView=");
        sb.append(this.LIZIZ);
        sb.append(", suffixView=");
        sb.append(this.LIZJ);
        sb.append(", suffixText=");
        sb.append(this.LIZLLL);
        sb.append(", descTextView=");
        sb.append(this.LJ);
        sb.append(", subDescView=");
        sb.append(this.LJFF);
        sb.append(", firstLineView=");
        sb.append(this.LJI);
        sb.append(", subDescText=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21640919fw(View view, View view2, View view3, DuxTextView duxTextView, AnchorDescTextView anchorDescTextView, View view4, View view5, DuxTextView duxTextView2) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = view3;
        this.LIZLLL = duxTextView;
        this.LJ = anchorDescTextView;
        this.LJFF = view4;
        this.LJI = view5;
        this.LJII = duxTextView2;
    }
}
