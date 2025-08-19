package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12mB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19896012mB {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IVideoConvertPhotoService$InfoChangedEvent:%s", this.LIZ);
    }

    public C19896012mB(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19896012mB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19896012mB) obj).LIZ}, new Object[]{this.LIZ});
    }
}
