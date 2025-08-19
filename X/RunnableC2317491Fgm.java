package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* renamed from: X.1Fgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2317491Fgm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Effect a;
    public final /* synthetic */ C2317481Fgl b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.LIZLLL.LIZIZ.isEffectReady(this.a)) {
            C2317481Fgl c2317481Fgl = this.b;
            c2317481Fgl.LIZLLL.LIZ.LIZ(c2317481Fgl.LIZIZ, c2317481Fgl.LIZJ, true, 1.0f, 0, null, this.a.getUnzipPath());
        } else {
            this.b.LIZLLL.LIZIZ.fetchEffect(this.a, new IEffectDownloadProgressListener() { // from class: X.1Fgk
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                    KryptonLLog.d("EffectDownloaderHelper", "onStart");
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the effect");
                    sb.append(effect2);
                    KryptonLLog.d("EffectDownloaderHelper", StringBuilderCache.release(sb));
                    String unzipPath = effect2.getUnzipPath();
                    List<String> requirements = effect2.getRequirements();
                    this.LIZ.b.LIZLLL.LIZLLL = (String[]) requirements.toArray(new String[0]);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("size = ");
                    sb2.append(requirements.size());
                    KryptonLLog.d("EffectDownloaderHelper", StringBuilderCache.release(sb2));
                    for (String str : this.LIZ.b.LIZLLL.LIZLLL) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onSuccess: ");
                        sb3.append(str);
                        KryptonLLog.d("EffectDownloaderHelper", StringBuilderCache.release(sb3));
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onSuccess: reqs.size = ");
                    sb4.append(this.LIZ.b.LIZLLL.LIZLLL.length);
                    KryptonLLog.w("EffectDownloaderHelper", StringBuilderCache.release(sb4));
                    C2317481Fgl c2317481Fgl2 = this.LIZ.b;
                    c2317481Fgl2.LIZLLL.LIZ.LIZ(c2317481Fgl2.LIZIZ, c2317481Fgl2.LIZJ, true, 1.0f, 0, null, unzipPath);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult exceptionResult) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fail get id ");
                    sb.append(this.LIZ.b.LIZ);
                    sb.append(exceptionResult.getMsg());
                    sb.append(" errorCode: ");
                    sb.append(exceptionResult.getErrorCode());
                    KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb));
                    C2317481Fgl c2317481Fgl2 = this.LIZ.b;
                    c2317481Fgl2.LIZLLL.LIZ.LIZ(c2317481Fgl2.LIZIZ, c2317481Fgl2.LIZJ, false, 0.0f, exceptionResult.getErrorCode(), exceptionResult.getMsg(), null);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    C2317481Fgl c2317481Fgl2 = this.LIZ.b;
                    c2317481Fgl2.LIZLLL.LIZ.LIZ(c2317481Fgl2.LIZIZ, c2317481Fgl2.LIZJ, false, i / 100.0f, 0, null, null);
                }
            });
        }
    }

    public RunnableC2317491Fgm(C2317481Fgl c2317481Fgl, Effect effect) {
        this.b = c2317481Fgl;
        this.a = effect;
    }
}
