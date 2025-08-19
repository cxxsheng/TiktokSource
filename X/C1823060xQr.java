package X;

import com.bytedance.android.xr.interaction.model.XRStickerMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823060xQr {
    public final Effect LIZ;
    public final XRStickerMessage LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1823060xQr) {
            return CheckNpe.checkEqual(((C1823060xQr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessMessage$StickerMsg:%s,%s", LIZ());
    }

    public C1823060xQr(Effect effect, XRStickerMessage stickerMsg) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(stickerMsg, "stickerMsg");
        this.LIZ = effect;
        this.LIZIZ = stickerMsg;
    }
}
