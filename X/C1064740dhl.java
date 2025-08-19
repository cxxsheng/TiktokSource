package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064740dhl {
    public final String LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ C1064740dhl() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1064740dhl) {
            return CheckNpe.checkEqual(((C1064740dhl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentLongPressItemView$ActionNodeConfig:%s,%s", LIZ());
    }

    public C1064740dhl(String actionName, boolean z) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.LIZ = actionName;
        this.LIZIZ = z;
    }
}
