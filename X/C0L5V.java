package X;

import android.widget.LinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5V, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L5V {
    public final CustomizedUISeekBar LIZ;
    public final RoundImageView LIZIZ;
    public final LinearLayout LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L5V)) {
            return false;
        }
        C0L5V c0l5v = (C0L5V) obj;
        return Intrinsics.areEqual(this.LIZ, c0l5v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l5v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0l5v.LIZJ);
    }

    public final int hashCode() {
        CustomizedUISeekBar customizedUISeekBar = this.LIZ;
        int iHashCode = (customizedUISeekBar == null ? 0 : customizedUISeekBar.hashCode()) * 31;
        RoundImageView roundImageView = this.LIZIZ;
        int iHashCode2 = (iHashCode + (roundImageView == null ? 0 : roundImageView.hashCode())) * 31;
        LinearLayout linearLayout = this.LIZJ;
        return iHashCode2 + (linearLayout != null ? linearLayout.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeekBarHolder(seekBar=");
        sb.append(this.LIZ);
        sb.append(", thumb=");
        sb.append(this.LIZIZ);
        sb.append(", duation=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L5V() {
        this(null, null, null);
    }

    public C0L5V(CustomizedUISeekBar customizedUISeekBar, RoundImageView roundImageView, LinearLayout linearLayout) {
        this.LIZ = customizedUISeekBar;
        this.LIZIZ = roundImageView;
        this.LIZJ = linearLayout;
    }
}
