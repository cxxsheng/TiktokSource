package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0T5I, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5I {
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadSDKEventLog:%s", this.LIZ);
    }

    public C0T5I(JSONObject eventLog) {
        Intrinsics.checkNotNullParameter(eventLog, "eventLog");
        this.LIZ = eventLog;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T5I)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0T5I) obj).LIZ}, new Object[]{this.LIZ});
    }
}
