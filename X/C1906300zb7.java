package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906300zb7 {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1906300zb7) {
            return CheckNpe.checkEqual(((C1906300zb7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiScrollReceiveEvent:%s,%s", LIZ());
    }

    public C1906300zb7(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = "dialog_top_event";
        this.LIZIZ = data;
    }
}
