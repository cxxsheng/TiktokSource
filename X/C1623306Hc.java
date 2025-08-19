package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1623306Hc extends C1623906Hi {
    public final View LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1623306Hc) && Intrinsics.areEqual(this.LIZ, ((C1623306Hc) obj).LIZ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        if (view == null) {
            return 0;
        }
        return view.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandscapeBannerViewHolder(activityIndicator=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1623306Hc(View view) {
        this.LIZ = view;
    }
}
