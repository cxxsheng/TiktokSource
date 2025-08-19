package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import io.reactivex.ObservableEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413290G2i implements IFetchCategoryEffectListener {
    public final /* synthetic */ ObservableEmitter<CategoryEffectModel> LIZ;

    public C413290G2i(ObservableEmitter<CategoryEffectModel> observableEmitter) {
        this.LIZ = observableEmitter;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
    public final void onFail(ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.LIZ.isDisposed()) {
            return;
        }
        this.LIZ.onError(e.getException());
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(CategoryPageModel categoryPageModel) {
        CategoryEffectModel categoryEffects;
        CategoryPageModel response = categoryPageModel;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!this.LIZ.isDisposed() && (categoryEffects = response.getCategoryEffects()) != null) {
            ObservableEmitter<CategoryEffectModel> observableEmitter = this.LIZ;
            observableEmitter.onNext(categoryEffects);
            observableEmitter.onComplete();
        }
    }
}
