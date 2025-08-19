package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419060GOn implements InterfaceC419050GOm {
    public final AigcGenerationStruct LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordLoraWallModel:%s", this.LIZ);
    }

    public C419060GOn(AigcGenerationStruct record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.LIZ = record;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419060GOn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C419060GOn) obj).LIZ}, new Object[]{this.LIZ});
    }
}
