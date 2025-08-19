package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SXC, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXC extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SXC) {
            return CheckNpe.checkEqual(((C0SXC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$StickerTimeConfirm:%s,%s", LIZ());
    }

    public C0SXC(EditInfoStickerConfigure configure, boolean z) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZ = configure;
        this.LIZIZ = z;
    }
}
