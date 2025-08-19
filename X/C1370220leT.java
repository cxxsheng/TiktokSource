package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370220leT implements IEffectDownloadProgressListener {
    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xmq# directDownloadEffect onStart,  name=");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        String name;
        Effect effect2 = effect;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xmq# directDownloadEffect onSuccess, name=");
        if (effect2 != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "RRDownloader", "xmq# onSuccess");
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        String name;
        Intrinsics.checkNotNullParameter(e, "e");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xmq# download onFailed effect==");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(", error=");
        sb.append(e.getMsg());
        C1G59.LJIILJJIL(c1339120kqJ, "RRDownloader", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
    public final void onProgress(Effect effect, int i, long j) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xmq# directDownloadEffect onProgress,  name=");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(", progress=");
        sb.append(i);
        sb.append(", totalSize=");
        sb.append(j);
        StringBuilderCache.release(sb);
    }
}
