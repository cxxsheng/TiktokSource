package X;

import android.text.TextUtils;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513040pMp {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final JSONObject LJ = new JSONObject();

    public final void LIZ() throws JSONException {
        this.LJ.put("is_ad_event", ProfileManager.VERSION);
        try {
            if (TextUtils.isEmpty(this.LIZIZ)) {
                if (!this.LJ.has("category")) {
                    this.LJ.put("category", "umeng");
                }
            } else {
                this.LJ.put("category", this.LIZIZ);
            }
            if (!TextUtils.isEmpty(this.LIZ)) {
                this.LJ.put("tag", this.LIZ);
            }
            if (!TextUtils.isEmpty(this.LIZJ)) {
                this.LJ.put("label", this.LIZJ);
            }
            Long longOrNull = null;
            if (!TextUtils.isEmpty(this.LIZLLL)) {
                this.LJ.put("creativeId", this.LIZLLL);
                if (!this.LJ.has("value")) {
                    JSONObject jSONObject = this.LJ;
                    String str = this.LIZLLL;
                    if (str != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                    }
                    jSONObject.putOpt("value", longOrNull);
                }
            }
            String str2 = this.LIZJ;
            if (str2 != null && str2.length() > 0) {
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = str2;
                c1541980q7V.LIZJ(this.LJ);
                c1541980q7V.LJFF(false);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.ut.AdLogTask$Log", "senasv3", "org/json/JSONException", ProfileManager.VERSION);
            e.getMessage();
        }
    }
}
