package X;

import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.ss.android.ugc.aweme.lancet.XCloseSocketMethodLancet;

/* renamed from: X.0p6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503210p6y extends AbstractC1503190p6w {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        IContainerIDProvider iContainerIDProvider;
        String strProvideContainerID;
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            XCloseSocketMethodLancet.callReleaseAsync();
            return;
        }
        super.release();
        Context context = (Context) provideContext(Context.class);
        if (context == null || (iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class)) == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null || strProvideContainerID.length() == 0) {
            return;
        }
        C1507030pD8.LIZIZ(context, strProvideContainerID, null, null);
    }
}
