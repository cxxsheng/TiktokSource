package X;

import com.ss.android.ugc.aweme.social.tools.EffectCheckerImpl;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G55, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G55 implements IFetchEffectListener {
    public final /* synthetic */ EffectCheckerImpl LIZ;
    public final /* synthetic */ C0G4E LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ IFetchEffectListener LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        IFetchEffectListener iFetchEffectListener = this.LIZLLL;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onStart(effect);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        EffectCheckerImpl effectCheckerImpl = this.LIZ;
        this.LIZIZ.LIZ();
        int iOrdinal = EffectCheckerImpl.Step.EFFECT.ordinal();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        effectCheckerImpl.getClass();
        EffectCheckerImpl.LIZ(1, "aweme-face-detect-model", 0, iOrdinal, null, jCurrentTimeMillis);
        IFetchEffectListener iFetchEffectListener = this.LIZLLL;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onSuccess(effect);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        EffectCheckerImpl effectCheckerImpl = this.LIZ;
        this.LIZIZ.LIZ();
        int iOrdinal = EffectCheckerImpl.Step.EFFECT.ordinal();
        Integer numValueOf = Integer.valueOf(e.getErrorCode());
        String msg = e.getMsg();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        effectCheckerImpl.getClass();
        EffectCheckerImpl.LIZ(0, "aweme-face-detect-model", numValueOf, iOrdinal, msg, jCurrentTimeMillis);
        IFetchEffectListener iFetchEffectListener = this.LIZLLL;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onFail(effect, e);
        }
    }

    public C0G55(EffectCheckerImpl effectCheckerImpl, C0G4E c0g4e, long j, IFetchEffectListener iFetchEffectListener) {
        this.LIZ = effectCheckerImpl;
        this.LIZIZ = c0g4e;
        this.LIZJ = j;
        this.LIZLLL = iFetchEffectListener;
    }
}
