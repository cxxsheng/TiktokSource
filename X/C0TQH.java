package X;

import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQH {
    public final PreStartPublishServiceFrom LIZ;
    public final RealStartPublishServiceFrom LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TQH) {
            return CheckNpe.checkEqual(((C0TQH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartPublishServiceFrom:%s,%s", LIZ());
    }

    public C0TQH(PreStartPublishServiceFrom preStartFrom, RealStartPublishServiceFrom realStartFrom) {
        Intrinsics.checkNotNullParameter(preStartFrom, "preStartFrom");
        Intrinsics.checkNotNullParameter(realStartFrom, "realStartFrom");
        this.LIZ = preStartFrom;
        this.LIZIZ = realStartFrom;
    }
}
