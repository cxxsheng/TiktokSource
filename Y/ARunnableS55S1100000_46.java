package Y;

import O.O;
import X.C2178761A8p;
import X.C2178841A8x;
import X.C2185631AZa;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.main.MainPageFragment;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ARunnableS55S1100000_46 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void run$0(ARunnableS55S1100000_46 aRunnableS55S1100000_46) {
        ((MainPageFragment) aRunnableS55S1100000_46.l1).lambda$dismissAllBottomBubble$9(aRunnableS55S1100000_46.s0);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS55S1100000_46 aRunnableS55S1100000_46) {
        VideoEventManager.instance.addMergeEvent(aRunnableS55S1100000_46.s0, (JSONObject) aRunnableS55S1100000_46.l1);
    }

    public static final void run$3(ARunnableS55S1100000_46 aRunnableS55S1100000_46) {
        C2185631AZa c2185631AZa = (C2185631AZa) aRunnableS55S1100000_46.l1;
        String str = aRunnableS55S1100000_46.s0;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(c2185631AZa.LIZ, str));
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("EventSaver", O.C("saved event deleted: ", str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.eve2", "lam89", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void run$1(ARunnableS55S1100000_46 aRunnableS55S1100000_46) throws JSONException {
        String str = aRunnableS55S1100000_46.s0;
        JSONObject jSONObject = (JSONObject) aRunnableS55S1100000_46.l1;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEventV2 monitorName ");
            sb.append(str);
            TTVideoEngineLog.i("AppLogEngineUploader", StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(str)) {
            C2178841A8x.LIZIZ();
            if (C2178841A8x.LIZLLL != null) {
                try {
                    jSONObject.putOpt("params_for_special", "videoplayer_monitor");
                    jSONObject.put("auto_report", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2178841A8x.LIZLLL, null, new Object[]{str, jSONObject});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.log.app28", "lamev2$", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("upload error ");
                        sb2.append(e);
                        TTVideoEngineLog.e("AppLogEngineUploader", StringBuilderCache.release(sb2));
                    }
                }
            }
            VideoEventManager.showEvent(jSONObject);
            C2178761A8p.LIZ.getClass();
        }
    }

    public ARunnableS55S1100000_46(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
