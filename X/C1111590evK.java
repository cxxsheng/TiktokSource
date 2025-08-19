package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0evK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111590evK {
    public final C1110350etK LIZ;
    public final C1110930euG LIZIZ;
    public final InterfaceC1110690ets LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1111590evK) {
            return CheckNpe.checkEqual(((C1111590evK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SnackbarDesktopGuideConfig:%s,%s,%s", LIZ());
    }

    public C1111590evK(C1110350etK sceneInfo, C1110930euG configData, InterfaceC1110690ets listener) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(configData, "configData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = sceneInfo;
        this.LIZIZ = configData;
        this.LIZJ = listener;
    }
}
