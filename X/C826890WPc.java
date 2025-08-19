package X;

import android.content.SharedPreferences;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0WPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826890WPc {
    public static SharedPreferences LIZ;

    public static SharedPreferences.Editor LIZ() {
        return LIZIZ().edit();
    }

    public static SharedPreferences LIZIZ() {
        if (LIZ == null) {
            LIZ = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "xi_gua_live_sp", 0);
        }
        return LIZ;
    }
}
