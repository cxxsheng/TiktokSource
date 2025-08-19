package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XG, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11XG {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public String LJFF;
    public long LJI;
    public JSONObject LJII;
    public JSONObject LJIIIIZZ;
    public List<String> LJIIIZ;
    public int LJIIJ;
    public Object LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public JSONObject LJIILL;

    public final C11XH LIZ() throws JSONException {
        if (TextUtils.isEmpty(this.LIZ)) {
            this.LIZ = "umeng";
        }
        JSONObject jSONObject = new JSONObject();
        if (this.LJII == null) {
            this.LJII = new JSONObject();
        }
        try {
            if (this.LJIILIIL) {
                this.LJIILJJIL = this.LIZJ;
                JSONObject jSONObject2 = new JSONObject();
                this.LJIILL = jSONObject2;
                if (this.LIZLLL) {
                    jSONObject2.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJII));
                } else {
                    Iterator<String> itKeys = this.LJII.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.LJIILL.put(next, this.LJII.get(next));
                    }
                }
                this.LJIILL.put("category", this.LIZ);
                this.LJIILL.put("tag", this.LIZIZ);
                this.LJIILL.put("value", this.LJ);
                this.LJIILL.put("ext_value", this.LJI);
                if (!TextUtils.isEmpty(this.LJIIL)) {
                    this.LJIILL.put("refer", this.LJIIL);
                }
                JSONObject jSONObject3 = this.LJIIIIZZ;
                if (jSONObject3 != null) {
                    this.LJIILL = C11UP.LIZLLL(jSONObject3, this.LJIILL);
                }
                if (this.LIZLLL) {
                    if (!this.LJIILL.has("log_extra") && !TextUtils.isEmpty(this.LJFF)) {
                        this.LJIILL.put("log_extra", this.LJFF);
                    }
                    this.LJIILL.put("is_ad_event", ProfileManager.VERSION);
                }
            }
            if (this.LIZLLL) {
                jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJII));
                if (!jSONObject.has("log_extra") && !TextUtils.isEmpty(this.LJFF)) {
                    jSONObject.put("log_extra", this.LJFF);
                }
                jSONObject.put("is_ad_event", ProfileManager.VERSION);
            } else {
                jSONObject.put(MiPushMessage.KEY_EXTRA, this.LJII);
            }
            if (!TextUtils.isEmpty(this.LJIIL)) {
                jSONObject.putOpt("refer", this.LJIIL);
            }
            JSONObject jSONObject4 = this.LJIIIIZZ;
            if (jSONObject4 != null) {
                jSONObject = C11UP.LIZLLL(jSONObject4, jSONObject);
            }
            this.LJII = jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.mo.DownloadEventModel$Builder", "bu", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "DownloadEventModel build");
        }
        return new C11XH(this);
    }
}
