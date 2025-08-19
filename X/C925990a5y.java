package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925990a5y {
    public final int LIZ;
    public final IStreamMessageListener LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C925990a5y) {
            return CheckNpe.checkEqual(((C925990a5y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewMessageManagerWrapper$StreamMessage:%s,%s", LIZ());
    }

    public C925990a5y(int i, IStreamMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = i;
        this.LIZIZ = listener;
    }
}
