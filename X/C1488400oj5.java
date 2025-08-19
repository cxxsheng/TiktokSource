package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1488400oj5 {
    public String LIZ;

    public C1488400oj5() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditAreaUi:%s", this.LIZ);
    }

    public /* synthetic */ C1488400oj5(int i) {
        this("");
    }

    public C1488400oj5(String editContent) {
        Intrinsics.checkNotNullParameter(editContent, "editContent");
        this.LIZ = editContent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1488400oj5)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1488400oj5) obj).LIZ}, new Object[]{this.LIZ});
    }
}
