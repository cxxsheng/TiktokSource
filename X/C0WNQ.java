package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WNQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WNQ extends C0WNN {
    public final View LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericEffectViewActionEvent$ViewCreated:%s", this.LIZ);
    }

    public C0WNQ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        this.LIZ = stickerView;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WNQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0WNQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
