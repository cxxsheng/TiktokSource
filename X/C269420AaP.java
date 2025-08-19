package X;

import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269420AaP {
    public final C260470A2o LIZ;
    public final SchemaInfo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C269420AaP) {
            return CheckNpe.checkEqual(((C269420AaP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiteInteractionServerData:%s,%s", LIZ());
    }

    public C269420AaP(C260470A2o liteInteractionData, SchemaInfo schemaAction) {
        Intrinsics.checkNotNullParameter(liteInteractionData, "liteInteractionData");
        Intrinsics.checkNotNullParameter(schemaAction, "schemaAction");
        this.LIZ = liteInteractionData;
        this.LIZIZ = schemaAction;
    }
}
