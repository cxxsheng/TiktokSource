package X;

import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058860dYH extends AbstractC1058880dYJ {
    public final Bundle LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentFragmentEvent$OnSaveInstanceState:%s", this.LIZ);
    }

    public C1058860dYH(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.LIZ = outState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1058860dYH)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1058860dYH) obj).LIZ}, new Object[]{this.LIZ});
    }
}
