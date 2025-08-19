package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049730dJY extends AbstractC1049740dJZ {
    public final Bundle LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1049730dJY) && Intrinsics.areEqual(this.LIZ, ((C1049730dJY) obj).LIZ);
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
        sb.append("ParseData(arguments=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1049730dJY(Bundle bundle) {
        this.LIZ = bundle;
    }
}
