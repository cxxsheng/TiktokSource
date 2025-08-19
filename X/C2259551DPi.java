package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259551DPi extends AbstractC2259571DPk {
    public final List<String> LIZIZ;
    public final InterfaceC2259561DPj LIZJ;
    public final String LIZLLL;

    @Override // X.InterfaceC2259561DPj
    public final String getFrom() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2259561DPj
    public final void onStart() {
        this.LIZ = System.currentTimeMillis();
        InterfaceC2259561DPj interfaceC2259561DPj = this.LIZJ;
        if (interfaceC2259561DPj != null) {
            interfaceC2259561DPj.onStart();
        }
    }

    public final String LIZLLL() {
        String strJoinToString$default;
        List<String> list = this.LIZIZ;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public C2259551DPi(List<String> list, InterfaceC2259561DPj interfaceC2259561DPj) {
        String from;
        this.LIZIZ = list;
        this.LIZJ = interfaceC2259561DPj;
        if (interfaceC2259561DPj != null) {
            from = interfaceC2259561DPj.getFrom();
        } else {
            from = null;
        }
        this.LIZLLL = from;
    }

    @Override // X.InterfaceC2259561DPj
    public final void onProgress(int i, long j, long j2) {
        InterfaceC2259561DPj interfaceC2259561DPj = this.LIZJ;
        if (interfaceC2259561DPj != null) {
            interfaceC2259561DPj.onProgress(i, j, j2);
        }
    }

    @Override // X.InterfaceC2259561DPj
    public final void LIZIZ(Exception exc, Integer num, String str) {
        int iIntValue;
        String strLIZ;
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", LIZLLL());
                jSONObject.put("from", this.LIZLLL);
                jSONObject.put("tools_use_downloader", true);
                if (exc == null) {
                    strLIZ = "null exception";
                } else {
                    strLIZ = C1785210wRo.LIZ(exc);
                }
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strLIZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rea16.do.abs81", "ofai1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TerminalMonitor.monitorStatusRate("aweme_download_error_rate", 1, jSONObject);
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        String strLIZLLL = LIZLLL();
        String str2 = this.LIZLLL;
        try {
            JSONObject jSONObject2 = new JSONObject();
            C2178221A6n c2178221A6n = C14CC.LIZ;
            jSONObject2.put("netWorkQuality", c2178221A6n.LIZIZ().toString());
            jSONObject2.put("netWorkSpeed", (int) c2178221A6n.LIZJ());
            jSONObject2.put("errorDesc", str);
            jSONObject2.put("errorCode", String.valueOf(iIntValue));
            jSONObject2.put("errorUrl", strLIZLLL);
            jSONObject2.put("from", str2);
            C1271630j5S.monitorCommonLog("aweme_movie_download_log", "", jSONObject2);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.ev.awe49", "ler", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        InterfaceC2259561DPj interfaceC2259561DPj = this.LIZJ;
        if (interfaceC2259561DPj != null) {
            interfaceC2259561DPj.LIZIZ(exc, num, str);
        }
    }

    @Override // X.InterfaceC2259561DPj
    public final void LIZJ(String url, int i, Aweme aweme, String fullFilePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
            EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
            eventJsonBuilder.addValuePair("duration", Long.valueOf(jCurrentTimeMillis));
            eventJsonBuilder.addValuePair("tools_use_downloader", Boolean.TRUE);
            eventJsonBuilder.addValuePair("from", this.LIZLLL);
            eventJsonBuilder.addValuePair("url", LIZLLL());
            eventJsonBuilder.addValuePair("cur_url", url);
            TerminalMonitor.monitorStatusRate("aweme_download_error_rate", 0, eventJsonBuilder.build());
        }
        InterfaceC2259561DPj interfaceC2259561DPj = this.LIZJ;
        if (interfaceC2259561DPj != null) {
            interfaceC2259561DPj.LIZJ(url, i, aweme, fullFilePath);
        }
    }
}
