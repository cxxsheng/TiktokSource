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

/* renamed from: X.0DuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358160DuF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final boolean z, final boolean z2) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (!StringsKt__StringsKt.isBlank(str2)) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                if (str == null) {
                    str = "";
                }
                eCHostUIService.showToast(applicationContext, str, z, z2);
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "OrderCommonToast_showToast");
            transmitHandler.post(new Runnable() { // from class: X.0DuG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECHostUIService eCHostUIService2 = ECHostUIService.INSTANCE;
                    Context applicationContext2 = ECAppInfoService.INSTANCE.getApplicationContext();
                    String str3 = str;
                    if (str3 == null) {
                        str3 = "";
                    }
                    eCHostUIService2.showToast(applicationContext2, str3, z, z2);
                }
            });
        }
    }
}
