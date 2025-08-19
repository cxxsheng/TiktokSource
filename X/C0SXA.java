package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SXA, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXA extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SXA) {
            return CheckNpe.checkEqual(((C0SXA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$EditStickerCompleteOrCancelEvent:%s,%s,%s,%s", LIZ());
    }

    public C0SXA(String probId, EditInfoStickerConfigure configure, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(probId, "probId");
        this.LIZ = configure;
        this.LIZIZ = probId;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
