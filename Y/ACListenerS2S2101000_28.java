package Y;

import X.C0H7R;
import X.C1301700jrx;
import X.C1302040jsV;
import X.C1302770jtg;
import X.C2370751HkU;
import X.C2370771HkW;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Process;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SafeModeActivity;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ACListenerS2S2101000_28 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i3;
    public Object l2;
    public String s0;
    public String s1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS2S2101000_28 aCListenerS2S2101000_28, DialogInterface dialogInterface, int i) throws JSONException {
        C2370751HkU.LIZIZ().getClass();
        C1301700jrx c1301700jrx = new C1301700jrx();
        c1301700jrx.LIZIZ = 2;
        c1301700jrx.LIZ = System.currentTimeMillis();
        C1302770jtg.LIZJ(c1301700jrx);
        C1302770jtg.LIZIZ(System.currentTimeMillis());
        C1302040jsV c1302040jsVLIZIZ = C1302040jsV.LIZIZ(aCListenerS2S2101000_28.s0, aCListenerS2S2101000_28.s1);
        int i2 = aCListenerS2S2101000_28.i3;
        Gson gson = C2370771HkW.LIZ;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reachType", i2);
            jSONObject.put("crash", c1302040jsVLIZIZ.LIZLLL());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rbutcan1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_dialog_button_exit_v2", jSONObject);
        ((SafeModeActivity) aCListenerS2S2101000_28.l2).finish();
        SafeModeActivity safeModeActivity = (SafeModeActivity) aCListenerS2S2101000_28.l2;
        Intrinsics.checkNotNullParameter(safeModeActivity, "<this>");
        C0H7R.LIZIZ(safeModeActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
    }

    public static final void onClick$0(ACListenerS2S2101000_28 aCListenerS2S2101000_28, DialogInterface dialogInterface, int i) throws JSONException {
        SafeModeActivity safeModeActivity = (SafeModeActivity) aCListenerS2S2101000_28.l2;
        if (safeModeActivity.a == null) {
            safeModeActivity.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = (View) ((LinkedHashMap) safeModeActivity.a).get(Integer.valueOf(R.id.loading_view));
        if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(safeModeActivity, R.id.loading_view);
            if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById != null) {
                safeModeActivity.a.put(Integer.valueOf(R.id.loading_view), viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = null;
            }
        }
        viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById.setVisibility(0);
        C2370751HkU.LIZIZ().getClass();
        C1301700jrx c1301700jrx = new C1301700jrx();
        c1301700jrx.LIZIZ = 1;
        c1301700jrx.LIZ = System.currentTimeMillis();
        C1302770jtg.LIZJ(c1301700jrx);
        C1302770jtg.LIZIZ(System.currentTimeMillis());
        C1302040jsV c1302040jsVLIZIZ = C1302040jsV.LIZIZ(aCListenerS2S2101000_28.s0, aCListenerS2S2101000_28.s1);
        int i2 = aCListenerS2S2101000_28.i3;
        Gson gson = C2370771HkW.LIZ;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reachType", i2);
            jSONObject.put("crash", c1302040jsVLIZIZ.LIZLLL());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rbutcle1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_dialog_button_clean_v2", jSONObject);
        Executor executorDelegateExecutor = AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
        final SafeModeActivity safeModeActivity2 = (SafeModeActivity) aCListenerS2S2101000_28.l2;
        final String str = aCListenerS2S2101000_28.s0;
        final String str2 = aCListenerS2S2101000_28.s1;
        final int i3 = aCListenerS2S2101000_28.i3;
        executorDelegateExecutor.execute(new Runnable() { // from class: X.0jry
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C2370751HkU c2370751HkULIZIZ = C2370751HkU.LIZIZ();
                SafeModeActivity safeModeActivity3 = safeModeActivity2;
                c2370751HkULIZIZ.getClass();
                C2370801HkZ.LJIIIZ(safeModeActivity3).clearAll();
                Keva.getRepo("ab_repo_cold_boot").clear();
                if ("ab_repo_cold_boot".equals(C2370781HkX.LJIJ)) {
                    C2370781HkX.LJIJI.LIZLLL();
                }
                C2370781HkX.LJIJI.LIZIZ.clearData(new String[]{C2370781HkX.LJIJ, "safe_mode_v2_status", "safe_mode_v2_event"});
                C1302040jsV c1302040jsVLIZIZ2 = C1302040jsV.LIZIZ(str, str2);
                int i4 = i3;
                Gson gson2 = C2370771HkW.LIZ;
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("reachType", i4);
                    jSONObject2.put("crash", c1302040jsVLIZIZ2.LIZLLL());
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.sa.saf", "rcle1su", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "safemode_clean_success_v2", jSONObject2);
                C2370771HkW.LJI("reportCleanSuccess", new ExceptionManager.ExceptionRecord(str, str2, 0L, ""), "LOG_TYPE_PROTECTOR_REACH_EXCEPTION");
                safeModeActivity2.finish();
                SafeModeActivity safeModeActivity4 = safeModeActivity2;
                Intrinsics.checkNotNullParameter(safeModeActivity4, "<this>");
                C0H7R.LIZIZ(safeModeActivity4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            }
        });
    }

    public ACListenerS2S2101000_28(int i, SafeModeActivity safeModeActivity, C1302040jsV c1302040jsV, String str, String str2, int i2) {
        this.$t = i2;
        this.l2 = safeModeActivity;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i;
    }
}
