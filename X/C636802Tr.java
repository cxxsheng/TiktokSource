package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C636802Tr implements InterfaceC636902Ts {
    public static final C636802Tr LIZ = new C636802Tr();

    @Override // X.InterfaceC636902Ts
    public final <T> T LIZ(String str, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            return (T) C1192580h1x.LIZIZ.fromJson(str, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.im.sea220", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
