package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524140pej {
    public final String LIZ;
    public JSONObject LIZIZ;
    public JSONObject LIZJ;
    public int LIZLLL;
    public String LJ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecureReportInfo:%s", this.LIZ);
    }

    public C1524140pej(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZLLL = 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524140pej)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1524140pej) obj).LIZ}, new Object[]{this.LIZ});
    }
}
