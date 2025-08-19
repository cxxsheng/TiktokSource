package X;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.route_monitor.ComponentType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iY6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250950iY6 implements Handler.Callback {
    public static Handler.Callback a;
    public static final C1250950iY6 b = new C1250950iY6();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static boolean LIZ(Message message) {
        C1251120iYN c1251120iYN;
        String str;
        List<InterfaceC1252730iay> list = C1252670ias.a;
        int i = message.what;
        if (i != 113) {
            if (i == 115) {
                ComponentType componentType = ComponentType.SERVICE;
                C1251020iYD c1251020iYD = AbstractC1251030iYE.LIZ;
                boolean z = C1252670ias.i;
                C1252670ias.i = false;
                c1251020iYD.getClass();
                C1252670ias.LJJI(componentType, C1251020iYD.LIZ(message, z));
            }
        } else {
            ComponentType componentType2 = ComponentType.RECEIVER;
            boolean z2 = C1252670ias.i;
            C1252670ias.i = false;
            Object obj = message.obj;
            Intrinsics.checkExpressionValueIsNotNull(obj, "receiverMsg.obj");
            Intent intent = (Intent) C1250930iY4.LIZIZ(obj, "intent");
            if (intent != null) {
                C1251120iYN.LJIIL.getClass();
                c1251120iYN = C1251090iYK.LIZIZ(intent, z2);
                if (c1251120iYN.LJII.length() > 0) {
                    Object obj2 = message.obj;
                    Intrinsics.checkExpressionValueIsNotNull(obj2, "receiverMsg.obj");
                    ActivityInfo activityInfo = (ActivityInfo) C1250930iY4.LIZIZ(obj2, "info");
                    if (activityInfo == null || (str = activityInfo.name) == null) {
                        str = "";
                    }
                    c1251120iYN.LJII = str;
                }
            } else {
                C1251120iYN.LJIIL.getClass();
                c1251120iYN = new C1251120iYN(z2, 3);
                c1251120iYN.LJIIIIZZ = componentType2;
            }
            C1252670ias.LJJI(componentType2, c1251120iYN);
        }
        Handler.Callback callback = a;
        if (callback == null) {
            return false;
        }
        return callback.handleMessage(message);
    }
}
