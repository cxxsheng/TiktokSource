package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NET, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NET implements C039G {
    public final Intent LIZ;
    public final Bundle LIZIZ;
    public final Boolean LIZJ;

    public C0NET() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NET)) {
            return false;
        }
        C0NET c0net = (C0NET) obj;
        return Intrinsics.areEqual(this.LIZ, c0net.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0net.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0net.LIZJ);
    }

    public final int hashCode() {
        Intent intent = this.LIZ;
        int iHashCode = (intent == null ? 0 : intent.hashCode()) * 31;
        Bundle bundle = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModelExtra(intent=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(", isLoaded=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NET(Intent intent, Bundle bundle, Boolean bool, int i) {
        intent = (i & 1) != 0 ? null : intent;
        bundle = (i & 2) != 0 ? null : bundle;
        bool = (i & 4) != 0 ? null : bool;
        this.LIZ = intent;
        this.LIZIZ = bundle;
        this.LIZJ = bool;
    }
}
