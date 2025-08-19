package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uR0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707830uR0 {
    public final JSONObject LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1707830uR0() {
        this((String) null, (JSONObject) (0 == true ? 1 : 0), 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1707830uR0) {
            return CheckNpe.checkEqual(((C1707830uR0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TraceData:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1707830uR0(String str, JSONObject jSONObject, int i) {
        int i2;
        jSONObject = (i & 1) != 0 ? new JSONObject() : jSONObject;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(i2, (i & 4) != 0 ? "未知错误" : str, jSONObject);
    }

    public C1707830uR0(int i, String errorMsg, JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = extra;
        this.LIZIZ = i;
        this.LIZJ = errorMsg;
    }
}
