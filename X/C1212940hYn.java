package X;

import com.ss.android.ugc.aweme.search.model.PreloadPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212940hYn {
    public final PreloadPage LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1212940hYn) {
            return CheckNpe.checkEqual(((C1212940hYn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadInfo:%s,%s", LIZ());
    }

    public C1212940hYn(PreloadPage preloadPage, JSONObject params) {
        Intrinsics.checkNotNullParameter(preloadPage, "preloadPage");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = preloadPage;
        this.LIZIZ = params;
    }
}
