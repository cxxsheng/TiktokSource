package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RG9, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RG9 extends C0RGB {
    public final Effect LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerNoticeEvent$Show:%s", this.LIZ);
    }

    public C0RG9(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RG9)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0RG9) obj).LIZ}, new Object[]{this.LIZ});
    }
}
