package X;

import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20927716oC {
    public final IVoteSetting LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiPkLauncher$VoteOpenData:%s", this.LIZ);
    }

    public C20927716oC(IVoteSetting voteSetting) {
        Intrinsics.checkNotNullParameter(voteSetting, "voteSetting");
        this.LIZ = voteSetting;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20927716oC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20927716oC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
