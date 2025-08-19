package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.Collections;
import java.util.HashSet;

@ABKey("register_dex_filter_list")
/* renamed from: X.01Mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363101Mk {
    public static final HashSet<String> LIZ;

    @Group(isDefault = true)
    public static final String[] LIZIZ;

    static {
        HashSet<String> hashSet = new HashSet<>();
        LIZ = hashSet;
        String[] strArr = {""};
        LIZIZ = strArr;
        try {
            String[] stringArray = Keva.getRepo("ab_repo_cold_boot").getStringArray("KEY_REGISTER_DEX_FILTER_AB", strArr);
            if (stringArray != null) {
                strArr = stringArray;
            }
            Collections.addAll(hashSet, strArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.RegisterDexFilterAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("RegisterDexFilterAB", "static initializer error ", th);
        }
    }
}
