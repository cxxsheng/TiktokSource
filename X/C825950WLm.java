package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.comonui.TuringAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0WLm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825950WLm {
    public static volatile C825950WLm LIZJ;
    public int LIZ;
    public WeakReference<TuringAlertDialog> LIZIZ;

    public final void LIZIZ(final String str, final Map<String, String> map, final Map<String, String> map2, final InterfaceC826000WLr interfaceC826000WLr) {
        HashMap map3 = new HashMap();
        map3.put("Content-Type", "application/json; charset=utf-8");
        new C825890WLg(str, map, map2, map3).LIZJ(new InterfaceC825920WLj() { // from class: X.0WLn
            @Override // X.InterfaceC825920WLj
            public final void LIZ(C825910WLi c825910WLi) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("====>onResponse:mRetryNum=");
                sb.append(this.LJ.LIZ);
                sb.append(":response=");
                sb.append(c825910WLi);
                StringBuilderCache.release(sb);
                int i = c825910WLi.LIZ;
                if (i == 200) {
                    C825990WLq c825990WLq = (C825990WLq) interfaceC826000WLr;
                    c825990WLq.LIZJ.a.onSuccess(c825990WLq.LIZ, c825990WLq.LIZIZ);
                    EventReport.LJJJJLI(0, c825990WLq.LIZJ.b, "");
                    return;
                }
                C825950WLm c825950WLm = this.LJ;
                int i2 = c825950WLm.LIZ;
                if (i2 < 1) {
                    c825950WLm.LIZ = i2 + 1;
                    c825950WLm.LIZIZ(str, map, map2, interfaceC826000WLr);
                } else {
                    c825950WLm.LIZ(str, map, map2, i, c825910WLi.LIZJ, interfaceC826000WLr);
                }
            }

            @Override // X.InterfaceC825920WLj
            public final void onError(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("====>onError:mRetryNum=");
                sb.append(this.LJ.LIZ);
                sb.append(":throwable");
                sb.append(th);
                StringBuilderCache.release(sb);
                C825950WLm c825950WLm = this.LJ;
                int i = c825950WLm.LIZ;
                if (i < 1) {
                    c825950WLm.LIZ = i + 1;
                    c825950WLm.LIZIZ(str, map, map2, interfaceC826000WLr);
                } else {
                    c825950WLm.LIZ(str, map, map2, 3, "", interfaceC826000WLr);
                }
            }
        });
    }

    public final void LIZ(String str, Map<String, String> map, Map<String, String> map2, int i, String str2, InterfaceC826000WLr interfaceC826000WLr) {
        Activity topActivity;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null && (topActivity = bdTuringConfig.getTopActivity()) != null) {
            try {
                TimonTransmit.android_app_Activity_runOnUiThread(topActivity, new RunnableC825970WLo(this, topActivity, interfaceC826000WLr, i, str2, str, map, map2));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.VerifyProtector", "handleFail", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ((C825990WLq) interfaceC826000WLr).LIZ(i, str2);
                return;
            }
        }
        ((C825990WLq) interfaceC826000WLr).LIZ(i, str2);
    }
}
