package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716790ufS {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1716790ufS) {
            return CheckNpe.checkEqual(((C1716790ufS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextMessageLocalExt:%s,%s", LIZ());
    }

    public C1716790ufS(String msgId, Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.LIZ = msgId;
        this.LIZIZ = ext;
    }
}
