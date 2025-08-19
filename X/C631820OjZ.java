package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.ILiveStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Triple;

/* renamed from: X.0OjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631820OjZ implements ILiveStream.ILiveStreamInfoListener, WeakHandler.IHandler {
    public final InterfaceC631080OiN a;
    public final ArrayList<Triple<Integer, Integer, Integer>> b = new ArrayList<>();
    public final CopyOnWriteArrayList<ILiveStream.ILiveStreamInfoListener> c = new CopyOnWriteArrayList<>();
    public final TransmitHandler d;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
    public final /* synthetic */ void onInfo(int i, int i2, String str) {
        ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
    }

    public C631820OjZ(C631200OiZ c631200OiZ) {
        this.a = c631200OiZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CacheLiveStreamInfoListener_<init>_mWeakHandler");
        this.d = transmitHandler;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
    public final void onInfo(final int i, final int i2, final int i3) {
        this.d.post(new Runnable() { // from class: X.0Oja
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Triple<Integer, Integer, Integer> triple = new Triple<>(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                if (this.b.size() > 1500) {
                    this.b.clear();
                }
                this.b.add(triple);
            }
        });
        if (i != 36) {
            if (i == 101) {
                this.d.post(new Runnable() { // from class: X.0Ojb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC631080OiN interfaceC631080OiN = this.a.a;
                        if (interfaceC631080OiN != null) {
                            interfaceC631080OiN.onNetworkStatus(i3);
                        }
                    }
                });
            }
        } else {
            InterfaceC631080OiN interfaceC631080OiN = this.a;
            if (interfaceC631080OiN != null) {
                boolean z = true;
                if (i2 != 1) {
                    z = false;
                }
                interfaceC631080OiN.reportBroadcastSilent(z);
            }
        }
        Iterator<ILiveStream.ILiveStreamInfoListener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onInfo(i, i2, i3);
        }
    }
}
