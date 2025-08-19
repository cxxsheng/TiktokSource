package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18tT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21470018tT {
    public final IJsBridge LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public JSONObject LJ;
    public long LJFF;
    public int LJI;
    public int LJII;

    public final void LIZ() {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("status", Integer.valueOf(this.LIZIZ));
            if (this.LIZIZ == 0) {
                if (this.LIZJ) {
                    i = 0;
                } else {
                    i = 1;
                }
                jSONObject.putOpt("ad_unfinished", Integer.valueOf(i));
            }
            if (this.LIZLLL) {
                JSONObject jSONObject2 = new JSONObject();
                long j = this.LJFF;
                if (j > 0) {
                    jSONObject2.putOpt("ad_id", Long.valueOf(j));
                }
                if (this.LIZJ) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putOpt("duration", 0);
                    jSONObject3.putOpt("effective_inspire_time", Integer.valueOf(this.LJI));
                    jSONObject3.putOpt("play_time", Integer.valueOf(this.LJII));
                    jSONObject2.putOpt("time_info", jSONObject3);
                }
                JSONObject jSONObject4 = this.LJ;
                if (jSONObject4 != null) {
                    jSONObject2.putOpt("ad_callback_info", jSONObject4);
                }
                if (jSONObject2.length() > 0) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "novelToken.toString()");
                    jSONObject.putOpt("novel_token", C0HNT.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.j.VideoInspireAdFinishedEvent", "sen", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZ.sendJsEvent("videoInspireAdFinished", jSONObject);
    }

    public C21470018tT(IJsBridge jsBridge) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.LIZ = jsBridge;
    }
}
