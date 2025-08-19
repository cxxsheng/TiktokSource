package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* renamed from: X.1Fgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317461Fgj implements IFetchEffectListener {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ C2317391Fgc LIZJ;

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
        this.LIZJ.LIZLLL = (String[]) requirements.toArray(new String[0]);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("size = ");
        sb2.append(requirements.size());
        KryptonLLog.d("EffectDownloaderHelper", StringBuilderCache.release(sb2));
        for (String str : this.LIZJ.LIZLLL) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onSuccess: ");
            sb3.append(str);
            KryptonLLog.d("EffectDownloaderHelper", StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onSuccess: reqs.size = ");
        sb4.append(this.LIZJ.LIZLLL.length);
        KryptonLLog.w("EffectDownloaderHelper", StringBuilderCache.release(sb4));
        this.LIZJ.LIZ.LIZJ(1, 0, this.LIZ, unzipPath);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult exceptionResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail get id ");
        sb.append(this.LIZIZ);
        sb.append(exceptionResult.getMsg());
        sb.append(" errorCode: ");
        sb.append(exceptionResult.getErrorCode());
        KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb));
        this.LIZJ.LIZ.LIZJ(0, exceptionResult.getErrorCode(), this.LIZ, "");
    }

    public C2317461Fgj(C2317391Fgc c2317391Fgc, long j, String str) {
        this.LIZJ = c2317391Fgc;
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
