package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21684319mw {
    public final String LIZ;
    public final Activity LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21684319mw)) {
            return false;
        }
        C21684319mw c21684319mw = (C21684319mw) obj;
        return Intrinsics.areEqual(this.LIZ, c21684319mw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21684319mw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21684319mw.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Activity activity = this.LIZIZ;
        return ((iHashCode + (activity == null ? 0 : activity.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityModel(processName=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", activityName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21684319mw(String processName, Activity activity, String activityName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.LIZ = processName;
        this.LIZIZ = activity;
        this.LIZJ = activityName;
    }
}
