package X;

import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.JvmStatic;

@ABKey("AnrMainThreadOptV2")
/* renamed from: X.0I1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464040I1n {
    public static int LIZ = -1;

    @JvmStatic
    public static final void LIZ() {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sp_app_attach_cost_opt", 0).edit();
            editorEdit.putInt("main_thread_opt_ab", ABManager.getInstance().getIntValue(true, "AnrMainThreadOptV2", 31744, 0));
            editorEdit.apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.AnrMainThreadOptV2", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
