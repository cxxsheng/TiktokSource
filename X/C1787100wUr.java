package X;

import Y.ARunnableS41S1200000_35;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.resourcefetcher.NetworkFileFetcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787100wUr extends NetworkFileFetcher implements InterfaceC1787130wUu {
    public final C1787160wUx a;
    public final TransmitHandler b;
    public final Map<String, List<InterfaceC1787090wUq>> c;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "not implemented"));
    }

    public C1787100wUr(C1787160wUx proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.a = proxy;
        proxy.LJI = this;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NetworkFetcherAdapter_<init>_mainHandler");
        this.b = transmitHandler;
        this.c = new LinkedHashMap();
    }

    @Override // X.InterfaceC1787130wUu
    public final void onCancel(String str) {
        if (str == null) {
            return;
        }
        List list = (List) ((LinkedHashMap) this.c).get(str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1787090wUq) it.next()).notifyError(-1, "download cancel");
            }
        }
        this.c.remove(str);
    }

    @Override // com.bytedance.ies.cutsame.resourcefetcher.NetworkFileFetcher
    public final void LLJJ(String url, C1787080wUp callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b.post(new ARunnableS41S1200000_35(this, url, callback, 5));
    }

    @Override // X.InterfaceC1787130wUu
    public final void onError(String str, int i) {
        if (str != null && i != 0) {
            List list = (List) ((LinkedHashMap) this.c).get(str);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1787090wUq) it.next()).notifyError(i, "download error");
                }
            }
            this.c.remove(str);
        }
    }

    @Override // X.InterfaceC1787130wUu
    public final void onSuccess(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            onError(str, -1);
            return;
        }
        List list = (List) ((LinkedHashMap) this.c).get(str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1787090wUq) it.next()).notifySuccess(str2);
            }
        }
        this.c.remove(str);
    }
}
