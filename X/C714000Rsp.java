package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714000Rsp {
    public final String LIZ;
    public final String LIZIZ;

    public C714000Rsp() {
        this(null, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C714000Rsp) {
            return CheckNpe.checkEqual(((C714000Rsp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveExplainSubtitleContent:%s,%s", LIZ());
    }

    public C714000Rsp(String content, int i) {
        String uuid;
        content = (i & 1) != 0 ? "" : content;
        if ((i & 2) != 0) {
            uuid = UUID.randomUUID().toString();
        } else {
            uuid = null;
        }
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = content;
        this.LIZIZ = uuid;
    }
}
