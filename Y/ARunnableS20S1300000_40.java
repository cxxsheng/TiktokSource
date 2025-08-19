package Y;

import X.C0IOH;
import X.C13SN;
import X.C13ZI;
import X.C20052813Rj;
import X.InterfaceC20054213Rx;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes36.dex */
public class ARunnableS20S1300000_40 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS20S1300000_40 aRunnableS20S1300000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS20S1300000_40.l1;
        MediaError mediaError = (MediaError) aRunnableS20S1300000_40.l2;
        String str = aRunnableS20S1300000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS20S1300000_40.l3;
        c13zi.LIZ.C.onRetryOnError(mediaError);
        c13zi.LIZ.C.onRetryOnError(str, mediaError);
        c13zi.LIZ.C.onRetryOnError(str, mediaError, playerEvent);
    }

    public static final void run$1(ARunnableS20S1300000_40 aRunnableS20S1300000_40) {
        EnginePreloader enginePreloader = (EnginePreloader) aRunnableS20S1300000_40.l1;
        C20052813Rj c20052813Rj = (C20052813Rj) aRunnableS20S1300000_40.l2;
        PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = (PreLoaderItemCallBackInfo) aRunnableS20S1300000_40.l3;
        String str = aRunnableS20S1300000_40.s0;
        int i = EnginePreloader.LJJIIJZLJL;
        enginePreloader.getClass();
        IVideoModel iVideoModel = c20052813Rj.LJFF;
        if (iVideoModel instanceof C0IOH) {
            iVideoModel.getClass();
        } else if (iVideoModel instanceof VideoModel) {
            ((VideoModel) iVideoModel).getVideoRef();
        }
        if (preLoaderItemCallBackInfo.getKey() == 8) {
            Iterator it = ((CopyOnWriteArrayList) enginePreloader.LJFF).iterator();
            while (it.hasNext()) {
                InterfaceC20054213Rx interfaceC20054213Rx = (InterfaceC20054213Rx) ((Reference) it.next()).get();
                if (interfaceC20054213Rx != null) {
                    interfaceC20054213Rx.LIZLLL(new C13SN(c20052813Rj.LJIJJ, str));
                }
            }
        }
        if (preLoaderItemCallBackInfo.getKey() == 2) {
            Iterator it2 = ((CopyOnWriteArrayList) enginePreloader.LJFF).iterator();
            while (it2.hasNext()) {
                InterfaceC20054213Rx interfaceC20054213Rx2 = (InterfaceC20054213Rx) ((Reference) it2.next()).get();
                if (interfaceC20054213Rx2 != null) {
                    interfaceC20054213Rx2.LIZJ(new C13SN(c20052813Rj.LJIJJ, str));
                }
            }
        }
    }

    public ARunnableS20S1300000_40(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
