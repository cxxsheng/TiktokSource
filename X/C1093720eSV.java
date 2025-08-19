package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eSV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093720eSV {
    public final Activity LIZ;
    public final String LIZIZ;
    public final Aweme LIZJ;
    public final View LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1093720eSV)) {
            return false;
        }
        C1093720eSV c1093720eSV = (C1093720eSV) obj;
        return Intrinsics.areEqual(this.LIZ, c1093720eSV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1093720eSV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1093720eSV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1093720eSV.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Aweme aweme = this.LIZJ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        View view = this.LIZLLL;
        return iHashCode2 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelParam(activity=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", anchorView=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1093720eSV(FragmentActivity activity, Aweme aweme, String enterFrom, View view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = activity;
        this.LIZIZ = enterFrom;
        this.LIZJ = aweme;
        this.LIZLLL = view;
    }
}
