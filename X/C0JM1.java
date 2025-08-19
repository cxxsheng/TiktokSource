package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.subscribe.util.SubscribeMsgShowRecordUtil;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JM1, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JM1 {
    public final String LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public final String LJ;
    public int LJFF;
    public long LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateMsgAuthShowRecord{appId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", userId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", lastTotalShowCount=");
        sb.append(this.LIZJ);
        sb.append(", lastShowTime=");
        sb.append(this.LIZLLL);
        sb.append(", templateId='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", lastTplShowCount=");
        sb.append(this.LJFF);
        sb.append(", lastTplShowTime=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        JSONObject jSONObjectLIZ = new C477550IhK(SubscribeMsgShowRecordUtil.getSharedPreference(this.LIZ).getString("auth_show_record", "")).LIZ();
        JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject(this.LIZIZ);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(this.LJ);
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        try {
            jSONObjectOptJSONObject2.put("lastTplShowTime", this.LJI);
            jSONObjectOptJSONObject2.put("lastTplShowCount", this.LJFF);
            jSONObjectOptJSONObject.put(this.LJ, jSONObjectOptJSONObject2);
            jSONObjectOptJSONObject.put("lastShowTotalCount", this.LIZJ);
            jSONObjectOptJSONObject.put("lastShowTime", this.LIZLLL);
            jSONObjectLIZ.put(this.LIZIZ, jSONObjectOptJSONObject);
            SubscribeMsgShowRecordUtil.getSharedPreference(this.LIZ).edit().putString("auth_show_record", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ)).apply();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.uti.sub18", "sa", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("SubscribeMsgShowRecordUtil", "", e);
        }
    }

    public C0JM1(SubscribeMsgShowRecordUtil subscribeMsgShowRecordUtil, String str) {
        this.LIZ = subscribeMsgShowRecordUtil.getAppContext().getAppInfo().getAppId();
        this.LIZIZ = subscribeMsgShowRecordUtil.getUserIdentifier();
        this.LJ = str;
    }

    public C0JM1(String str, String str2, int i, long j, String str3, int i2, long j2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = str3;
        this.LJFF = i2;
        this.LJI = j2;
    }
}
