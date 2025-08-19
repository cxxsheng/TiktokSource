package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IDownloadProviderEffectProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357710lKI implements IDownloadProviderEffectProgressListener {
    public final long LIZ = System.currentTimeMillis();
    public final /* synthetic */ InterfaceC1357730lKK<ProviderEffect, Object, Object> LIZIZ;
    public final /* synthetic */ ProviderEffect LIZJ;
    public final /* synthetic */ AbstractC1357660lKD<Object, Object> LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(ProviderEffect providerEffect) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        InterfaceC1357730lKK<ProviderEffect, Object, Object> interfaceC1357730lKK = this.LIZIZ;
        ProviderEffect key = this.LIZJ;
        getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        AbstractC1357660lKD<Object, Object> abstractC1357660lKD = this.LIZLLL;
        ProviderEffect key2 = this.LIZJ;
        abstractC1357660lKD.getClass();
        Intrinsics.checkNotNullParameter(key2, "key");
        interfaceC1357730lKK.LIZIZ(key, null, Unit.INSTANCE, jCurrentTimeMillis);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IDownloadProviderEffectListener
    public final void onFail(ProviderEffect providerEffect, ExceptionResult exceptionResult) {
        Exception exception;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        InterfaceC1357730lKK<ProviderEffect, Object, Object> interfaceC1357730lKK = this.LIZIZ;
        ProviderEffect key = this.LIZJ;
        getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (exceptionResult != null) {
            exception = exceptionResult.getException();
        } else {
            exception = null;
        }
        AbstractC1357660lKD<Object, Object> abstractC1357660lKD = this.LIZLLL;
        ProviderEffect key2 = this.LIZJ;
        abstractC1357660lKD.getClass();
        Intrinsics.checkNotNullParameter(key2, "key");
        interfaceC1357730lKK.LIZJ(key, exception, Unit.INSTANCE, jCurrentTimeMillis);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IDownloadProviderEffectProgressListener
    public final void onProgress(ProviderEffect providerEffect, int i, long j) {
        this.LIZIZ.LIZ(i, this.LIZJ);
    }

    public C1357710lKI(C1357740lKL c1357740lKL, ProviderEffect providerEffect, AbstractC1357660lKD abstractC1357660lKD) {
        this.LIZIZ = c1357740lKL;
        this.LIZJ = providerEffect;
        this.LIZLLL = abstractC1357660lKD;
    }
}
