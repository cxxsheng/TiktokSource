package Y;

import X.C1751630vZe;
import X.C1IIR;
import X.C1IIU;
import X.C1IIV;
import X.C2370751HkU;
import X.C2370771HkW;
import X.C2370781HkX;
import X.C2370841Hkd;
import X.C559630LqQ;
import X.InterfaceC2371071Hl0;
import android.content.Context;
import android.media.MediaRecorder;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.state.QuietState;
import com.bytedance.ies.safemode.SmartProtected.state.SmartProtectedStateMachine;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ARunnableS23S0110000_52 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS23S0110000_52 aRunnableS23S0110000_52) throws JSONException {
        boolean z;
        C2370751HkU c2370751HkU = (C2370751HkU) aRunnableS23S0110000_52.l0;
        boolean z2 = aRunnableS23S0110000_52.z1;
        if (c2370751HkU.LJI == null) {
            c2370751HkU.LJI = SmartProtectedStateMachine.LIZLLL(c2370751HkU.LJFF);
        }
        SmartProtectedStateMachine smartProtectedStateMachine = c2370751HkU.LJI;
        if (smartProtectedStateMachine != null && !smartProtectedStateMachine.LJIIIIZZ) {
            if (!z2) {
                C2370781HkX.LJIJI.LIZJ();
            }
            if (C2370751HkU.LJIIIIZZ()) {
                c2370751HkU.LJI.LJII();
            }
        }
        if (!C2370751HkU.LJIIIIZZ()) {
            c2370751HkU.LIZ.shutdown();
        }
        if (!c2370751HkU.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!C2370751HkU.LJII(jCurrentTimeMillis)) {
                z = false;
            } else {
                long j = C2370781HkX.LJIJI.LJIIIZ;
                InterfaceC2371071Hl0 interfaceC2371071Hl0LIZ = c2370751HkU.LJI.LIZ();
                if (interfaceC2371071Hl0LIZ instanceof QuietState) {
                    QuietState quietState = (QuietState) interfaceC2371071Hl0LIZ;
                    if (!quietState.LJIIIZ) {
                        Context context = c2370751HkU.LJFF;
                        Gson gson = C2370771HkW.LIZ;
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                        JSONObject jSONObject = new JSONObject();
                        C2370841Hkd.LIZIZ("SafeModeReporter", "addEnterRollBackStack safemode_roll_back_start_success");
                        C2370771HkW.LIZ(context, jSONObject);
                        C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_roll_back_start_success", jSONObject);
                    } else {
                        Context context2 = c2370751HkU.LJFF;
                        long j2 = jCurrentTimeMillis - j;
                        int i = quietState.LJIIJ;
                        Gson gson2 = C2370771HkW.LIZ;
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("reachType", i);
                            jSONObject2.put("startTime", j);
                            jSONObject2.put("quietTime", j2);
                            C2370841Hkd.LIZIZ("SafeModeReporter", "addEnterRollBackStack safemode_start_success");
                            C2370771HkW.LIZ(context2, jSONObject2);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rstsu", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "safemode_start_success", jSONObject2);
                    }
                }
                z = true;
            }
            c2370751HkU.LIZIZ = z;
            synchronized (c2370751HkU.LIZ) {
                if (c2370751HkU.LIZIZ) {
                    c2370751HkU.LIZ.shutdown();
                }
            }
        }
    }

    public static final void run$1(ARunnableS23S0110000_52 aRunnableS23S0110000_52) {
        C1IIR c1iir = (C1IIR) aRunnableS23S0110000_52.l0;
        boolean z = aRunnableS23S0110000_52.z1;
        c1iir.LIZLLL.LIZ(false);
        MediaRecorder mediaRecorder = c1iir.LIZIZ;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.setOnErrorListener(null);
                MediaRecorderEntry.stop(c1iir.LIZIZ, TokenCert.with("bpea-creator_feedback_audio_stop"));
                c1iir.LIZIZ.reset();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.cre4", "rea1sto", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LIZJ(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop exception = ");
                sb.append(StackTraceUtils.getStackTraceString(e));
                IMLog.e("CreatorAudioRecordManager", StringBuilderCache.release(sb));
            }
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - c1iir.LJ;
        if (jUptimeMillis < 1000) {
            IMLog.i("< mMinDuration");
            File file = c1iir.LJFF;
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            C1IIV c1iiv = c1iir.LIZLLL;
            AudioRecordStatus audioRecordStatus = AudioRecordStatus.RRCORD_ERROR;
            C1751630vZe c1751630vZe = new C1IIU().LIZ;
            c1751630vZe.LIZLLL = -1;
            c1iiv.LIZIZ(audioRecordStatus, c1751630vZe);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isCancel: ");
        sb2.append(z);
        IMLog.i(StringBuilderCache.release(sb2));
        if (z) {
            File file2 = c1iir.LJFF;
            if (file2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            C1IIV c1iiv2 = c1iir.LIZLLL;
            AudioRecordStatus audioRecordStatus2 = AudioRecordStatus.RECORD_CANCEL;
            C1IIU c1iiu = new C1IIU();
            c1iiu.LIZ.getClass();
            c1iiv2.LIZIZ(audioRecordStatus2, c1iiu.LIZ);
            return;
        }
        C1IIV c1iiv3 = c1iir.LIZLLL;
        AudioRecordStatus audioRecordStatus3 = AudioRecordStatus.RECORD_COMPLETE;
        C1IIU c1iiu2 = new C1IIU();
        c1iiu2.LIZ.getClass();
        c1iiu2.LIZ.LIZ = c1iir.LJFF;
        Long lValueOf = Long.valueOf(jUptimeMillis);
        C1751630vZe c1751630vZe2 = c1iiu2.LIZ;
        c1751630vZe2.LIZIZ = lValueOf;
        c1iiv3.LIZIZ(audioRecordStatus3, c1751630vZe2);
    }

    public ARunnableS23S0110000_52(C1IIR c1iir, int i) {
        this.$t = i;
        this.l0 = c1iir;
        this.z1 = false;
    }

    public ARunnableS23S0110000_52(C2370751HkU c2370751HkU, boolean z, int i) {
        this.$t = i;
        this.l0 = c2370751HkU;
        this.z1 = z;
    }
}
