package X;

import com.bytedance.android.anniex.base.container.IContainer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534550pvW {
    public final IContainer LIZ;
    public final C1534510pvS LIZIZ;
    public final HashMap<String, Long> LIZJ;
    public final HashMap<String, String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1534550pvW) {
            return CheckNpe.checkEqual(((C1534550pvW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorCenter$MonitorBindData:%s,%s,%s,%s", LIZ());
    }

    public C1534550pvW(IContainer container, C1534510pvS listener, HashMap<String, Long> dataMap, HashMap<String, String> extraMap) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        this.LIZ = container;
        this.LIZIZ = listener;
        this.LIZJ = dataMap;
        this.LIZLLL = extraMap;
    }
}
