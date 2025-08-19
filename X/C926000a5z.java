package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926000a5z {
    public final String LIZ;
    public final OnMessageListener LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C926000a5z) {
            return CheckNpe.checkEqual(((C926000a5z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewMessageManagerWrapper$MessageStr:%s,%s", LIZ());
    }

    public C926000a5z(String key, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = key;
        this.LIZIZ = listener;
    }
}
