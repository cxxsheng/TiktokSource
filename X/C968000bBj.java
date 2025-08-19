package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968000bBj extends AbstractC1058070dX0 {
    public final Bundle LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C968000bBj) && Intrinsics.areEqual(this.LIZ, ((C968000bBj) obj).LIZ);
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
        sb.append("OnActivityCreated(savedInstanceState=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968000bBj(Bundle bundle) {
        this.LIZ = bundle;
    }
}
