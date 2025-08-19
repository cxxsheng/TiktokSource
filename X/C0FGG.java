package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGG, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGG extends C0FG7 {
    public final C0FGB LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopCardIntent$ShowCard:%s", this.LIZ);
    }

    public C0FGG(C0FGB cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.LIZ = cardData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FGG)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0FGG) obj).LIZ}, new Object[]{this.LIZ});
    }
}
