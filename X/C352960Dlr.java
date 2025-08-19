package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352960Dlr {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C352960Dlr) {
            return CheckNpe.checkEqual(((C352960Dlr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkuCommonHandleEventController$Info:%s,%s,%s,%s", LIZ());
    }

    public C352960Dlr(String eventName, String opportunity, boolean z, String renderNodeKey) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(opportunity, "opportunity");
        Intrinsics.checkNotNullParameter(renderNodeKey, "renderNodeKey");
        this.LIZ = eventName;
        this.LIZIZ = opportunity;
        this.LIZJ = z;
        this.LIZLLL = renderNodeKey;
    }
}
