package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0fvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150430fvy {
    public final List<String> LIZ;
    public final SharedPreferences LIZIZ;

    public C1150430fvy() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sp_show_share_guide_cache", 0);
        this.LIZIZ = sharedPreferences;
        try {
            this.LIZ = JsonParseUtils.LIZIZ(sharedPreferences.getString("cached_video_id", ""), String.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.gu.sho102", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.LIZ == null) {
            this.LIZ = new ArrayList();
        }
    }

    public final boolean LIZIZ(String str) {
        return this.LIZ.contains(str);
    }

    public final void LIZ(String str) {
        if (this.LIZ.contains(str)) {
            return;
        }
        if (this.LIZ.size() >= 20) {
            this.LIZ.remove(0);
        }
        this.LIZ.add(str);
        this.LIZIZ.edit().putString("cached_video_id", JsonParseUtils.LIZLLL(this.LIZ)).apply();
    }
}
