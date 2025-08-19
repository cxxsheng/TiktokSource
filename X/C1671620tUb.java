package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671620tUb {
    public final CustomizedUISeekBar LIZ;
    public final LinearLayout LIZIZ;
    public final RoundImageView LIZJ;
    public final ViewGroup LIZLLL;
    public final View LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1671620tUb)) {
            return false;
        }
        C1671620tUb c1671620tUb = (C1671620tUb) obj;
        return Intrinsics.areEqual(this.LIZ, c1671620tUb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1671620tUb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1671620tUb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1671620tUb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1671620tUb.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        RoundImageView roundImageView = this.LIZJ;
        int iHashCode2 = (iHashCode + (roundImageView == null ? 0 : roundImageView.hashCode())) * 31;
        ViewGroup viewGroup = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31;
        View view = this.LJ;
        return iHashCode3 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeekBarConstructParam(seekBar=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", thumbView=");
        sb.append(this.LIZJ);
        sb.append(", preciseTipContainer=");
        sb.append(this.LIZLLL);
        sb.append(", informationMask=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1671620tUb(CustomizedUISeekBar customizedUISeekBar, LinearLayout linearLayout, RoundImageView roundImageView) {
        this(customizedUISeekBar, linearLayout, roundImageView, null, null);
    }

    public C1671620tUb(CustomizedUISeekBar seekBar, LinearLayout duration, RoundImageView roundImageView, ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.LIZ = seekBar;
        this.LIZIZ = duration;
        this.LIZJ = roundImageView;
        this.LIZLLL = viewGroup;
        this.LJ = view;
    }
}
