package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726560SVf extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C726560SVf) {
            return CheckNpe.checkEqual(((C726560SVf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$SubtitleTextDelete:%s,%s", LIZ());
    }

    public C726560SVf(EditInfoStickerConfigure configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZ = configure;
        this.LIZIZ = "top_delete";
    }
}
