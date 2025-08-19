package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;

/* renamed from: X.1Fhh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318061Fhh implements ICheckChannelListener {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ IFetchEffectChannelListener LIZJ;
    public final /* synthetic */ C2316551FfG LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
    public final void checkChannelFailed(ExceptionResult exceptionResult) {
        this.LIZLLL.LJFF(this.LIZ, new IFetchEffectChannelListener() { // from class: X.1Fhj
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult2) {
                C2318061Fhh c2318061Fhh = this.LIZ;
                c2318061Fhh.LIZLLL.LJ(c2318061Fhh.LIZJ, c2318061Fhh.LIZ, c2318061Fhh.LIZIZ);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2.getAllCategoryEffects().size() == 0) {
                    C2318061Fhh c2318061Fhh = this.LIZ;
                    c2318061Fhh.LIZLLL.LJ(c2318061Fhh.LIZJ, c2318061Fhh.LIZ, c2318061Fhh.LIZIZ);
                    return;
                }
                this.LIZ.LIZJ.onSuccess(effectChannelResponse2);
            }
        });
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
    public final void checkChannelSuccess(boolean z) {
        if (z) {
            this.LIZLLL.LJ(this.LIZJ, this.LIZ, this.LIZIZ);
            return;
        }
        this.LIZLLL.LJFF(this.LIZ, new IFetchEffectChannelListener() { // from class: X.1Fhi
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                C2318061Fhh c2318061Fhh = this.LIZ;
                c2318061Fhh.LIZLLL.LJ(c2318061Fhh.LIZJ, c2318061Fhh.LIZ, c2318061Fhh.LIZIZ);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2.getAllCategoryEffects().size() == 0) {
                    C2318061Fhh c2318061Fhh = this.LIZ;
                    c2318061Fhh.LIZLLL.LJ(c2318061Fhh.LIZJ, c2318061Fhh.LIZ, c2318061Fhh.LIZIZ);
                    return;
                }
                this.LIZ.LIZJ.onSuccess(effectChannelResponse2);
            }
        });
    }

    public C2318061Fhh(C2316551FfG c2316551FfG, String str, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener) {
        this.LIZLLL = c2316551FfG;
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = iFetchEffectChannelListener;
    }
}
