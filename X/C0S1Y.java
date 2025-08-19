package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1Y, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S1Y {
    public Function1<? super StickerItemModel, Boolean> LIZ;

    public C0S1Y() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerItemModelConfigure:%s", this.LIZ);
    }

    public C0S1Y(Object obj) {
        AFLambdaS373S0000000_17 infoStickerTypeExtraPredicate = AFLambdaS373S0000000_17.get$arr$(4);
        Intrinsics.checkNotNullParameter(infoStickerTypeExtraPredicate, "infoStickerTypeExtraPredicate");
        this.LIZ = infoStickerTypeExtraPredicate;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S1Y)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0S1Y) obj).LIZ}, new Object[]{this.LIZ});
    }
}
