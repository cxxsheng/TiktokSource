package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Ycn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882420Ycn {
    public final Map<String, String> LIZ = new ConcurrentHashMap();
    public final Map<String, String> LIZIZ = new ConcurrentHashMap();
    public final Gson LIZJ = new Gson();

    public static C882420Ycn LIZLLL() {
        return C1972707hK.LIZ;
    }

    public final String LIZ(LogPbBean logPbBean) {
        if (logPbBean == null) {
            return "";
        }
        return GsonProtectorUtils.toJson(this.LIZJ, logPbBean);
    }

    public final String LIZIZ(String str) {
        if (TextUtils.isEmpty(str) || !((ConcurrentHashMap) this.LIZ).containsKey(str)) {
            return "";
        }
        return (String) ((ConcurrentHashMap) this.LIZ).get(str);
    }

    public final String LJI(String str) {
        if (TextUtils.isEmpty(str) || !((ConcurrentHashMap) this.LIZIZ).containsKey(str)) {
            return "";
        }
        return (String) ((ConcurrentHashMap) this.LIZIZ).get(str);
    }

    public final String LJ(LogPbBean logPbBean) {
        if (logPbBean == null) {
            return "";
        }
        String imprId = logPbBean.getImprId();
        if (TextUtils.isEmpty(imprId)) {
            return "";
        }
        if (((ConcurrentHashMap) this.LIZ).containsKey(imprId)) {
            return (String) ((ConcurrentHashMap) this.LIZ).get(imprId);
        }
        String json = GsonProtectorUtils.toJson(this.LIZJ, logPbBean);
        ((ConcurrentHashMap) this.LIZ).put(imprId, json);
        return json;
    }

    public final String LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (((ConcurrentHashMap) this.LIZ).containsKey(str)) {
            return (String) ((ConcurrentHashMap) this.LIZ).get(str);
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(str);
        String json = GsonProtectorUtils.toJson(this.LIZJ, logPbBean);
        ((ConcurrentHashMap) this.LIZ).put(str, json);
        return json;
    }

    public final LogPbBean LIZJ(String str) {
        try {
            LogPbBean logPbBean = new LogPbBean();
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (((ConcurrentHashMap) this.LIZ).containsKey(str)) {
                String str2 = (String) ((ConcurrentHashMap) this.LIZ).get(str);
                if (!TextUtils.isEmpty(str2)) {
                    return (LogPbBean) GsonProtectorUtils.fromJson(C09E0.LIZ(), str2, LogPbBean.class);
                }
                return logPbBean;
            }
            return logPbBean;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.log19", "gawlpbbea1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJII(LogPbBean logPbBean, String str) {
        if (!TextUtils.isEmpty(str) && logPbBean != null && logPbBean.getImprId() != null) {
            ((ConcurrentHashMap) this.LIZ).put(str, GsonProtectorUtils.toJson(this.LIZJ, logPbBean));
        }
    }
}
