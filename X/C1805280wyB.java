package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdErrorIntercept;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1805280wyB implements AdErrorIntercept {
    public final /* synthetic */ VideoInspireManager LIZ;
    public final /* synthetic */ RunnableC1805260wy9 LIZIZ;

    public C1805280wyB(RunnableC1805260wy9 runnableC1805260wy9, VideoInspireManager videoInspireManager) {
        this.LIZIZ = runnableC1805260wy9;
        this.LIZ = videoInspireManager;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdErrorIntercept
    public final void onIntercept(final String str, final int i, final Runnable runnable) {
        BdpPool.postLogic(new Runnable() { // from class: X.0wyA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1805280wyB c1805280wyB = this.d;
                VideoInspireManager videoInspireManager = c1805280wyB.LIZ;
                BdpAppContext appContext = c1805280wyB.LIZIZ.b.LIZLLL.getAppContext();
                String str2 = str;
                C1805250wy8 c1805250wy8 = this.d.LIZIZ.b;
                videoInspireManager.LIZLLL(appContext, str2, c1805250wy8.LIZIZ, i, runnable, c1805250wy8.LIZJ);
            }
        });
    }
}
