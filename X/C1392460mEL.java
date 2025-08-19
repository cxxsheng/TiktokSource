package X;

import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mEL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392460mEL implements IFetchEffectChannelListener {
    public final /* synthetic */ C1392430mEI LIZ;
    public final /* synthetic */ IFetchEffectChannelListener LIZIZ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        this.LIZ.LJFF(this.LIZIZ);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        EffectChannelResponse response = effectChannelResponse;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getAllCategoryEffects().isEmpty()) {
            this.LIZ.LJFF(this.LIZIZ);
        } else {
            CKBeautyLog.LIZ("OptimizeCKBeautyRequest onSuccess from cache");
            this.LIZIZ.onSuccess(response);
        }
    }

    public C1392460mEL(C1392430mEI c1392430mEI, IFetchEffectChannelListener iFetchEffectChannelListener) {
        this.LIZ = c1392430mEI;
        this.LIZIZ = iFetchEffectChannelListener;
    }
}
