package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785140UkH {
    public final Message LIZ;
    public final List<Long> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785140UkH) {
            return CheckNpe.checkEqual(((C785140UkH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReadStateChangeEvent:%s,%s", LIZ());
    }

    public C785140UkH(List readers, Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(readers, "readers");
        this.LIZ = message;
        this.LIZIZ = readers;
    }
}
