package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04JK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04JK extends C1128804Mx {
    public final Bundle LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C04JK) && Intrinsics.areEqual(this.LIZ, ((C04JK) obj).LIZ);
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
        sb.append("OnCreateContainerData(savedInstanceState=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04JK() {
        this(null);
    }

    public C04JK(Bundle bundle) {
        this.LIZ = bundle;
    }
}
