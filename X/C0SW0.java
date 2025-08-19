package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SW0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SW0 extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SW0) {
            return CheckNpe.checkEqual(((C0SW0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$GestureLogEvent:%s,%s,%s,%s", LIZ());
    }

    public C0SW0(EditInfoStickerConfigure configure, boolean z, String stickerId, int i) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.LIZ = configure;
        this.LIZIZ = z;
        this.LIZJ = stickerId;
        this.LIZLLL = i;
    }
}
