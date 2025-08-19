package X;

import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20059513Ty extends DVideoPreloadManager implements InterfaceC1664220tIf {
    public static final /* synthetic */ int LJIILIIL = 0;

    @Override // com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager, com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void cancelAll() {
        C13J7.LIZ().cancelAll();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager, com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void clearCache() {
        C13U1.LIZ().clearCache();
    }

    public C20059513Ty(int i) {
    }

    @Override // X.InterfaceC1664220tIf
    public final int LJJLIIIJJI(InterfaceC20076613aD interfaceC20076613aD) {
        return C13J7.LIZ().LJJLIIJ(C13ZK.LJIIIZ(C13ZU.LIZJ(interfaceC20076613aD)));
    }

    @Override // X.InterfaceC1664220tIf
    public final void preload(List<InterfaceC20076613aD> list, int i) {
        if (list != null && list.size() != 0 && i > 0) {
            Iterator<InterfaceC20076613aD> it = list.iterator();
            while (it.hasNext()) {
                SimVideoUrlModel simVideoUrlModelLJIIIZ = C13ZK.LJIIIZ(C13ZU.LIZJ(it.next()));
                if (simVideoUrlModelLJIIIZ != null && simVideoUrlModelLJIIIZ.getUrlList() != null && simVideoUrlModelLJIIIZ.getUrlList().size() != 0) {
                    int i2 = i * 1024;
                    String.format("user actively preload --> URI:%s, size:%sKB, url:%s", simVideoUrlModelLJIIIZ.getUri(), Integer.valueOf(i2), simVideoUrlModelLJIIIZ.getUrlList().get(0));
                    C13U1.LIZ().LJJJLL(simVideoUrlModelLJIIIZ, i2);
                }
            }
            return;
        }
        String.format("user actively preload, error -->playList:%s, size:%s", list, Integer.valueOf(i));
    }
}
