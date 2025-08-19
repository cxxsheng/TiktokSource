package X;

import android.text.Editable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2309108uU extends AbstractC2309208uV {
    public final Editable LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2309108uU) && Intrinsics.areEqual(this.LIZ, ((C2309108uU) obj).LIZ);
    }

    public final int hashCode() {
        Editable editable = this.LIZ;
        if (editable == null) {
            return 0;
        }
        return editable.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AfterTextChangedEvent(editable=");
        sb.append((Object) this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2309108uU(Editable editable) {
        this.LIZ = editable;
    }
}
