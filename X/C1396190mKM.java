package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.brush.BrushEffectDownloadV2;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0mKM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396190mKM implements IFetchEffectChannelListener {
    public final /* synthetic */ BrushEffectDownloadV2 LIZ;

    public C1396190mKM(BrushEffectDownloadV2 brushEffectDownloadV2) {
        this.LIZ = brushEffectDownloadV2;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        BrushEffectDownloadV2 brushEffectDownloadV2 = this.LIZ;
        if (brushEffectDownloadV2.LJI) {
            brushEffectDownloadV2.LIZLLL.setValue(null);
            return;
        }
        Handler handler = (Handler) brushEffectDownloadV2.LJFF.getValue();
        final BrushEffectDownloadV2 brushEffectDownloadV22 = this.LIZ;
        handler.postDelayed(new Runnable() { // from class: X.0mKO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BrushEffectDownloadV2 brushEffectDownloadV23 = brushEffectDownloadV22;
                brushEffectDownloadV23.LJI = true;
                brushEffectDownloadV23.LIZJ().LJIILL(brushEffectDownloadV23.LIZIZ, false, new C1396190mKM(brushEffectDownloadV23));
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        List<Effect> allCategoryEffects;
        ArrayList arrayList;
        List<Effect> total_effects;
        EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
        if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
            this.LIZ.getClass();
            Map<String, C1396120mKF> mapLIZ = BrushEffectDownloadV2.LIZ(allCategoryEffects);
            EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) CollectionsKt___CollectionsKt.firstOrNull((List) effectChannelResponse2.getCategory_responses());
            if (effectCategoryResponse != null && (total_effects = effectCategoryResponse.getTotal_effects()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(total_effects, 10));
                Iterator<T> it = total_effects.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Effect((Effect) it.next()));
                }
            } else {
                arrayList = null;
            }
            this.LIZ.getClass();
            this.LIZ.LJ.setValue(BrushEffectDownloadV2.LIZIZ(arrayList));
            this.LIZ.LIZLLL.setValue(mapLIZ);
        }
    }
}
