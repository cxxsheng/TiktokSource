package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SXD, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXD extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$TextDurationAdjust:%s", this.LIZ);
    }

    public C0SXD(EditInfoStickerConfigure configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZ = configure;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SXD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0SXD) obj).LIZ}, new Object[]{this.LIZ});
    }
}
