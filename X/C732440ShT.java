package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732440ShT {
    public final InterfaceC741680SwN LIZ;
    public final BaseSticker LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C732440ShT) {
            return CheckNpe.checkEqual(((C732440ShT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniGestureServiceDelegate$StickerUpEvent:%s,%s", LIZ());
    }

    public C732440ShT(InterfaceC741680SwN pack, BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = pack;
        this.LIZIZ = sticker;
    }
}
