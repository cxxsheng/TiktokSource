package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795270V1m {
    public final int LIZ;
    public final String LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;
    public final JSONObject LJ;
    public final BaseApiResponse LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C795270V1m)) {
            return false;
        }
        C795270V1m c795270V1m = (C795270V1m) obj;
        return this.LIZ == c795270V1m.LIZ && Intrinsics.areEqual(this.LIZIZ, c795270V1m.LIZIZ) && this.LIZJ == c795270V1m.LIZJ && this.LIZLLL == c795270V1m.LIZLLL && Intrinsics.areEqual(this.LJ, c795270V1m.LJ) && Intrinsics.areEqual(this.LJFF, c795270V1m.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        BaseApiResponse baseApiResponse = this.LJFF;
        return iHashCode2 + (baseApiResponse != null ? baseApiResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdPartyAuthErrorParams(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", step=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", baseApiResponse=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C795270V1m(int i, String errorMsg, Scene scene, Step step, JSONObject jSONObject, BaseApiResponse baseApiResponse) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = i;
        this.LIZIZ = errorMsg;
        this.LIZJ = scene;
        this.LIZLLL = step;
        this.LJ = jSONObject;
        this.LJFF = baseApiResponse;
    }
}
