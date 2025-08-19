package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21666019jz {
    public static final List<String> LJ = Collections.singletonList("BgSessionTaskModel");
    public final Context LIZ;
    public final C21664719jm LIZIZ;
    public final C21661419jF LIZJ;
    public final C21664919jo LIZLLL;

    public final void LIZ() {
        this.LIZLLL.LJJLIL.LJFF(0, LJ, "[Task] clear task session sp", new Object[0]);
        LJ("");
    }

    public final String LIZIZ() {
        if (this.LIZLLL.getInitConfig() != null) {
            return this.LIZLLL.getInitConfig().LJJI;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applog_task@");
        sb.append(this.LIZLLL.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(C21667319kC c21667319kC) {
        if (c21667319kC == null) {
            return;
        }
        this.LIZLLL.LJJLIL.LJFF(0, LJ, "[Task] saveTaskSessionToSp : {}", c21667319kC);
        LJ(c21667319kC.LIZ());
    }

    public final void LJ(String str) {
        if (str == null) {
            str = "";
        }
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZ, LIZIZ(), 0).edit();
            editorEdit.putString("key_task_session", str);
            editorEdit.apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.ta.BgSessionTaskModel", "saveTaskSessionToSp", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean LIZJ(C21667319kC c21667319kC) {
        int i;
        if (c21667319kC == null) {
            return false;
        }
        try {
            C21666519k4 c21666519k4 = new C21666519k4();
            C21664919jo c21664919jo = this.LIZLLL;
            if (c21664919jo.LJIIL != null) {
                c21664919jo.LJIIL.k.LIZ(c21666519k4);
            }
            c21666519k4.b = c21667319kC.LIZ;
            c21666519k4.d = c21667319kC.LIZIZ;
            c21666519k4.D = 1;
            if (!TextUtils.isEmpty(c21667319kC.LIZLLL)) {
                c21666519k4.C = c21667319kC.LIZLLL;
            }
            if (!TextUtils.isEmpty(c21667319kC.LJFF)) {
                c21666519k4.B = c21667319kC.LJFF;
            }
            c21666519k4.x = Math.max(0L, (c21667319kC.LJII - c21667319kC.LIZ) - c21667319kC.LJIIIIZZ);
            c21666519k4.y = c21667319kC.LJII;
            boolean z = c21667319kC.LIZJ;
            boolean z2 = c21667319kC.LJ;
            if (!z) {
                if (!z2) {
                    i = 1;
                } else {
                    i = 3;
                }
            } else if (!z2) {
                i = 2;
            } else {
                i = 4;
            }
            c21666519k4.A = Integer.valueOf(i);
            JSONObject jSONObject = c21667319kC.LJI;
            if (jSONObject != null) {
                c21666519k4.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            if (this.LIZJ.LIZJ) {
                JSONObject jSONObjectLIZ = this.LIZJ.LIZ();
                C0WQH.LIZ(jSONObjectLIZ);
                InterfaceC21418218l7 interfaceC21418218l7 = this.LIZLLL.LJIILL;
                if (interfaceC21418218l7 != null) {
                    try {
                        ((C21659319iu) interfaceC21418218l7).LIZ(jSONObjectLIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.ta.BgSessionTaskModel", "saveTaskSessionToPack", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LIZLLL.LJJJJL.LJ(StatsCountKeys.PACK_ERROR_COUNT, 1);
                        this.LIZLLL.LJJLIL.LJIILLIIL(LJ, "header custom callback updateHeader error", th, new Object[0]);
                    }
                }
                this.LIZLLL.LJJLIL.LJFF(0, LJ, "[Task] save task session to db : {}", c21667319kC);
                C21664619jl c21664619jl = new C21664619jl();
                c21664619jl.LJJIJL(this.LIZLLL.LJIIIIZZ, jSONObjectLIZ, null, c21666519k4, null, new JSONArray[]{null, null, null}, new long[]{-1, -1, -1}, null, null, 9);
                this.LIZIZ.LJJIFFI(c21664619jl, true, null, null);
                return true;
            }
            return false;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.app1.ta.BgSessionTaskModel", "saveTaskSessionToPack", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZLLL.LJJLIL.LJIILLIIL(LJ, "[Task] Save task session to pack failed", th2, new Object[0]);
            return false;
        }
    }

    public C21666019jz(C21664919jo c21664919jo, C21664719jm c21664719jm, C21661419jF c21661419jF) {
        this.LIZIZ = c21664719jm;
        this.LIZJ = c21661419jF;
        this.LIZLLL = c21664919jo;
        this.LIZ = c21664919jo.LJIIIZ;
        C0H2A.LJFF().LJ(new Runnable() { // from class: X.19k7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21666019jz c21666019jz = this.a;
                String string = KevaSpAopHook.getSharedPreferences(c21666019jz.LIZ, c21666019jz.LIZIZ(), 0).getString("key_task_session", "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        String strOptString = jSONObject.optString("session_id", "");
                        C21667319kC c21667319kC = new C21667319kC();
                        c21667319kC.LIZIZ = strOptString;
                        c21667319kC.LIZ = C12ZC.LJIIIZ(jSONObject, "start_time");
                        c21667319kC.LIZJ = jSONObject.optBoolean("is_front_continuous", false);
                        c21667319kC.LIZLLL = jSONObject.optString("front_session_id", "");
                        c21667319kC.LJ = jSONObject.optBoolean("is_end_continuous", false);
                        c21667319kC.LJFF = jSONObject.optString("end_session_id", "");
                        c21667319kC.LJII = C12ZC.LJIIIZ(jSONObject, "latest_end_time");
                        c21667319kC.LJIIIIZZ = C12ZC.LJIIIZ(jSONObject, "non_task_time");
                        c21667319kC.LJIIIZ = C12ZC.LJIIIZ(jSONObject, "tea_event_index");
                        c21667319kC.LJI = jSONObject.optJSONObject("flatParams");
                        this.a.LIZJ(c21667319kC);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.ta.TaskSession", "fstr", "java/lang/Throwable", ProfileManager.VERSION);
                        C21668519kO.LJIJJ().LJIILL("[Task] get session from string failed", th, new Object[0]);
                    }
                }
                this.a.LIZ();
            }
        });
    }
}
