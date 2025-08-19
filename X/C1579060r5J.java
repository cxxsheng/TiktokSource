package X;

import android.view.ViewGroup;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579060r5J {
    public final ContainerType LIZ;
    public final ViewGroup LIZIZ;
    public final InterfaceC1576200r0h LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1579060r5J) {
            return CheckNpe.checkEqual(((C1579060r5J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatChannelGreetingManager$ContainerInfo:%s,%s,%s", LIZ());
    }

    public C1579060r5J(ContainerType type, ViewGroup container, InterfaceC1576200r0h callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = type;
        this.LIZIZ = container;
        this.LIZJ = callback;
    }
}
