package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import io.reactivex.SingleEmitter;

/* renamed from: X.0GDM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GDM implements IFetchProviderEffect {
    public final /* synthetic */ SingleEmitter<C0D8K<ProviderEffectModel>> LIZ;

    public C0GDM(SingleEmitter<C0D8K<ProviderEffectModel>> singleEmitter) {
        this.LIZ = singleEmitter;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchProviderEffect
    public final void onFail(ExceptionResult exceptionResult) {
        this.LIZ.tryOnError(C413780G4f.LJIIIIZZ(exceptionResult));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(ProviderEffectModel providerEffectModel) {
        this.LIZ.onSuccess(C0D8L.LIZ(providerEffectModel));
    }
}
