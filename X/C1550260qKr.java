package X;

import android.app.Activity;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550260qKr {
    public boolean LIZ;
    public WeakReference<IKitViewService> LIZIZ;
    public boolean LIZJ;
    public WeakReference<Activity> LIZLLL;
    public long LJ;

    public C1550260qKr() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1550260qKr)) {
            return false;
        }
        C1550260qKr c1550260qKr = (C1550260qKr) obj;
        return this.LIZ == c1550260qKr.LIZ && Intrinsics.areEqual(this.LIZIZ, c1550260qKr.LIZIZ) && this.LIZJ == c1550260qKr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1550260qKr.LIZLLL) && this.LJ == c1550260qKr.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        WeakReference<IKitViewService> weakReference = this.LIZIZ;
        int iHashCode = (((i + (weakReference == null ? 0 : weakReference.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        WeakReference<Activity> weakReference2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (weakReference2 != null ? weakReference2.hashCode() : 0)) * 31;
        long j = this.LJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsModel(isPreventClose=");
        sb.append(this.LIZ);
        sb.append(", instanceApi=");
        sb.append(this.LIZIZ);
        sb.append(", isCloseFeedPopup=");
        sb.append(this.LIZJ);
        sb.append(", insideActivity=");
        sb.append(this.LIZLLL);
        sb.append(", startBrowsingTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1550260qKr(Object obj) {
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = 0L;
    }
}
