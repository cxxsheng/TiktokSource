package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0IPV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPV {
    public int LIZ;
    public int LIZIZ;
    public JSONObject LIZJ;
    public byte[] LIZLLL;
    public Map<String, List<String>> LJ;

    public final boolean LIZ() {
        int i = this.LIZ;
        if (i != 207 && i != 214) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response:mErrorCode=");
        sb.append(this.LIZ);
        sb.append(", mServerErrorCode=");
        sb.append(this.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZJ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", mServerJson=");
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZJ));
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public C0IPV(int i) {
        this.LIZ = i;
    }

    public C0IPV(Throwable th) {
        this.LIZ = 207;
        th.getMessage();
    }

    public final void LIZIZ(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
        try {
            String str = "";
            if (this.LJ != null) {
                new ArrayList();
                Iterator<Map.Entry<String, List<String>>> it = this.LJ.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, List<String>> next = it.next();
                    if ("Alog_quota".equalsIgnoreCase(next.getKey())) {
                        List<String> value = next.getValue();
                        if (value.size() > 0) {
                            str = value.get(0);
                            break;
                        }
                    }
                }
            }
            this.LIZJ.putOpt("Alog_quota", str);
            String strOptString = this.LIZJ.optString("message");
            if (!TextUtils.isEmpty(strOptString)) {
                if (strOptString.equals("drop all data") || strOptString.equals("drop data")) {
                    this.LIZ = 213;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.Response", "setServerJson", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
