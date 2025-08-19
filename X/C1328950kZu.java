package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328950kZu {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(String str, Type type) {
        try {
            InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
            Intrinsics.checkNotNull(interfaceC1572150quALIZ);
            return interfaceC1572150quALIZ.getGson().fromJson(str, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.ut.add30", "fromJson$commerce_challenge_impl_release", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
