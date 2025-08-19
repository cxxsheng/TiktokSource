package X;

import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503210Jhc {
    public final NewFaceStickerBean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C503210Jhc) {
            return CheckNpe.checkEqual(((C503210Jhc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerStruct:%s,%s,%s", LIZ());
    }

    public C503210Jhc(NewFaceStickerBean sticker, int i, boolean z) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = sticker;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
