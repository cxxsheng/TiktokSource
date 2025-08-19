package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.DownloadEffectTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315221Fd7 implements InterfaceC2315761Fdz {
    public final /* synthetic */ InterfaceC2315761Fdz LIZ;
    public final /* synthetic */ DownloadEffectTask LIZIZ;

    @Override // X.InterfaceC2315761Fdz
    public final void onStart(Effect effect) {
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        this.LIZ.onSuccess(effect);
        DownloadEffectTask downloadEffectTask = this.LIZIZ;
        downloadEffectTask.LJIIJ.LJJJ.LIZJ(downloadEffectTask.LJIIJJI);
    }

    public C2315221Fd7(InterfaceC2315761Fdz interfaceC2315761Fdz, DownloadEffectTask downloadEffectTask) {
        this.LIZ = interfaceC2315761Fdz;
        this.LIZIZ = downloadEffectTask;
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(Effect effect, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LIZ.onFail(effect, exception);
        DownloadEffectTask downloadEffectTask = this.LIZIZ;
        downloadEffectTask.LJIIJ.LJJJ.LIZJ(downloadEffectTask.LJIIJJI);
    }

    @Override // X.InterfaceC2315761Fdz
    public final void onProgress(Effect effect, int i, long j) {
        this.LIZ.onProgress(effect, i, j);
    }
}
