package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470450IQe {
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiAddressChangeEvent:%s", this.LIZ);
    }

    public C470450IQe(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470450IQe)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470450IQe) obj).LIZ}, new Object[]{this.LIZ});
    }
}
