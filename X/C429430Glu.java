package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Glu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429430Glu implements IFetchEffectListListener {
    public final /* synthetic */ Function0<Unit> LIZ;
    public final /* synthetic */ LivePhotoModel LIZIZ;
    public final /* synthetic */ Function1<Effect, Unit> LIZJ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
    public final void onFail(ExceptionResult exceptionResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response error: ");
        sb.append(exceptionResult);
        C429440Glv.LIZLLL(StringBuilderCache.release(sb));
        this.LIZ.invoke();
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(List<Effect> list) {
        List<Effect> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            Effect effect = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
            if (effect != null) {
                LivePhotoModel livePhotoModel = this.LIZIZ;
                Function1<Effect, Unit> function1 = this.LIZJ;
                livePhotoModel.setEffect(effect);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success from network ");
                sb.append(effect);
                C429440Glv.LIZLLL(StringBuilderCache.release(sb));
                function1.invoke(effect);
                return;
            }
            C429440Glv.LIZLLL("response list null");
            this.LIZ.invoke();
            return;
        }
        C429440Glv.LIZLLL("error from network");
        this.LIZ.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C429430Glu(Function0<Unit> function0, LivePhotoModel livePhotoModel, Function1<? super Effect, Unit> function1) {
        this.LIZ = function0;
        this.LIZIZ = livePhotoModel;
        this.LIZJ = function1;
    }
}
