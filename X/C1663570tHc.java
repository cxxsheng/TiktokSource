package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663570tHc extends AbstractC1663650tHk {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayState$VideoPlaying:%s", this.LIZ);
    }

    public C1663570tHc(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = trigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1663570tHc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1663570tHc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
