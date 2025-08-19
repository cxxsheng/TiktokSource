package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778910UaE {
    public final Set<String> LIZ;

    public C778910UaE() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupActivityExitEvent:%s", this.LIZ);
    }

    public /* synthetic */ C778910UaE(int i) {
        this(new LinkedHashSet());
    }

    public C778910UaE(Set<String> conversationIdList) {
        Intrinsics.checkNotNullParameter(conversationIdList, "conversationIdList");
        this.LIZ = conversationIdList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778910UaE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C778910UaE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
