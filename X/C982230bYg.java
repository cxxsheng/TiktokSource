package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982230bYg {
    public final NearbyC2CardData LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyRemoveCardDataEvent:%s", this.LIZ);
    }

    public C982230bYg(NearbyC2CardData cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.LIZ = cardData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C982230bYg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C982230bYg) obj).LIZ}, new Object[]{this.LIZ});
    }
}
