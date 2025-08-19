package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518930pWK {
    public final String LIZ;
    public JSONObject LIZIZ;
    public JSONObject LIZJ;
    public String LIZLLL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BridgeReportInfo:%s", this.LIZ);
    }

    public C1518930pWK(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1518930pWK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1518930pWK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
