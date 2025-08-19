package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipLoadNextStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Evk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301291Evk extends SlipEffect {
    public final SlipLoadNextStatus LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlipEffect$SlipLoadNextPage:%s", this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2301291Evk(SlipLoadNextStatus status) {
        super(0);
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301291Evk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2301291Evk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
