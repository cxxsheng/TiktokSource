package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.consumption.MonitorError;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ccm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023210ccm {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final HashMap<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1023210ccm)) {
            return false;
        }
        C1023210ccm c1023210ccm = (C1023210ccm) obj;
        return this.LIZ == c1023210ccm.LIZ && Intrinsics.areEqual(this.LIZIZ, c1023210ccm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1023210ccm.LIZJ) && this.LIZLLL == c1023210ccm.LIZLLL && Intrinsics.areEqual(this.LJ, c1023210ccm.LJ) && Intrinsics.areEqual(this.LJFF, c1023210ccm.LJFF) && Intrinsics.areEqual(this.LJI, c1023210ccm.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        HashMap<String, String> map = this.LJI;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedMonitorEntry(statusCode=");
        sb.append(this.LIZ);
        sb.append(", errorType=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", respStatusCode=");
        sb.append(this.LIZLLL);
        sb.append(", provider=");
        sb.append(this.LJ);
        sb.append(", logID=");
        sb.append(this.LJFF);
        sb.append(", extraParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        int i;
        int i2 = this.LIZ;
        MonitorError monitorError = MonitorError.SUCCESS;
        int i3 = 0;
        if (i2 == monitorError.getCode()) {
            i = 0;
        } else {
            i = 1;
        }
        if (this.LIZ != monitorError.getCode()) {
            i3 = this.LIZ;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("error_code", i3);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("error_msg", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("resp_status_code", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("provider", this.LJ);
        eventMapBuilderNewBuilder.appendParam("logid", this.LJFF);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.LJI);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final JSONObject LIZIZ() throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            int i2 = this.LIZ;
            MonitorError monitorError = MonitorError.SUCCESS;
            int i3 = 0;
            if (i2 == monitorError.getCode()) {
                i = 0;
            } else {
                i = 1;
            }
            if (this.LIZ != monitorError.getCode()) {
                i3 = this.LIZ;
            }
            jSONObject.put("status", i);
            jSONObject.put("error_code", i3);
            jSONObject.put("error_msg", this.LIZJ);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, this.LIZIZ);
            jSONObject.put("resp_status_code", this.LIZLLL);
            jSONObject.put("provider", this.LJ);
            jSONObject.put("logid", this.LJFF);
            jSONObject.put("extra_params", this.LJI);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.fee348", "tjob", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C1023210ccm(int i, String errorType, String errorMsg, int i2, String provider, String logID, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(logID, "logID");
        this.LIZ = i;
        this.LIZIZ = errorType;
        this.LIZJ = errorMsg;
        this.LIZLLL = i2;
        this.LJ = provider;
        this.LJFF = logID;
        this.LJI = map;
    }
}
