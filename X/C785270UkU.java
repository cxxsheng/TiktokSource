package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785270UkU {
    public final List<C20453114tq> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageCardRefreshEvent:%s", this.LIZ);
    }

    public C785270UkU(List<C20453114tq> messageWrapperResponse) {
        Intrinsics.checkNotNullParameter(messageWrapperResponse, "messageWrapperResponse");
        this.LIZ = messageWrapperResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785270UkU)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C785270UkU) obj).LIZ}, new Object[]{this.LIZ});
    }
}
