package X;

import com.ss.android.ugc.aweme.poi.anchor.common.model.EntranceNoticeInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16XI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XI {
    public final EntranceNoticeInfo.Type LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16XI) {
            return CheckNpe.checkEqual(((C16XI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EntranceToastInfo:%s,%s", LIZ());
    }

    public C16XI(EntranceNoticeInfo.Type type, String toast) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = type;
        this.LIZIZ = toast;
    }
}
