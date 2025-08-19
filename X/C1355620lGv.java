package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.infosticker.repository.api.InfoStickerState;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355620lGv {
    public final InfoStickerState LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerInfo:%s", this.LIZ);
    }

    public C1355620lGv(InfoStickerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355620lGv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1355620lGv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
