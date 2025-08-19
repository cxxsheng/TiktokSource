package X;

import android.content.ComponentName;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URISyntaxException;
import org.json.JSONObject;

/* renamed from: X.0HXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446770HXc {
    public final String LIZ;
    public String LIZIZ;
    public final Intent LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final JSONObject LJFF;
    public final boolean LJI;
    public final String LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C446770HXc.class == obj.getClass()) {
            return TextUtils.equals(this.LIZ, ((C446770HXc) obj).LIZ);
        }
        return false;
    }

    public C446770HXc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.LIZ = jSONObject.optString("pkg_name");
            String strOptString = jSONObject.optString("uri");
            this.LIZIZ = strOptString;
            if (!TextUtils.isEmpty(strOptString)) {
                Intent uri = Intent.parseUri(this.LIZIZ, 0);
                this.LIZJ = uri;
                ComponentName component = uri.getComponent();
                if (component != null) {
                    this.LJII = component.getClassName();
                }
            }
            this.LIZLLL = jSONObject.optString("partner_name");
            this.LJ = jSONObject.optInt("strategy");
            this.LJFF = jSONObject.optJSONObject("extraJson");
            this.LJI = jSONObject.optBoolean("is_installed_sdk");
            this.LJIIIZ = jSONObject.optString("type");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.be.ActivityPartner", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C446770HXc(JSONObject jSONObject, String str, String str2, String str3, String str4, int i, boolean z) {
        this.LIZIZ = str2;
        this.LIZ = str;
        try {
            this.LIZJ = Intent.parseUri(str2, 0);
        } catch (URISyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.be.ActivityPartner", "<i", "java/net/URISyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZLLL = str3;
        this.LJ = i;
        this.LJFF = jSONObject;
        this.LJI = z;
        this.LJIIIZ = str4;
    }
}
