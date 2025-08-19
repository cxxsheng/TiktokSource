package X;

import com.ss.android.ugc.aweme.filter.view.api.FilterBoxActionType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368800lcB {
    public final FilterBoxActionType LIZ;
    public final C1368830lcE LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368800lcB) {
            return CheckNpe.checkEqual(((C1368800lcB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterBoxActionEvent:%s,%s", LIZ());
    }

    public C1368800lcB(FilterBoxActionType type, C1368830lcE data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = type;
        this.LIZIZ = data;
    }
}
