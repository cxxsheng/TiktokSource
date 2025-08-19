package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18UE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18UE implements C18UI {
    public final boolean LIZ;
    public final Activity LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18UE)) {
            return false;
        }
        C18UE c18ue = (C18UE) obj;
        return this.LIZ == c18ue.LIZ && Intrinsics.areEqual(this.LIZIZ, c18ue.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18ue.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Activity activity = this.LIZIZ;
        return ((i + (activity == null ? 0 : activity.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickBundle(isColdStart=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", fromEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18UE(Activity activity, String fromEvent, boolean z) {
        Intrinsics.checkNotNullParameter(fromEvent, "fromEvent");
        this.LIZ = z;
        this.LIZIZ = activity;
        this.LIZJ = fromEvent;
    }
}
