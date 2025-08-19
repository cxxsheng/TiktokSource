package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361580Dzl {
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RegisterTempShortTouchEvent:%s", this.LIZ);
    }

    public C361580Dzl(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361580Dzl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C361580Dzl) obj).LIZ}, new Object[]{this.LIZ});
    }
}
