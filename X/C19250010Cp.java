package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10Cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19250010Cp {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;

    public final void LIZIZ() throws JSONException {
        this.LIZLLL = SystemClock.elapsedRealtime();
        C109X.LIZ("PerformanceMonitor", "onRenderView tabName=" + this.LIZ + ", lastRequestTime=" + this.LIZIZ + ", netResponseTime=" + this.LIZJ);
        if (this.LIZIZ != 0 && this.LIZJ != 0) {
            if (!this.LJIIIIZZ || Intrinsics.areEqual(this.LJII, "refresh")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_code", this.LJ);
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, this.LJFF);
                jSONObject.put("query_duration", this.LIZJ - this.LIZIZ);
                jSONObject.put("tab_name", this.LIZ);
                jSONObject.put("enter_from", this.LIZ);
                jSONObject.put("show_duration", SystemClock.elapsedRealtime() - this.LIZJ);
                jSONObject.put("action", this.LJII);
                jSONObject.put("total_duration", SystemClock.elapsedRealtime() - this.LIZIZ);
                jSONObject.put("log_id", this.LJI);
                jSONObject.put("build_duration", this.LIZLLL - this.LIZJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_channel_refresh", jSONObject, "com.ss.android.ugc.aweme.pad_impl.utils.PerformanceMonitor", "com.ss.android.ugc.aweme.pad_impl.utils.PerformanceMonitor", "onRenderView", "()V", "0");
                this.LJIIIIZZ = true;
            }
            this.LIZIZ = 0L;
            this.LIZJ = 0L;
        }
    }

    public C19250010Cp(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabName;
        this.LJII = "open";
    }

    public final void LIZ(int i, long j, String action, String str, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetResponse code=");
        sb.append(i);
        sb.append(", lastRequestTime=");
        sb.append(this.LIZIZ);
        sb.append("，action=");
        sb.append(action);
        sb.append(", tabName=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(str);
        C109X.LIZ("PerformanceMonitor", StringBuilderCache.release(sb));
        if (this.LIZJ > 0 && this.LIZIZ > 0) {
            return;
        }
        this.LJII = action;
        this.LIZIZ = j;
        this.LIZJ = SystemClock.elapsedRealtime();
        this.LJ = i;
        this.LJFF = str;
        this.LJI = str2;
    }
}
