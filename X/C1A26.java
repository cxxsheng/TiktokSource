package X;

import Y.ARunnableS94S0300000_45;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1A26, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A26 implements C1A2C {
    public final Context LIZ;

    public C1A26(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    @Override // X.C1A2C
    public final void LIZ(C1A29 c1a29) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC435720Gw3("EmojiCompatInitializer"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        transmitThreadPoolExecutor.execute(new ARunnableS94S0300000_45(this, c1a29, transmitThreadPoolExecutor, 1));
    }
}
