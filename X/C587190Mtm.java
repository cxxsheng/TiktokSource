package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mtm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587190Mtm {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallEngineLynxCardHelp$Companion$MallEnginLynxCardHelpParams:%s", this.LIZ);
    }

    public C587190Mtm(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = pageName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587190Mtm)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C587190Mtm) obj).LIZ}, new Object[]{this.LIZ});
    }
}
