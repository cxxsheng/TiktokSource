package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0paC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521330paC {
    public final String LIZ;
    public final InterfaceC1521350paE LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1521330paC) {
            return CheckNpe.checkEqual(((C1521330paC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PluginJsBridgeAdapter$InnerMockBridge$HandlerWrap:%s,%s", LIZ());
    }

    public C1521330paC(String eventName, C1521320paB sender) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.LIZ = eventName;
        this.LIZIZ = sender;
    }
}
