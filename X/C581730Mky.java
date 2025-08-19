package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581730Mky {
    public final List<Message> LIZ;
    public final SessionInfo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C581730Mky) {
            return CheckNpe.checkEqual(((C581730Mky) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageQueriedEvent:%s,%s", LIZ());
    }

    public C581730Mky(SessionInfo sessionInfo, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = list;
        this.LIZIZ = sessionInfo;
    }
}
