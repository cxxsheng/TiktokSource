package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1623106Ha extends C1623906Hi {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1623106Ha)) {
            return false;
        }
        C1623106Ha c1623106Ha = (C1623106Ha) obj;
        return Intrinsics.areEqual(this.LIZ, c1623106Ha.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1623106Ha.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1623106Ha.LIZJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (((view == null ? 0 : view.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        View view2 = this.LIZJ;
        return iHashCode + (view2 != null ? view2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitBannerViewHolder(taskIndicator=");
        sb.append(this.LIZ);
        sb.append(", activityIndicator=");
        sb.append(this.LIZIZ);
        sb.append(", rightSpaceView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1623106Ha(View view, View activityIndicator, View view2) {
        Intrinsics.checkNotNullParameter(activityIndicator, "activityIndicator");
        this.LIZ = view;
        this.LIZIZ = activityIndicator;
        this.LIZJ = view2;
    }
}
