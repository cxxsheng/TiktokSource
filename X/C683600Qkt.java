package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Qkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683600Qkt {
    @JvmStatic
    public static InterfaceC690800QwV LIZ(ObjectContainer objectContainer) {
        InterfaceC690800QwV interfaceC690800QwV = null;
        if (objectContainer != null) {
            try {
                interfaceC690800QwV = (InterfaceC690800QwV) objectContainer.LJIILIIL(null, InterfaceC690800QwV.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.flowcontrol.shootsource.CameraShootSource$Companion", "optAwemeRecordFlowControlApi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return interfaceC690800QwV;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return interfaceC690800QwV;
    }
}
