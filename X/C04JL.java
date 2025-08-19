package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04JL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04JL extends C1128804Mx {
    public final Bundle LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C04JL) && Intrinsics.areEqual(this.LIZ, ((C04JL) obj).LIZ);
    }

    public final int hashCode() {
        Bundle bundle = this.LIZ;
        if (bundle == null) {
            return 0;
        }
        return bundle.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnSaveInstanceStateData(outState=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04JL() {
        this(null);
    }

    public C04JL(Bundle bundle) {
        this.LIZ = bundle;
    }
}
