package X;

import com.bytedance.ies.ugc.aweme.evil.OnReceiver;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802900VUv {
    public final InterfaceC802910VUw LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C802900VUv) {
            return CheckNpe.checkEqual(((C802900VUv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReceiveListener:%s,%s", LIZ());
    }

    public C802900VUv(OnReceiver onReceiveListener, String str) {
        Intrinsics.checkNotNullParameter(onReceiveListener, "onReceiveListener");
        this.LIZ = onReceiveListener;
        this.LIZIZ = str;
    }
}
