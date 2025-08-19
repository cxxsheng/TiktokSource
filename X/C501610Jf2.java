package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501610Jf2 implements IFetchCategoryEffectListener {
    public final Function1<CategoryPageModel, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C501610Jf2(Function1<? super CategoryPageModel, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
    public final void onFail(ExceptionResult exceptionResult) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectListener onFail: ");
        sb.append(exceptionResult);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LIZ.invoke(null);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(CategoryPageModel categoryPageModel) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectListener onSuccess: ");
        sb.append(categoryPageModel);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LIZ.invoke(categoryPageModel);
    }
}
