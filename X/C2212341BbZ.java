package X;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.source.ByteCastSourceImpl;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.1BbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2212341BbZ implements IConnectListener {
    public final /* synthetic */ ByteCastSourceImpl LIZ;

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onConnectFailed(ServiceInfo serviceInfo, int i, String str) {
        IConnectListener.CC.$default$onConnectFailed(this, serviceInfo, i, str);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onConnected(ServiceInfo serviceInfo) {
        IConnectListener.CC.$default$onConnected(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onConnecting(ServiceInfo serviceInfo) {
        IConnectListener.CC.$default$onConnecting(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onDisconnected(ServiceInfo serviceInfo, int i, String str) {
        IConnectListener.CC.$default$onDisconnected(this, serviceInfo, i, str);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onDisconnecting(ServiceInfo serviceInfo) {
        IConnectListener.CC.$default$onDisconnecting(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onError(ServiceInfo serviceInfo, int i, String str) {
        IConnectListener.CC.$default$onError(this, serviceInfo, i, str);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onInfo(ServiceInfo serviceInfo, int i, String str) {
        IConnectListener.CC.$default$onInfo(this, serviceInfo, i, str);
    }

    public C2212341BbZ(ByteCastSourceImpl byteCastSourceImpl) {
        this.LIZ = byteCastSourceImpl;
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final void onConnect(final ServiceInfo serviceInfo, int i) {
        CastLogger castLogger = this.LIZ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webOSTVSource onConnect info:");
        sb.append(this.LIZ.LJII);
        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
        ByteCastSourceImpl byteCastSourceImpl = this.LIZ;
        if (byteCastSourceImpl.LJII != null) {
            C2212471Bbm c2212471Bbm = (C2212471Bbm) ((HashMap) byteCastSourceImpl.LJJIJIIJI).get("BDLink");
            Objects.requireNonNull(c2212471Bbm);
            c2212471Bbm.LIZIZ = true;
            Dispatcher.getInstance().getByteCastHandler().postDelayed(new Runnable() { // from class: X.1BbY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ServiceInfo serviceInfoDeepCopy = serviceInfo.deepCopy();
                    serviceInfoDeepCopy.protocols = "BDLink";
                    serviceInfoDeepCopy.port = 3530;
                    this.b.LIZ.LJII.connect(serviceInfoDeepCopy);
                }
            }, 5000L);
        }
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final void onDisconnect(ServiceInfo serviceInfo, int i, int i2) {
        IConnectListener iConnectListener = this.LIZ.LJJIJIL;
        if (iConnectListener != null) {
            iConnectListener.onDisconnect(serviceInfo, i, i2);
        }
    }
}
