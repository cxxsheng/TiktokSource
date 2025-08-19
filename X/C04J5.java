package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04J5, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04J5 {
    public final Bundle LIZ;
    public final Activity LIZIZ;
    public final Context LIZJ;
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04J5)) {
            return false;
        }
        C04J5 c04j5 = (C04J5) obj;
        return Intrinsics.areEqual(this.LIZ, c04j5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04j5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04j5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c04j5.LIZLLL);
    }

    public final int hashCode() {
        Bundle bundle = this.LIZ;
        int iHashCode = (bundle == null ? 0 : bundle.hashCode()) * 31;
        Activity activity = this.LIZIZ;
        int iHashCode2 = (iHashCode + (activity == null ? 0 : activity.hashCode())) * 31;
        Context context = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (context == null ? 0 : context.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnStartRoomData(args=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", context=");
        sb.append(this.LIZJ);
        sb.append(", userActionStartTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04J5(Bundle bundle, FragmentActivity fragmentActivity, Context context, Long l) {
        this.LIZ = bundle;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = context;
        this.LIZLLL = l;
    }
}
