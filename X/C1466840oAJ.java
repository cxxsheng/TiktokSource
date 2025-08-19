package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466840oAJ {

    @SerializedName("guide_info")
    public final C266320APb LIZ;

    public final C266320APb LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayApi$AnchorGuideResponseData:%s", this.LIZ);
    }

    public C1466840oAJ(C266320APb guideInfo) {
        Intrinsics.checkNotNullParameter(guideInfo, "guideInfo");
        this.LIZ = guideInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1466840oAJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1466840oAJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
