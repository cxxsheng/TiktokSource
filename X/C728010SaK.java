package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728010SaK extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C728010SaK) {
            return CheckNpe.checkEqual(((C728010SaK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$SetTimeCancel:%s,%s,%s", LIZ());
    }

    public C728010SaK(EditInfoStickerConfigure configure, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZ = configure;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
