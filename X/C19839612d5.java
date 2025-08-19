package X;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12d5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19839612d5 implements InterfaceC21706719qY {
    public volatile boolean LIZ = Setting.LIZLLL().LIZJ("scc_sb_url_bloom_enable", false);
    public volatile C21708819qt LIZIZ;
    public volatile String LIZJ;
    public volatile String LIZLLL;
    public volatile int LJ;

    @Override // X.InterfaceC21706719qY
    public final void LIZ(JSONObject jSONObject) {
    }

    public C19839612d5() throws JSONException, NoSuchAlgorithmException {
        if (this.LIZ) {
            LIZJ(Setting.LIZLLL().LJ(-1, "scc_sb_url_bloom_mode"), Setting.LIZLLL().LJII("scc_sb_url_bloom_data"), Setting.LIZLLL().LJII("scc_sb_url_bloom_version"));
        }
        Setting.LIZLLL();
        C21701619pj.LJ().LIZ(this);
    }

    @Override // X.InterfaceC21706719qY
    public final void LIZIZ(JSONObject jSONObject, boolean z) throws JSONException, NoSuchAlgorithmException {
        if (z) {
            this.LIZ = Setting.LIZLLL().LIZJ("scc_sb_url_bloom_enable", false);
            if (this.LIZ) {
                String strLJII = Setting.LIZLLL().LJII("scc_sb_url_bloom_data");
                String strLJII2 = Setting.LIZLLL().LJII("scc_sb_url_bloom_version");
                int iLJ = Setting.LIZLLL().LJ(-1, "scc_sb_url_bloom_mode");
                if (!strLJII.equals(this.LIZJ) || !strLJII2.equals(this.LIZLLL) || iLJ != this.LJ) {
                    LIZJ(iLJ, strLJII, strLJII2);
                }
            }
        }
    }

    public final void LIZJ(int i, String str, String str2) throws JSONException, NoSuchAlgorithmException {
        String strLIZ;
        if (!this.LIZ) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                this.LIZIZ = null;
            } else if (!str.equals(this.LIZJ)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.LIZIZ = C21708819qt.LIZ(Base64.decode(str, 8));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("scc_high_risk_bloom_parse_result", "success");
                    jSONObject.put("scc_high_risk_bloom_version", str2);
                    jSONObject.put("scc_high_risk_bloom_parse_cost", jCurrentTimeMillis2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.SBHighRiskBlocklist", "in", "org/json/JSONException", ProfileManager.VERSION);
                }
                EventStatistics.LJFF(EventType.SCC_HIGH_RISK_BLOCKLIST_LOAD.getEventCode(), jSONObject);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.cloudservice.SBHighRiskBlocklist", "in", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZIZ = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SBHighConfidenceBlocklist load BloomFilter fail: ");
            sb.append(e2);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("scc_high_risk_bloom_parse_result", e2.toString());
                jSONObject2.put("scc_high_risk_bloom_version", str2);
                if (str != null) {
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        messageDigest.update(str.getBytes());
                        strLIZ = C21699319pM.LIZ(messageDigest.digest());
                    } catch (NoSuchAlgorithmException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ly.we.uti.StringUtils", "MD5String", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                        strLIZ = "";
                    }
                    jSONObject2.put("scc_high_risk_bloom_data_md5", strLIZ);
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ly.we.cloudservice.SBHighRiskBlocklist", "in", "java/lang/Exception", ProfileManager.VERSION);
                EventStatistics.LJFF(EventType.SCC_HIGH_RISK_BLOCKLIST_LOAD.getEventCode(), jSONObject2);
                this.LIZJ = str;
                this.LIZLLL = str2;
                this.LJ = i;
            }
            EventStatistics.LJFF(EventType.SCC_HIGH_RISK_BLOCKLIST_LOAD.getEventCode(), jSONObject2);
        }
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i;
    }
}
