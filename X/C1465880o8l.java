package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465880o8l implements InterfaceC1390105Pk {
    public final C828130WTw LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameIntroCardMessage:%s", this.LIZ);
    }

    public C1465880o8l(C828130WTw cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        this.LIZ = cardInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1465880o8l)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1465880o8l) obj).LIZ}, new Object[]{this.LIZ});
    }
}
