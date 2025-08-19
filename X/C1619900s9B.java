package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor;
import com.bytedance.android.livesdk.dynamicstrategy.impl.express.exception.SimpleExpressException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0s9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619900s9B implements InterfaceC498100JYn {
    public static final C1619900s9B LIZ = new C1619900s9B();

    @Override // X.InterfaceC498100JYn
    public final Object LIZ(String expression, Map<String, ? extends Object> args) throws JSONException {
        Intrinsics.checkNotNullParameter(expression, "expression");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return C2213501BdR.LIZ(expression, args);
        } catch (SimpleExpressException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.exe.ba.def54", "exe", "com/bytedance/android/livesdk/dynamicstrategy/impl/express/exception/SimpleExpressException", ProfileManager.VERSION);
            C1620030s9O.LJFF("unknown_strategy", expression, e);
            String message = e.getMessage();
            if (message == null) {
                message = "express error";
            }
            DynamicStrategyMonitor.LIZLLL("unknown_strategy", "unknown", expression, message);
            return Boolean.FALSE;
        }
    }
}
