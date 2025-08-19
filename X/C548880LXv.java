package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548880LXv {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChangeChatThemeOnlyMeEvent:%s", this.LIZ);
    }

    public C548880LXv(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ = cid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C548880LXv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C548880LXv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
