package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.List;
import kotlin.jvm.internal.ALambdaS284S0300000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C456080Hnn {
    public static void LIZ(Activity activity, List agreementList, C456000Hnf listener, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(agreementList, "agreementList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (activity != null && !activity.isFinishing()) {
            C1804890wxY.LJIIIIZZ(appContext);
            BdpPool.runOnMain(new ALambdaS284S0300000_10(appContext, (BdpAppContext) agreementList, (List<? extends C614702Le>) listener, (InterfaceC1658606Ur) 0));
        }
    }
}
