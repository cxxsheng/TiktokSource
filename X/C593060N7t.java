package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.ArrayDeque;

/* renamed from: X.0N7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593060N7t {
    public final ArrayDeque<String> LIZ;
    public final ArrayDeque<String> LIZIZ;

    public C593060N7t() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C593060N7t) {
            return CheckNpe.checkEqual(((C593060N7t) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabAvatarIconFilter:%s,%s", LIZ());
    }

    public C593060N7t(Object obj) {
        ArrayDeque<String> arrayDeque = new ArrayDeque<>();
        ArrayDeque<String> arrayDeque2 = new ArrayDeque<>();
        this.LIZ = arrayDeque;
        this.LIZIZ = arrayDeque2;
    }
}
