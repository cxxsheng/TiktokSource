package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300570jq8 {
    public final WeakReference<? extends Activity> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1300570jq8)) {
            return false;
        }
        C1300570jq8 c1300570jq8 = (C1300570jq8) obj;
        return Intrinsics.areEqual(this.LIZ, c1300570jq8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1300570jq8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1300570jq8.LIZJ) && this.LIZLLL == c1300570jq8.LIZLLL && this.LJ == c1300570jq8.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserDialogParams(activityRef=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZJ);
        sb.append(", isColdBoot=");
        sb.append(this.LIZLLL);
        sb.append(", followFromPre=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1300570jq8(WeakReference activityRef, String str, String str2) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.LIZ = activityRef;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = false;
        this.LJ = 36;
    }
}
