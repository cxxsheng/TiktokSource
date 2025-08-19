package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20724215wT {
    public static WeakReference<InterfaceC20723815wP> LIZ;

    public static void LIZ(Context context, C763260Tq5 config, Function2 dialogFactory) {
        InterfaceC20723815wP interfaceC20723815wP;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dialogFactory, "dialogFactory");
        if (context == null) {
            return;
        }
        WeakReference<InterfaceC20723815wP> weakReference = LIZ;
        if (weakReference != null && weakReference.get() != null && (interfaceC20723815wP = weakReference.get()) != null && interfaceC20723815wP.isShow()) {
            try {
                InterfaceC20723815wP interfaceC20723815wP2 = weakReference.get();
                if (interfaceC20723815wP2 != null) {
                    interfaceC20723815wP2.hideSheet();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.q.qui13", "squishwtedi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        InterfaceC20723815wP interfaceC20723815wP3 = (InterfaceC20723815wP) dialogFactory.invoke(context, config);
        interfaceC20723815wP3.showSheet();
        LIZ = new WeakReference<>(interfaceC20723815wP3);
    }

    public static void LIZIZ(Context context, String str, HashMap mobs, Function1 sendAction) {
        Intrinsics.checkNotNullParameter(mobs, "mobs");
        Intrinsics.checkNotNullParameter(sendAction, "sendAction");
        C763260Tq5 c763260Tq5 = new C763260Tq5();
        c763260Tq5.LJII = sendAction;
        c763260Tq5.LJIIJ = str;
        c763260Tq5.LJIIJJI = true;
        c763260Tq5.LJIIL = mobs;
        LIZ(context, c763260Tq5, AFLambdaS437S0000000_24.get$arr$(16));
    }
}
