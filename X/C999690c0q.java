package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999690c0q {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeCollectSuccessEvent:%s", this.LIZ);
    }

    public C999690c0q(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C999690c0q)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C999690c0q) obj).LIZ}, new Object[]{this.LIZ});
    }
}
