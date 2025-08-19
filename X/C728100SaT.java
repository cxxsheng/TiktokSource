package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728100SaT extends AbstractC727990SaI {
    public final BaseSticker LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$NewDeleteStickerEvent:%s", this.LIZ);
    }

    public C728100SaT(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = sticker;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C728100SaT)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C728100SaT) obj).LIZ}, new Object[]{this.LIZ});
    }
}
