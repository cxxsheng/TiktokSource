package X;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447580nfF {
    public final ConstraintLayout LIZ;
    public final TextView LIZIZ;
    public final HSImageView LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1447580nfF)) {
            return false;
        }
        C1447580nfF c1447580nfF = (C1447580nfF) obj;
        return Intrinsics.areEqual(this.LIZ, c1447580nfF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1447580nfF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1447580nfF.LIZJ);
    }

    public final int hashCode() {
        ConstraintLayout constraintLayout = this.LIZ;
        int iHashCode = (constraintLayout == null ? 0 : constraintLayout.hashCode()) * 31;
        TextView textView = this.LIZIZ;
        int iHashCode2 = (iHashCode + (textView == null ? 0 : textView.hashCode())) * 31;
        HSImageView hSImageView = this.LIZJ;
        return iHashCode2 + (hSImageView != null ? hSImageView.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedTestUiGroup(layout=");
        sb.append(this.LIZ);
        sb.append(", textView=");
        sb.append(this.LIZIZ);
        sb.append(", image=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1447580nfF(ConstraintLayout constraintLayout, TextView textView, HSImageView hSImageView) {
        this.LIZ = constraintLayout;
        this.LIZIZ = textView;
        this.LIZJ = hSImageView;
    }
}
