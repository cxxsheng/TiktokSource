package X;

import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mEM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392470mEM implements IFetchEffectChannelListener {
    public final /* synthetic */ C1392420mEH LIZ;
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

    public C1392470mEM(C1392420mEH c1392420mEH, IFetchEffectChannelListener iFetchEffectChannelListener) {
        this.LIZ = c1392420mEH;
        this.LIZIZ = iFetchEffectChannelListener;
    }
}
