package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758920vlP {
    public final String LIZ;

    public C1758920vlP() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertCampaignConfig:%s", this.LIZ);
    }

    public /* synthetic */ C1758920vlP(int i) {
        this("unknown");
    }

    public C1758920vlP(String recommendScene) {
        Intrinsics.checkNotNullParameter(recommendScene, "recommendScene");
        this.LIZ = recommendScene;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758920vlP)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1758920vlP) obj).LIZ}, new Object[]{this.LIZ});
    }
}
