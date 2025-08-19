package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595270NGg {
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final C595280NGh LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C595270NGg)) {
            return false;
        }
        C595270NGg c595270NGg = (C595270NGg) obj;
        return Intrinsics.areEqual(this.LIZ, c595270NGg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c595270NGg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c595270NGg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c595270NGg.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C595280NGh c595280NGh = this.LIZLLL;
        return iHashCode3 + (c595280NGh != null ? c595280NGh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIResultEvent(code=");
        sb.append(this.LIZ);
        sb.append(", shouldPrefetch=");
        sb.append(this.LIZIZ);
        sb.append(", realPrefetch=");
        sb.append(this.LIZJ);
        sb.append(", algorithmInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C595270NGg() {
        this(null, null, null, null);
    }

    public final void LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("code", this.LIZ);
        Boolean bool = this.LIZIZ;
        Boolean bool2 = Boolean.TRUE;
        jSONObject.putOpt("should_prefetch", Integer.valueOf(Intrinsics.areEqual(bool, bool2) ? 1 : 0));
        jSONObject.putOpt("real_prefetch", Integer.valueOf(Intrinsics.areEqual(this.LIZJ, bool2) ? 1 : 0));
        C595280NGh c595280NGh = this.LIZLLL;
        if (c595280NGh != null) {
            GsonUtil.LIZ.getClass();
            jSONObject.putOpt("alg_info", GsonUtil.LIZIZ(c595280NGh));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shopping_mall_ai_result", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.event.AIResultEvent", "com.ss.android.ugc.aweme.commerce.sdk.mall.event.AIResultEvent", "sendEvent", "()V", "0");
    }

    public C595270NGg(Integer num, Boolean bool, Boolean bool2, C595280NGh c595280NGh) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = c595280NGh;
    }
}
