package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pOE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513910pOE {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final JSONObject LJ = new JSONObject();

    public final void LIZ() throws JSONException {
        IAppLogDepend iAppLogDepend;
        String category;
        this.LJ.put("is_ad_event", ProfileManager.VERSION);
        try {
            Long longOrNull = null;
            if (TextUtils.isEmpty(this.LIZIZ)) {
                if (!this.LJ.has("category")) {
                    IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
                    if (iAppLogDepend2 != null) {
                        category = iAppLogDepend2.getCategory(true);
                    } else {
                        category = null;
                    }
                    if (!TextUtils.isEmpty(category)) {
                        this.LJ.put("category", category);
                    }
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
            if (str2 != null && str2.length() > 0 && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                iAppLogDepend.onEventV3Json(str2, this.LJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.ut.AdLogTask$Log", "senasv3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
