package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970160bFD {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupMemberTagSettingItemListUpdateEvent:%s", this.LIZ);
    }

    public C970160bFD(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970160bFD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C970160bFD) obj).LIZ}, new Object[]{this.LIZ});
    }
}
