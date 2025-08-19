package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VQV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VQV {
    public static volatile C0VQV LIZLLL = new C0VQV();
    public final C0VQW[] LIZ = C0VQW.LJIIIIZZ;
    public final C0VQW[] LIZIZ = C0VQW.LJIIIZ;
    public boolean LIZJ;

    public final void LIZLLL(Context context) {
        for (C0VQW c0vqw : this.LIZIZ) {
            c0vqw.LIZIZ = false;
        }
        LIZJ(context);
    }

    public final boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        for (C0VQW c0vqw : this.LIZ) {
            if (c0vqw.LIZIZ && !TextUtils.isEmpty(c0vqw.LIZ) && c0vqw.LIZ.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZJ(Context context) throws JSONException {
        if (context == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (C0VQW c0vqw : this.LIZIZ) {
            long j = c0vqw.LIZJ;
            if (j > 0) {
                try {
                    jSONObject.put(c0vqw.LIZ, j);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.pla.pla49", "sad", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (C0VQW c0vqw2 : this.LIZIZ) {
            if (c0vqw2.LIZIZ) {
                if (!z) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(c0vqw2.LIZ);
                z = false;
            }
        }
        String string = sb.toString();
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "com.ss.spipe_setting", 0).edit();
        editorEdit.putString("expire_platforms", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        editorEdit.putString("bind_platforms", string);
        SharedPrefsEditorCompat.apply(editorEdit);
        AccountLog.LIZJ("platformInfo", "sp saveData complete");
    }

    public final void LIZIZ(Context context) {
        JSONObject jSONObject;
        String[] strArrSplit;
        if (!this.LIZJ && context != null) {
            this.LIZJ = true;
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "com.ss.spipe_setting", 0);
            try {
                HashMap map = new HashMap();
                String string = sharedPreferences.getString("expire_platforms", null);
                String string2 = sharedPreferences.getString("bind_platforms", "");
                if (TextUtils.isEmpty(string)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(string);
                }
                for (C0VQW c0vqw : this.LIZIZ) {
                    if (!jSONObject.isNull(c0vqw.LIZ)) {
                        c0vqw.LIZJ = jSONObject.optLong(c0vqw.LIZ, -1L);
                    }
                }
                map.clear();
                if (!TextUtils.isEmpty(string2) && (strArrSplit = string2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length > 0) {
                    for (String str : strArrSplit) {
                        map.put(str, str);
                    }
                    for (C0VQW c0vqw2 : this.LIZIZ) {
                        if (map.containsKey(c0vqw2.LIZ)) {
                            c0vqw2.LIZIZ = true;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.pla.pla49", "lod", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
        }
    }
}
