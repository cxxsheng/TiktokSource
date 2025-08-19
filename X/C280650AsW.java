package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0AsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280650AsW {
    public static void LIZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty("turing_live_detect_cfg") && !TextUtils.isEmpty(str)) {
            try {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "turing_live_detect_cfg", 0).edit();
                editorEdit.putString(str, ProfileManager.VERSION);
                editorEdit.commit();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ut.SPUtil", "puString", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
