package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C446820HXh {
    public int LIZ = 1;
    public int LIZIZ = 1;
    public String LIZJ = "";
    public boolean LIZLLL;
    public boolean LJ;

    public final int hashCode() {
        int iHashCode;
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((((i + iHashCode) * 31) + (this.LIZLLL ? 1 : 0)) * 31) + (this.LJ ? 1 : 0);
    }

    public final JSONObject LIZ() {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("partner_package_max_tried_times", this.LIZ);
            jSONObject.put("try_delay_seconds", this.LIZIZ);
            jSONObject.put("backup_package", this.LIZJ);
            int i2 = 1;
            if (this.LIZLLL) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("enable_backup_package", i);
            if (!this.LJ) {
                i2 = 0;
            }
            jSONObject.put("enable_start_service_hook", i2);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.be.Partner$Service$XmStartServiceHook", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C446820HXh)) {
            return false;
        }
        C446820HXh c446820HXh = (C446820HXh) obj;
        if (this.LIZ == c446820HXh.LIZ && this.LIZIZ == c446820HXh.LIZIZ && this.LIZLLL == c446820HXh.LIZLLL && this.LJ == c446820HXh.LJ) {
            String str = this.LIZJ;
            String str2 = c446820HXh.LIZJ;
            if (str == str2 || (str != null && str.equals(str2))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
