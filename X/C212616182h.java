package X;

import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.182h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212616182h implements AVLog.ILogFilter {
    public final /* synthetic */ LiveTraceLogger LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // com.ss.avframework.utils.AVLog.ILogFilter
    public final /* synthetic */ void printJson(int i, String str, String str2, String str3, Throwable th) {
        AVLog.ILogFilter.CC.$default$printJson(this, i, str, str2, str3, th);
    }

    public C212616182h(LiveTraceLogger liveTraceLogger, String str) {
        this.LIZ = liveTraceLogger;
        this.LIZIZ = str;
    }

    @Override // com.ss.avframework.utils.AVLog.ILogFilter
    public final void print(int i, String str, String str2, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdktag", str);
            jSONObject.put("sdkmsg", str2);
            if (th != null) {
                jSONObject.put("throwable", th);
            }
            switch (i) {
                case 2:
                case 3:
                    this.LIZ.LIZJ(this.LIZIZ, jSONObject);
                    break;
                case 4:
                    this.LIZ.LJIIL(this.LIZIZ, jSONObject);
                    break;
                case 5:
                    this.LIZ.LJIILLIIL(this.LIZIZ, jSONObject);
                    break;
                case 6:
                case 7:
                    this.LIZ.LJII(this.LIZIZ, jSONObject);
                    break;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.co.RtcManager$Companion$logGuest$1", "pri3", "org/json/JSONException", ProfileManager.VERSION);
            HashMap map = new HashMap();
            map.put("errtag", e.getClass());
            map.put("AVLog.ILogFilter", e.getMessage());
            this.LIZ.LJI("RtcManager", map);
        }
    }

    @Override // com.ss.avframework.utils.AVLog.ILogFilter
    public final void print(int i, String str, String str2, String str3, Throwable th) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(' ');
        sb.append(str3);
        print(i, str, StringBuilderCache.release(sb), th);
    }
}
