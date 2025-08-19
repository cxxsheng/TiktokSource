package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470490IQi {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareBubbleGuideEvent:%s", this.LIZ);
    }

    public C470490IQi(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470490IQi)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470490IQi) obj).LIZ}, new Object[]{this.LIZ});
    }
}
