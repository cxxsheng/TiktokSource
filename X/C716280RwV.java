package X;

import android.view.View;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716280RwV {
    public final View LIZ;
    public final int LIZIZ;
    public final DuxPopoverPrompt.ArrowLocation LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C716280RwV) {
            return CheckNpe.checkEqual(((C716280RwV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuxPopoverPromptConfig:%s,%s,%s", LIZ());
    }

    public C716280RwV(View anchor, int i, DuxPopoverPrompt.ArrowLocation arrowLocation) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(arrowLocation, "arrowLocation");
        this.LIZ = anchor;
        this.LIZIZ = i;
        this.LIZJ = arrowLocation;
    }
}
