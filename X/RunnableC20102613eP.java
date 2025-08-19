package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20102613eP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List a;
    public final /* synthetic */ C20102713eQ b;

    @Override // java.lang.Runnable
    public final void run() {
        List listLIZ;
        C20102713eQ c20102713eQ = this.b;
        List<C702702hy> list = this.a;
        c20102713eQ.getClass();
        for (C702702hy c702702hy : list) {
            int i = c702702hy.LIZIZ;
            if (i > 0) {
                C20103313eW c20103313eW = (C20103313eW) c20102713eQ.LIZ;
                if (c20103313eW.LIZLLL) {
                    listLIZ = c20103313eW.LIZ(0, i);
                } else {
                    listLIZ = c20103313eW.LIZ(i, 0);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start preload aweme list, size : ");
                sb.append(listLIZ.size());
                StringBuilderCache.release(sb);
                if (C01VX.LIZ().getConfig().getPlayerGlobalConfig().isPrepareAhead() && listLIZ.size() != 0) {
                    InterfaceC20076613aD interfaceC20076613aD = (InterfaceC20076613aD) listLIZ.get(0);
                    SimVideoUrlModel simVideoUrlModelLJIIIZ = C13ZK.LJIIIZ(C13ZU.LIZJ(interfaceC20076613aD));
                    if (simVideoUrlModelLJIIIZ != null && C13U1.LIZ().LJJJJZI(simVideoUrlModelLJIIIZ) > 204800) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("prepareNext, key:");
                        sb2.append(interfaceC20076613aD.getKey());
                        StringBuilderCache.release(sb2);
                        ISimPlayer iSimPlayer = c20102713eQ.LIZJ;
                        if (iSimPlayer != null) {
                            iSimPlayer.prepareNext(C13ZU.LIZ(interfaceC20076613aD, null));
                        }
                    }
                }
                Iterator it = listLIZ.iterator();
                while (it.hasNext()) {
                    SimVideoUrlModel simVideoUrlModelLJIIIZ2 = C13ZK.LJIIIZ(C13ZU.LIZJ((InterfaceC20076613aD) it.next()));
                    if (simVideoUrlModelLJIIIZ2 != null && simVideoUrlModelLJIIIZ2.getUrlList() != null && simVideoUrlModelLJIIIZ2.getUrlList().size() != 0) {
                        if (!TextUtils.equals(simVideoUrlModelLJIIIZ2.getUri(), c20102713eQ.LJII) && !TextUtils.equals(simVideoUrlModelLJIIIZ2.getSourceId(), c20102713eQ.LJII)) {
                            int i2 = c702702hy.LIZJ;
                            String.format("start preload --> URI:%s, url:%s", simVideoUrlModelLJIIIZ2.getUri(), simVideoUrlModelLJIIIZ2.getUrlList().get(0));
                            String.format("trigger preload: URI:%s, url:%s", simVideoUrlModelLJIIIZ2.getUri(), simVideoUrlModelLJIIIZ2.getUrlList().get(0));
                            c20102713eQ.LJ.LJJJLL(simVideoUrlModelLJIIIZ2, i2);
                        } else {
                            String.format("preload same video, skip!!! --> currentKey:%s, url:%s", c20102713eQ.LJII, simVideoUrlModelLJIIIZ2.getUrlList().get(0));
                        }
                    }
                }
            }
        }
    }

    public RunnableC20102613eP(C20102713eQ c20102713eQ, List list) {
        this.b = c20102713eQ;
        this.a = list;
    }
}
