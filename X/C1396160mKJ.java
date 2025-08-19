package X;

import com.ss.android.ugc.aweme.brush.BrushEffectDownload;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.List;

/* renamed from: X.0mKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396160mKJ implements IFetchEffectChannelListener {
    public final /* synthetic */ BrushEffectDownload LIZ;

    public C1396160mKJ(BrushEffectDownload brushEffectDownload) {
        this.LIZ = brushEffectDownload;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        this.LIZ.LIZLLL.setValue(null);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        List<Effect> allCategoryEffects;
        EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
        if (this.LIZ.LJI && effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
            this.LIZ.getClass();
            this.LIZ.LIZLLL.setValue(BrushEffectDownload.LIZ(allCategoryEffects));
        }
    }
}
