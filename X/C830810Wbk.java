package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Wbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830810Wbk {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C830810Wbk) {
            return CheckNpe.checkEqual(((C830810Wbk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NativeParams:%s,%s", LIZ());
    }

    public C830810Wbk(JSONObject commonMobData, JSONObject commonSchemaData) {
        Intrinsics.checkNotNullParameter(commonMobData, "commonMobData");
        Intrinsics.checkNotNullParameter(commonSchemaData, "commonSchemaData");
        this.LIZ = commonMobData;
        this.LIZIZ = commonSchemaData;
    }
}
