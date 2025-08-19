package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728030SaM extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C728030SaM) {
            return CheckNpe.checkEqual(((C728030SaM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$SetTimeQuickDurationClick:%s,%s,%s", LIZ());
    }

    public C728030SaM(EditInfoStickerConfigure configure, String stickerType, String btnType) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        this.LIZ = configure;
        this.LIZIZ = stickerType;
        this.LIZJ = btnType;
    }
}
