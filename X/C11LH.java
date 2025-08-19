package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11LH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LH {
    public static void LIZ(CopyOnWriteArrayList copyOnWriteArrayList) throws JSONException {
        if (copyOnWriteArrayList == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C11WI c11wi = (C11WI) it.next();
                if (c11wi != null) {
                    jSONObject.put(String.valueOf(c11wi.LIZIZ), c11wi.LIZ());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.di.AdDownloadDialogSpHelper", "updateInfoToSp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        KevaSpAopHook.getSharedPreferences(C11XO.LIZ(), "sp_game_promote_ad_install_back_dialog", 0).edit().putString("key_uninstalled_list", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
    }
}
