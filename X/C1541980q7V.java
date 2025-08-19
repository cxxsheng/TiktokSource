package X;

import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541980q7V {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final JSONObject LJ = new JSONObject();
    public String LJFF;
    public String LJI;

    public final void LIZLLL() throws JSONException {
        if (Intrinsics.areEqual(this.LJ.optString("is_ad_event"), ProfileManager.VERSION)) {
            LIZ((JSONObject) SifLog.LIZ.getValue());
        }
    }

    public final void LJ() throws JSONException {
        C1355210lGG.LIZLLL(this.LJ, "is_ad_event", ProfileManager.VERSION);
        LIZLLL();
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            String str = this.LIZ;
            String str2 = this.LIZIZ;
            long j = this.LIZJ;
            long j2 = this.LIZLLL;
            JSONObject jSONObject = this.LJ;
            String str3 = this.LJI;
            if (str3 == null) {
                str3 = "umeng";
            }
            iAdEventDepend.onAdEvent(str, str2, j, j2, jSONObject, str3);
        }
    }

    public final void LIZJ(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            C1355210lGG.LIZJ(this.LJ, jSONObject);
        }
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && jSONObject.length() > 0) {
            JSONObject jSONObjectOptJSONObject = this.LJ.optJSONObject("ad_extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            C1355210lGG.LIZJ(jSONObjectOptJSONObject, jSONObject);
            C1355210lGG.LIZLLL(this.LJ, "ad_extra_data", jSONObjectOptJSONObject);
        }
    }

    public final void LJFF(boolean z) {
        if (z) {
            C1355210lGG.LIZLLL(this.LJ, "is_ad_event", ProfileManager.VERSION);
        }
        C1355210lGG.LIZLLL(this.LJ, "category", "umeng");
        if (C1355210lGG.LIZ(this.LIZ)) {
            C1355210lGG.LIZLLL(this.LJ, "tag", this.LIZ);
        }
        if (C1355210lGG.LIZ(this.LIZIZ)) {
            C1355210lGG.LIZLLL(this.LJ, "label", this.LIZIZ);
        }
        long j = this.LIZJ;
        if (j > 0) {
            C1355210lGG.LIZLLL(this.LJ, "value", Long.valueOf(j));
        }
        C1355210lGG.LIZLLL(this.LJ, "params_for_special", "unify_ad_sdk");
        LIZLLL();
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            String str = this.LJFF;
            if (str == null) {
                str = "";
            }
            iAdEventDepend.onEventV3(str, this.LJ);
        }
    }

    public final void LIZIZ(Object obj, String str) throws JSONException {
        if (C1355210lGG.LIZ(str) && obj != null) {
            C1355210lGG.LIZLLL(this.LJ, str, obj);
        }
    }
}
