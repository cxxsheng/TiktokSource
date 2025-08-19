package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import io.reactivex.ObservableEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413300G2j implements IFetchCategoryEffectListener {
    public final /* synthetic */ ObservableEmitter<CategoryPageModel> LIZ;

    public C413300G2j(ObservableEmitter<CategoryPageModel> observableEmitter) {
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
        CategoryPageModel response = categoryPageModel;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!this.LIZ.isDisposed() && response.getCategoryEffects() != null) {
            ObservableEmitter<CategoryPageModel> observableEmitter = this.LIZ;
            observableEmitter.onNext(response);
            observableEmitter.onComplete();
        }
    }
}
