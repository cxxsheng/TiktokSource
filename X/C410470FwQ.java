package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0FwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410470FwQ {
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractToolMiniAppUploadEvent:%s", this.LIZ);
    }

    public C410470FwQ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410470FwQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C410470FwQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
