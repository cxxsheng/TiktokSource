package X;

import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.event.StyleType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685110tqM implements InterfaceC534800KrT {
    public final StyleType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerStyleEvent:%s", this.LIZ);
    }

    public C1685110tqM(StyleType style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = style;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1685110tqM)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1685110tqM) obj).LIZ}, new Object[]{this.LIZ});
    }
}
