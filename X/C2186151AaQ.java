package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186151AaQ {
    public static final /* synthetic */ int LIZ = 0;

    public static C2186161AaR LIZ(Effect effect, InterfaceC2187131Ac0 interfaceC2187131Ac0, int i) {
        InterfaceC2187131Ac0 interfaceC2187131Ac02 = interfaceC2187131Ac0;
        if ((i & 2) != 0) {
            interfaceC2187131Ac02 = null;
        }
        Intrinsics.checkNotNullParameter(effect, "effect");
        try {
            return new C2186161AaR(effect.getName(), effect.getUnzipPath(), interfaceC2187131Ac02, effect, effect.getIcon_url().getUrl_list().get(0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro114", "c", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }
}
