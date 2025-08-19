package X;

import Y.AFunctionS462S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354140lEX extends BaseInfoStickerStateViewModel<ProviderEffect> {
    public final InterfaceC1354150lEY e;

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel
    public final Observable<Tuple3<ProviderEffect, CommonDataState, Integer>> Yk1(ProviderEffect providerEffect) {
        ProviderEffect sticker = providerEffect;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Observable map = this.e.LIZIZ(sticker).map(new AFunctionS462S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(447), 33));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1354140lEX(LifecycleOwner lifecycleOwner, InterfaceC1354150lEY repository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.e = repository;
    }
}
