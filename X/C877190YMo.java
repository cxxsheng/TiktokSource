package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877190YMo {
    public final JSONObject LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C877190YMo) {
            return CheckNpe.checkEqual(((C877190YMo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedBoxBannerClicker$Params:%s,%s", LIZ());
    }

    public C877190YMo(JSONObject searchParams, String sourceMethod) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.LIZ = searchParams;
        this.LIZIZ = sourceMethod;
    }
}
