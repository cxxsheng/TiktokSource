package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.effect.EffectResourceDownloader;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* renamed from: X.1Fgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317481Fgl implements IFetchEffectListListener {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ C2317391Fgc LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(List<Effect> list) {
        List<Effect> list2 = list;
        if (list2.size() > 0) {
            ThreadMethodProxy.start(new TransmitThread(new RunnableC2317491Fgm(this, list2.get(0))));
        }
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
    public final void onFail(ExceptionResult exceptionResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail get id(list) ");
        sb.append(this.LIZ);
        sb.append(exceptionResult.getMsg());
        sb.append(" errorCode: ");
        sb.append(exceptionResult.getErrorCode());
        KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb));
        this.LIZLLL.LIZ.LIZ(this.LIZIZ, this.LIZJ, false, 0.0f, exceptionResult.getErrorCode(), exceptionResult.getMsg(), null);
    }

    public C2317481Fgl(EffectResourceDownloader effectResourceDownloader, String str, long j, long j2) {
        this.LIZLLL = effectResourceDownloader;
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
