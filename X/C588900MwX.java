package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588900MwX {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C588900MwX) {
            return CheckNpe.checkEqual(((C588900MwX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallBehaviorUtil$MallBehaviorInjectCheckParam:%s,%s", LIZ());
    }

    public C588900MwX(String pageName, String cardSchema) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(cardSchema, "cardSchema");
        this.LIZ = pageName;
        this.LIZIZ = cardSchema;
    }
}
