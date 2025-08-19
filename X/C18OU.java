package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.Reference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18OU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18OU {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Reference<Activity> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18OU)) {
            return false;
        }
        C18OU c18ou = (C18OU) obj;
        return this.LIZ == c18ou.LIZ && Intrinsics.areEqual(this.LIZIZ, c18ou.LIZIZ) && this.LIZJ == c18ou.LIZJ && Intrinsics.areEqual(this.LIZLLL, c18ou.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Reference<Activity> reference = this.LIZLLL;
        return i + (reference == null ? 0 : reference.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageInfo(hashCode=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", timeStamp=");
        sb.append(this.LIZJ);
        sb.append(", activityReference=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18OU(int i, String name, long j, Reference<Activity> reference) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = j;
        this.LIZLLL = reference;
    }
}
