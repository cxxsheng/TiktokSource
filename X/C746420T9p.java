package X;

import android.content.Intent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746420T9p {
    public final Intent LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPublishProcessEvent:%s", this.LIZ);
    }

    public C746420T9p(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.LIZ = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C746420T9p)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C746420T9p) obj).LIZ}, new Object[]{this.LIZ});
    }
}
