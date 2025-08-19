package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.popup.gold.NormalGoldTrigger;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LZ6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LZ6 {
    public static C856600XcF LIZ;
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NormalGoldPopup_<clinit>_handler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ(String schema) {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) currentActivity) != null) {
            Bundle bundle = new Bundle();
            bundle.putString("douyin_dialog_url", schema);
            NormalGoldTrigger normalGoldTrigger = NormalGoldTrigger.LIZ;
            normalGoldTrigger.getClass();
            PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(normalGoldTrigger)}, new ALambdaS844S0100000_13(bundle, 746));
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, AppContextManager.INSTANCE.getApplicationContext(), componentActivity), normalGoldTrigger);
        }
    }
}
