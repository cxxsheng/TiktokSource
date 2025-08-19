package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0WQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827310WQs {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context) {
        if (context == null) {
            C1160410gC4.LIZJ("NiuGeckoHelper", "try get gecko base dir, but context is null, return null");
            return null;
        }
        try {
            return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "luckycat_gecko_root_dir").getAbsolutePath();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.LuckyCatGeckoHelper", "ggecbasdir", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            C1160410gC4.LIZIZ("NiuGeckoHelper", O.C("get geckoBaseDir Throwable : ", th.getMessage()));
            return null;
        }
    }
}
