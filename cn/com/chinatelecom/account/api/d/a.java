package cn.com.chinatelecom.account.api.d;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class a {
    public static Executor b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public Handler a;

    public a() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "a_<init>_a");
        this.a = transmitHandler;
    }

    public static void a(Runnable runnable) {
        b.execute(runnable);
    }
}
