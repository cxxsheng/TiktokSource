package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19810812Wh {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final C11H3 LJ = new C11H3();
    public String LJFF;

    public final void LJIIIIZZ(String str) {
        this.LJ.LIZIZ("log_extra", str);
    }

    public final void LIZJ(Long l) {
        String string;
        if (l == null) {
            string = null;
        } else {
            string = l.toString();
        }
        this.LIZJ = string;
    }

    public final void LJ(Aweme aweme) {
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            LJFF(AwemeRawAdExtensions.LIZIZ(aweme));
        }
    }

    public final void LJII(Long l) {
        String string;
        if (l == null) {
            string = null;
        } else {
            string = l.toString();
        }
        this.LIZLLL = string;
    }

    public final void LJIIIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LJ.LIZIZ("refer", str);
        }
    }

    public final void LIZ(Object obj) {
        this.LJ.LIZIZ("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), obj));
    }

    public final void LIZLLL(long j) {
        C11H3 c11h3 = this.LJ;
        c11h3.getClass();
        try {
            c11h3.LIZ().put("duration", j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adl1", "pu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LJFF(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            LIZJ(awemeRawAd.getCreativeId());
            LJII(awemeRawAd.getGroupId());
            LJIIIIZZ(awemeRawAd.getLogExtra());
        }
    }

    public final void LJI(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.LJ.LIZIZ(next, jSONObject.opt(next));
            }
        }
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                if (this.LJ.LIZ().has("ad_extra_data")) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(this.LJ.LIZ(), "ad_extra_data");
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                    return;
                }
                this.LJ.LIZIZ("ad_extra_data", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adl4", "adExtraData", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIJ(Context context) {
        String str;
        String str2;
        Context applicationContext = context;
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        this.LJ.LIZIZ("is_ad_event", ProfileManager.VERSION);
        String networkAccessType = NetworkUtils.getNetworkAccessType(applicationContext);
        if (!StringUtils.isEmpty(networkAccessType)) {
            this.LJ.LIZIZ("nt", networkAccessType);
        }
        long j = 0;
        if (TextUtils.isEmpty(this.LJFF)) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            String str3 = this.LIZ;
            String str4 = this.LIZIZ;
            JSONObject jSONObject = this.LJ.LIZ;
            String str5 = this.LIZJ;
            if (str5 != null && str5.matches("[+-]?\\d+")) {
                str2 = this.LIZJ;
            } else {
                str2 = "0";
            }
            try {
                String str6 = this.LIZLLL;
                if (str6 != null) {
                    j = Long.parseLong(str6);
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adl4", "ggrid", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            iFeedRawAdLogServiceLJLLI.onV1AdEvent(applicationContext, str3, str4, jSONObject, str2, Long.valueOf(j));
        } else {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI2 = FeedRawAdLogServiceImpl.LJLLI();
            String str7 = this.LIZ;
            String str8 = this.LIZIZ;
            JSONObject jSONObject2 = this.LJ.LIZ;
            String str9 = this.LIZJ;
            if (str9 != null && str9.matches("[+-]?\\d+")) {
                str = this.LIZJ;
            } else {
                str = "0";
            }
            try {
                String str10 = this.LIZLLL;
                if (str10 != null) {
                    j = Long.parseLong(str10);
                }
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.adl4", "ggrid", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            iFeedRawAdLogServiceLJLLI2.onV1AdEvent(applicationContext, str7, str8, jSONObject2, str, Long.valueOf(j), this.LJFF);
        }
        synchronized (C19810912Wi.class) {
            if (C19810912Wi.LIZ == null) {
                C19810912Wi.LIZ = this;
                this.LIZ = null;
                this.LIZIZ = null;
                this.LIZJ = null;
                this.LIZLLL = null;
                this.LJFF = null;
                this.LJ.LIZ = null;
            }
        }
    }
}
