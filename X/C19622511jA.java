package X;

import android.util.Log;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19622511jA {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC19618611iX LIZ(PureWidget view, C19672811rH name) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(name, "name");
        return LIZIZ(view.obtainStore(), name);
    }

    public static InterfaceC19618611iX LIZIZ(Store store, C19672811rH name) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC19618611iX interfaceC19618611iXBl1 = null;
        try {
            interfaceC19618611iXBl1 = store.bl1(name, null);
            return interfaceC19618611iXBl1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.sve", "obtcon52", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            GameCPLogger.LIZIZ("SVEUtils-obtainConstant", stackTraceString);
            return interfaceC19618611iXBl1;
        }
    }
}
