package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardLoadDelegate$load$loadRunnable$1;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0vio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757310vio {
    public final TransmitHandler LIZ;
    public AdCardLoadDelegate$load$loadRunnable$1 LIZIZ;

    public C1757310vio() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdCardLoadDelegate_<init>_mHandler");
        this.LIZ = transmitHandler;
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdCardLoadDelegate ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(str);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
    }
}
