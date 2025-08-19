package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339710DDi {
    public final List<C0DUJ> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackBoardGroup:%s", this.LIZ);
    }

    public C339710DDi(List<C0DUJ> dataGroup) {
        Intrinsics.checkNotNullParameter(dataGroup, "dataGroup");
        this.LIZ = dataGroup;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339710DDi)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C339710DDi) obj).LIZ}, new Object[]{this.LIZ});
    }
}
