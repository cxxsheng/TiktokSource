package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G8Z implements IEffectPlatformBaseListener<List<? extends Effect>> {
    public final /* synthetic */ EffectPlatform LIZ;
    public final /* synthetic */ IEffectPlatformBaseListener<List<Effect>> LIZIZ;

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(List<? extends Effect> list) {
        List<? extends Effect> response = list;
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ.LIZJ(null, this.LIZIZ, response);
    }

    public C0G8Z(EffectPlatform effectPlatform, IEffectPlatformBaseListener<List<Effect>> iEffectPlatformBaseListener) {
        this.LIZ = effectPlatform;
        this.LIZIZ = iEffectPlatformBaseListener;
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(List<? extends Effect> list, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        IEffectPlatformBaseListener<List<Effect>> iEffectPlatformBaseListener = this.LIZIZ;
        if (iEffectPlatformBaseListener != null) {
            iEffectPlatformBaseListener.onFail(list, exception);
        }
    }
}
