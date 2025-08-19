package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C627202Pz {
    public static final Field LIZ(Class cls) {
        Field field = null;
        while (cls != null && !Intrinsics.areEqual(cls.getName(), Object.class.getName())) {
            try {
                field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{"mReferrer"});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ref9", "gfie", "java/lang/Exception", ProfileManager.VERSION);
                field = null;
            }
            if (field != null) {
                break;
            }
            cls = cls.getSuperclass();
        }
        return field;
    }
}
