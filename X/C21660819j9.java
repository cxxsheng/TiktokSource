package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21660819j9 {
    public Context LIZ;

    public final void LIZ() {
        LIZJ("");
    }

    public C21660819j9(Context context) {
        this.LIZ = context.getApplicationContext();
        C21660719j8.LIZ(context);
        C0H2B.LJI().LJ(new Runnable() { // from class: X.19jA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string = KevaSpAopHook.getSharedPreferences(this.a.LIZ, C0I8S.LIZ, 0).getString("key_task_session", "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        String strOptString = jSONObject.optString("session_id", "");
                        C21661019jB c21661019jB = new C21661019jB();
                        c21661019jB.LIZIZ = strOptString;
                        c21661019jB.LIZ = C435810GwC.LIZ(jSONObject, "start_time");
                        c21661019jB.LIZJ = jSONObject.optBoolean("is_front_continuous", false);
                        c21661019jB.LIZLLL = jSONObject.optString("front_session_id", "");
                        c21661019jB.LJ = jSONObject.optBoolean("is_end_continuous", false);
                        c21661019jB.LJFF = jSONObject.optString("end_session_id", "");
                        c21661019jB.LJI = C435810GwC.LIZ(jSONObject, "latest_end_time");
                        c21661019jB.LJII = C435810GwC.LIZ(jSONObject, "non_task_time");
                        c21661019jB.LJIIIIZZ = C435810GwC.LIZ(jSONObject, "tea_event_index");
                        this.a.LIZIZ(c21661019jB);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.app1.ta.TaskSession", "fstr", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                this.a.LIZ();
            }
        });
    }

    public final void LIZLLL(C21661019jB c21661019jB) {
        if (c21661019jB == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveTaskSessionToSp : ");
        sb.append(c21661019jB);
        StringBuilderCache.release(sb);
        LIZJ(c21661019jB.LIZ());
    }

    public final void LIZJ(String str) {
        if (str == null) {
            str = "";
        }
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZ, C0I8S.LIZ, 0).edit();
            editorEdit.putString("key_task_session", str);
            editorEdit.apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.ta.TaskModel", "saveTaskSessionToSp", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(C21661019jB c21661019jB) {
        C21660719j8 c21660719j8LIZ = C21660719j8.LIZ(this.LIZ);
        c21660719j8LIZ.getClass();
        if (c21661019jB != null) {
            C21661019jB c21661019jB2 = new C21661019jB();
            c21661019jB2.LIZ = c21661019jB.LIZ;
            c21661019jB2.LIZIZ = c21661019jB.LIZIZ;
            c21661019jB2.LIZJ = c21661019jB.LIZJ;
            c21661019jB2.LIZLLL = c21661019jB.LIZLLL;
            c21661019jB2.LJ = c21661019jB.LJ;
            c21661019jB2.LJFF = c21661019jB.LJFF;
            c21661019jB2.LJI = c21661019jB.LJI;
            c21661019jB2.LJII = c21661019jB.LJII;
            c21661019jB2.LJIIIIZZ = c21661019jB.LJIIIIZZ;
            C21654819iB c21654819iB = new C21654819iB();
            c21654819iB.LIZ = c21661019jB2;
            AppLog appLog = AppLog.getInstance(c21660719j8LIZ.LIZ);
            if (appLog != null) {
                appLog.enqueue(c21654819iB);
            }
        }
    }
}
