package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726690SVs extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C726690SVs) {
            return CheckNpe.checkEqual(((C726690SVs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$InfoStickerBubbleShownEvent:%s,%s", LIZ());
    }

    public C726690SVs(EditInfoStickerConfigure model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZIZ = z;
    }
}
