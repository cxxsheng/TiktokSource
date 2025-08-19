package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2CommonRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2DiamondRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2ResourceRequestParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975700bO9 {
    public final HomepageRefreshParams LIZ;
    public final NearbyC2CommonRequestParams LIZIZ;
    public final NearbyC2DiamondRequestParams LIZJ;
    public final C975910bOU LIZLLL;
    public final NearbyC2ResourceRequestParams LJ;
    public final C973600bKl LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975700bO9)) {
            return false;
        }
        C975700bO9 c975700bO9 = (C975700bO9) obj;
        return Intrinsics.areEqual(this.LIZ, c975700bO9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c975700bO9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c975700bO9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c975700bO9.LIZLLL) && Intrinsics.areEqual(this.LJ, c975700bO9.LJ) && Intrinsics.areEqual(this.LJFF, c975700bO9.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        NearbyC2DiamondRequestParams nearbyC2DiamondRequestParams = this.LIZJ;
        int iHashCode2 = (iHashCode + (nearbyC2DiamondRequestParams == null ? 0 : nearbyC2DiamondRequestParams.hashCode())) * 31;
        C975910bOU c975910bOU = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c975910bOU == null ? 0 : c975910bOU.hashCode())) * 31;
        NearbyC2ResourceRequestParams nearbyC2ResourceRequestParams = this.LJ;
        int iHashCode4 = (iHashCode3 + (nearbyC2ResourceRequestParams == null ? 0 : nearbyC2ResourceRequestParams.hashCode())) * 31;
        C973600bKl c973600bKl = this.LJFF;
        return iHashCode4 + (c973600bKl != null ? c973600bKl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2HomepageRequestParams(homepageRefreshParams=");
        sb.append(this.LIZ);
        sb.append(", commonRequestParams=");
        sb.append(this.LIZIZ);
        sb.append(", diamondRequestParams=");
        sb.append(this.LIZJ);
        sb.append(", feedRequestParams=");
        sb.append(this.LIZLLL);
        sb.append(", resourceRequestParams=");
        sb.append(this.LJ);
        sb.append(", event=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ(NearbyPageType pageType) {
        Map<String, Object> mapEmptyMap;
        Map<String, Object> fieldMap;
        Map<String, Object> fieldMap2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        HashMap map = new HashMap();
        Map<String, Object> fieldMap3 = this.LIZIZ.toFieldMap();
        if (fieldMap3 != null) {
            map.putAll(fieldMap3);
        }
        NearbyC2DiamondRequestParams nearbyC2DiamondRequestParams = this.LIZJ;
        if (nearbyC2DiamondRequestParams != null && (fieldMap2 = nearbyC2DiamondRequestParams.toFieldMap()) != null) {
            map.putAll(fieldMap2);
        }
        C975910bOU c975910bOU = this.LIZLLL;
        if (c975910bOU != null) {
            try {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C021T.LIZIZ(), c975910bOU);
                Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                mapEmptyMap = C021S.LJIIJ(jSONObjectAnyToJSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.nea139", "tfiema", "org/json/JSONException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            if (mapEmptyMap != null) {
                map.putAll(mapEmptyMap);
            }
        }
        NearbyC2ResourceRequestParams nearbyC2ResourceRequestParams = this.LJ;
        if (nearbyC2ResourceRequestParams != null && (fieldMap = nearbyC2ResourceRequestParams.toFieldMap()) != null) {
            map.putAll(fieldMap);
        }
        if (GrouponFeedUsingSaasExperiment.LIZ(pageType)) {
            map.put("life_mall_feeds_config", String.valueOf(((C970840bGJ) GrouponFeedUsingSaasExperiment.LIZIZ.getValue()).LIZJ()));
            map.put("dito_version", "0.0.3");
        }
        map.put("bff_params", new C831740WdF(GrouponFeedUsingSaasExperiment.LIZ(pageType)).toString());
        return map;
    }

    public C975700bO9(HomepageRefreshParams homepageRefreshParams, NearbyC2CommonRequestParams commonRequestParams, NearbyC2DiamondRequestParams nearbyC2DiamondRequestParams, C975910bOU c975910bOU, NearbyC2ResourceRequestParams nearbyC2ResourceRequestParams, C973600bKl c973600bKl) {
        Intrinsics.checkNotNullParameter(homepageRefreshParams, "homepageRefreshParams");
        Intrinsics.checkNotNullParameter(commonRequestParams, "commonRequestParams");
        this.LIZ = homepageRefreshParams;
        this.LIZIZ = commonRequestParams;
        this.LIZJ = nearbyC2DiamondRequestParams;
        this.LIZLLL = c975910bOU;
        this.LJ = nearbyC2ResourceRequestParams;
        this.LJFF = c973600bKl;
    }
}
