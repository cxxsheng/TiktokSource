package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728070SaQ extends AbstractC727990SaI {
    public final BaseSticker LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$StickerPinEvent:%s", this.LIZ);
    }

    public C728070SaQ(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = sticker;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C728070SaQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C728070SaQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
