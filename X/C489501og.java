package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.Regex;

/* renamed from: X.01og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489501og {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, List list) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (LIZIZ((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str, String str2) {
        try {
            return new Regex(str).matches(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.n.im.con1.NetworkMatchConfigManager", "safeMatch", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                C1243490iM4.LIZLLL().d("Timon-net-monitor-", O.C("Regex match with error pattern ", str));
                return false;
            }
            return false;
        }
    }
}
