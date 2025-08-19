package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SXF, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXF extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SXF) {
            return CheckNpe.checkEqual(((C0SXF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$PropDurationAdjust:%s,%s,%s", LIZ());
    }

    public C0SXF(EditInfoStickerConfigure configure, boolean z, String stickerType) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        this.LIZ = configure;
        this.LIZIZ = z;
        this.LIZJ = stickerType;
    }
}
