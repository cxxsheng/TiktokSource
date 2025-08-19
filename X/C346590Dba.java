package X;

import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Dba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346590Dba {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i) {
        final boolean z = false;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getApplicationContext(), C333640Cvn.LIZJ(i), false, false);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BuyNowToast_showToast");
        transmitHandler.post(new Runnable() { // from class: X.0DbZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getApplicationContext(), C333640Cvn.LIZJ(i), z, z);
            }
        });
    }

    public static void LIZIZ(final String str) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            final boolean z = false;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getApplicationContext(), str, false, false);
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BuyNowToast_showToast");
            transmitHandler.post(new Runnable() { // from class: X.0Dbb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                    Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    eCHostUIService.showToast(applicationContext, str2, z, z);
                }
            });
        }
    }
}
