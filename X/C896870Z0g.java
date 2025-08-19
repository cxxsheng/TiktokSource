package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Z0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896870Z0g {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C896870Z0g) {
            return CheckNpe.checkEqual(((C896870Z0g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchWebViewContainer$WebViewEvent:%s,%s,%s", LIZ());
    }

    public C896870Z0g(String name, JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = name;
        this.LIZIZ = params;
        this.LIZJ = z;
    }
}
