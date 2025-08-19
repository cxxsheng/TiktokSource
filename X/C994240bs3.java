package X;

import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994240bs3 {
    public final NearbyGeneralBubbleStruct LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchBubbleHelper$ShowSearchBubbleEvent:%s", this.LIZ);
    }

    public C994240bs3(NearbyGeneralBubbleStruct bubbleStruct) {
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        this.LIZ = bubbleStruct;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994240bs3)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C994240bs3) obj).LIZ}, new Object[]{this.LIZ});
    }
}
