package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925980a5x {
    public final int LIZ;
    public final OnMessageListener LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C925980a5x) {
            return CheckNpe.checkEqual(((C925980a5x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewMessageManagerWrapper$MessageInt:%s,%s", LIZ());
    }

    public C925980a5x(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = i;
        this.LIZIZ = listener;
    }
}
