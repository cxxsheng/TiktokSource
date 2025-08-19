package X;

import com.google.common.base.Supplier;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413610G3o {
    public final Supplier<C0GDR> LIZ;
    public final Supplier<String> LIZIZ;

    public C413610G3o(Supplier<C0GDR> effectPlatform, Supplier<String> panelSupplier) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panelSupplier, "panelSupplier");
        this.LIZ = effectPlatform;
        this.LIZIZ = panelSupplier;
    }

    public final void LIZ(final Function1<? super List<? extends Effect>, Unit> onSuccessCallback, final Function1<? super ExceptionResult, Unit> onFailCallback) {
        Intrinsics.checkNotNullParameter(onSuccessCallback, "onSuccessCallback");
        Intrinsics.checkNotNullParameter(onFailCallback, "onFailCallback");
        C0GDR c0gdr = this.LIZ.get();
        String str = this.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        c0gdr.LJJJIL(new IFetchEffectChannelListener() { // from class: X.0FpV
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                onFailCallback.invoke(exceptionResult);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<EffectCategoryResponse> categoryResponseList;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                ArrayList arrayList = new ArrayList();
                if (effectChannelResponse2 != null && (categoryResponseList = effectChannelResponse2.getCategoryResponseList()) != null) {
                    Iterator<T> it = categoryResponseList.iterator();
                    while (it.hasNext()) {
                        arrayList.addAll(((EffectCategoryResponse) it.next()).getTotalEffects());
                    }
                }
                onSuccessCallback.invoke(arrayList);
            }
        }, str, true, false);
    }
}
