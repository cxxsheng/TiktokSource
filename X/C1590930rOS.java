package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rOS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590930rOS {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(InterfaceC1586860rHt action) {
        InterfaceC1591430rPG interfaceC1591430rPG;
        Intrinsics.checkNotNullParameter(action, "action");
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        C1445900ncX c1445900ncX = C1596210rWy.LJI;
        c1445900ncX.getClass();
        try {
            interfaceC1591430rPG = (InterfaceC1591430rPG) ((HashMap) c1445900ncX.LIZ).get(InterfaceC1591300rP3.class);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.tex9.co.pro259", "gpro3", "java/lang/ClassCastException", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e);
            interfaceC1591430rPG = null;
        }
        InterfaceC1591300rP3 interfaceC1591300rP3 = (InterfaceC1591300rP3) interfaceC1591430rPG;
        if (interfaceC1591300rP3 != null && action.LIZIZ().getSchemaUrl() != null) {
            return interfaceC1591300rP3.LIZ(action.LIZIZ().getSchemaUrl());
        }
        return false;
    }
}
