package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14CZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CZ {
    public final JSONObject LIZ;
    public final C14CY LIZIZ;
    public long LIZJ;

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C14CZ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.service.UserSearchServiceV2.UserCheckInfoWrapper");
        C14CZ c14cz = (C14CZ) obj;
        if (Intrinsics.areEqual(this.LIZIZ, c14cz.LIZIZ) && this.LIZJ == c14cz.LIZJ) {
            return true;
        }
        return false;
    }

    public C14CZ(JSONObject rawDataJson, C14CY checkInfo, long j) {
        Intrinsics.checkNotNullParameter(rawDataJson, "rawDataJson");
        Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
        this.LIZ = rawDataJson;
        this.LIZIZ = checkInfo;
        this.LIZJ = j;
    }
}
