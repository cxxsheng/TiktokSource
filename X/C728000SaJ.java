package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728000SaJ extends AbstractC727990SaI {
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
        if (obj instanceof C728000SaJ) {
            return CheckNpe.checkEqual(((C728000SaJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$SetTimeSelectSticker:%s,%s,%s", LIZ());
    }

    public C728000SaJ(EditInfoStickerConfigure configure, String stickerType, String state) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = configure;
        this.LIZIZ = stickerType;
        this.LIZJ = state;
    }
}
