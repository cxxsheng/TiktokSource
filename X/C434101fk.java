package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434101fk {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C434101fk) {
            return CheckNpe.checkEqual(((C434101fk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiPopupSendEvent:%s,%s", LIZ());
    }

    public C434101fk(String sendEventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(sendEventName, "sendEventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = sendEventName;
        this.LIZIZ = params;
    }
}
