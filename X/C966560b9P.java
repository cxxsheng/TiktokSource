package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0b9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966560b9P {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("local_life_shelf_pre_process", Integer.TYPE, 0);
            if (num != null) {
                if (num.intValue() == 1) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifePreProcessData", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
