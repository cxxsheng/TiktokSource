package X;

import Y.ARunnableS19S1300000_30;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0nLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435500nLl implements IEffectDownloadProgressListener {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ InterfaceC1435540nLp LIZIZ;
    public final /* synthetic */ AbstractC1435490nLk LIZJ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        TTExecutors.getNormalExecutor().submit(new ARunnableS19S1300000_30(this, this.LIZ, effect, this.LIZIZ, 0));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult exceptionResult) {
        this.LIZJ.LIZ.deleteEffect(effect);
        Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
        stickerLIZIZ.setDownloading(false);
        Iterator it = ((ArrayList) this.LIZJ.LIZIZ).iterator();
        while (it.hasNext()) {
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS19S1300000_30((InterfaceC1435540nLp) it.next(), this.LIZ, stickerLIZIZ, exceptionResult, 1));
        }
        if (this.LIZIZ != null) {
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS19S1300000_30(this.LIZIZ, this.LIZ, stickerLIZIZ, exceptionResult, 2));
        }
    }

    public C1435500nLl(AbstractC1435490nLk abstractC1435490nLk, String str, InterfaceC1435540nLp interfaceC1435540nLp) {
        this.LIZJ = abstractC1435490nLk;
        this.LIZ = str;
        this.LIZIZ = interfaceC1435540nLp;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
    public final void onProgress(Effect effect, int i, long j) {
        InterfaceC1435540nLp interfaceC1435540nLp = this.LIZIZ;
        if (interfaceC1435540nLp instanceof InterfaceC1434110nJW) {
            ((InterfaceC1434110nJW) interfaceC1435540nLp).onProgress(i, j);
        }
    }
}
