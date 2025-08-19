package X;

import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269671Dlq extends AbstractC2269701Dlt {
    public final Uri LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MotivateState$LoadPage:%s", this.LIZ);
    }

    public C2269671Dlq(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2269671Dlq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2269671Dlq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
