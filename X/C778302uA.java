package X;

import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C778302uA {
    public final MLVideoChannelType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentConfig:%s", this.LIZ);
    }

    public C778302uA(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778302uA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C778302uA) obj).LIZ}, new Object[]{this.LIZ});
    }
}
