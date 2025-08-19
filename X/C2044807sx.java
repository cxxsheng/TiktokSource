package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2044807sx {
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CalenderChangeEvent:%s", this.LIZ);
    }

    public C2044807sx(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2044807sx)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2044807sx) obj).LIZ}, new Object[]{this.LIZ});
    }
}
