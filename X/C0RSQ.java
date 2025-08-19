package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSQ extends C0RSS {
    public final View LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerViewActionEvent$ViewCreated:%s", this.LIZ);
    }

    public C0RSQ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        this.LIZ = stickerView;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RSQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0RSQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
