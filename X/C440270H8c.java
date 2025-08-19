package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hotfix.common.utils.DigestUtils;
import com.bytedance.hotfix.common.utils.ProcessUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0H8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440270H8c {
    public static volatile C440270H8c LIZJ;
    public static final Object LIZLLL = new Object();
    public final SharedPreferences LIZ;
    public final List<Long> LIZIZ;

    public C440270H8c(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, O.C("crash_alarm_", DigestUtils.md5Hex(ProcessUtils.getCurrentProcessName(context))), 0);
        this.LIZ = sharedPreferences;
        String[] strArrSplit = sharedPreferences.getString("crash_time", "").split(";");
        this.LIZIZ = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str : strArrSplit) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (jCurrentTimeMillis - Long.parseLong(str) < 3600000) {
                        ((ArrayList) this.LIZIZ).add(Long.valueOf(Long.parseLong(str)));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.fra4.FrankieCrashRescuer", "<i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
