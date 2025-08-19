package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.data.DefaultGsonHolder;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549180qJ7 {
    public long LIZ;
    public int LIZIZ = -1;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public C1549210qJA LJIIIZ;

    public final void LIZIZ(String str, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJFF = true;
        LIZJ(AppContextManager.INSTANCE.getApplicationContext(), str, j, jSONObject, jSONObject2);
    }

    public final void LJ(long j, long j2, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = jSONObject2;
        JSONObject jSONObject4 = jSONObject;
        if (j2 > 0 && this.LJI != null) {
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            try {
                jSONObject4.put("is_ad_event", ProfileManager.VERSION);
                jSONObject4.put("tag", "draw_ad");
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                jSONObject3.put("present_url", this.LJI);
                jSONObject3.put("container_type", "bullet");
                jSONObject4.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw1.web17", "trsensta9sta5", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV1(AppContextManager.INSTANCE.getApplicationContext(), "ad_wap_stat", "umeng", "stay_page", String.valueOf(j2), j, jSONObject4);
            }
        }
    }

    public final void LIZ(String str, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "about:blank") && !this.LIZLLL && !this.LJ) {
            this.LIZJ = System.currentTimeMillis();
            this.LJ = true;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            JSONObject jSONObject3 = jSONObject;
            LIZJ(appContextManager.getApplicationContext(), str, j, jSONObject3, jSONObject2);
            Context applicationContext = appContextManager.getApplicationContext();
            C1549210qJA c1549210qJA = this.LJIIIZ;
            if (c1549210qJA != null && c1549210qJA.LIZLLL().LIZLLL() > 0) {
                if (jSONObject3 == null) {
                    try {
                        jSONObject3 = new JSONObject();
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw1.web17", "sendPreloadStat", "org/json/JSONException", ProfileManager.VERSION);
                        return;
                    }
                }
                ArrayList<C1549250qJE> arrayListLIZIZ = c1549210qJA.LIZIZ();
                if (c1549210qJA.LIZLLL().LIZIZ() < 0.5f) {
                    c1549210qJA.LJFF(new ArrayList<>(0));
                }
                jSONObject3.put("ad_extra_data", GsonProtectorUtils.toJson((Gson) DefaultGsonHolder.LIZ.getValue(), PreloadAdWebHelper.LJFF));
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    iAppLogDepend.onEventV1(applicationContext, "ad_wap_stat", null, "landing_page_resource_detail", String.valueOf(j), 0L, jSONObject3);
                }
                c1549210qJA.LJFF(arrayListLIZIZ);
            }
        }
    }

    public final void LIZJ(Context context, String str, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = true;
        LIZLLL(context, str, j, jSONObject, jSONObject2, null);
    }

    public final void LIZLLL(Context context, String str, long j, JSONObject jSONObject, JSONObject jSONObject2, String str2) {
        String str3;
        long j2;
        JSONObject jSONObject3 = jSONObject2;
        String str4 = str;
        JSONObject jSONObject4 = jSONObject;
        if (context == null || this.LIZ == 0 || j <= 0) {
            return;
        }
        boolean z = this.LIZLLL;
        String str5 = TrackLoadSettingsAtom.TYPE;
        if (!z && this.LJ && !this.LJFF) {
            C1549510qJe c1549510qJe = C1033090csi.LIZ;
            if (c1549510qJe.LIZ() != null) {
                c1549510qJe.LIZ().LJ();
            }
            str3 = "load_finish";
        } else {
            str3 = TrackLoadSettingsAtom.TYPE;
        }
        try {
            NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(context);
            if (networkTypeFast == NetworkUtils.NetworkType.NONE) {
                return;
            }
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            jSONObject4.put("ac", NetworkUtils.getNetworkAccessType(networkTypeFast));
            if (TextUtils.isEmpty(str2)) {
                if (this.LJFF) {
                    str5 = "load_fail";
                } else {
                    long jCurrentTimeMillis = this.LIZJ;
                    if (jCurrentTimeMillis > 0) {
                        str5 = str3;
                        j2 = this.LIZ;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j2 = this.LIZ;
                    }
                    long j3 = jCurrentTimeMillis - j2;
                    if (networkTypeFast == NetworkUtils.NetworkType.WIFI) {
                        if (j3 < 1) {
                            return;
                        }
                    } else if (j3 < 1) {
                        return;
                    }
                    if (j3 <= 0) {
                        return;
                    } else {
                        jSONObject4.put("duration", Math.min(j3, 90000L));
                    }
                }
            } else {
                str5 = str2;
            }
            if (str4 == null && (str4 = this.LJI) == null) {
                return;
            }
            jSONObject4.put("is_ad_event", ProfileManager.VERSION);
            jSONObject4.put("tag", "draw_ad");
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            jSONObject3.put("next_url", str4);
            int i = this.LIZIZ;
            if (i != -1) {
                jSONObject3.put("preload_status", i);
            }
            jSONObject3.put("container_type", "bullet");
            jSONObject4.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV1(context, "ad_wap_stat", "umeng", str5, String.valueOf(j), 0L, jSONObject4);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw1.web17", "trsensta5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
