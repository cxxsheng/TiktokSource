package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0I93, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I93 {
    public int LIZ;
    public final TransmitHandler LIZIZ;
    public String LIZJ;
    public final SharedPreferences LIZLLL;

    public C0I93(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EgdiManager_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = "";
        this.LIZLLL = KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0);
    }
}
