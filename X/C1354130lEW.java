package X;

import Y.AFunctionS462S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354130lEW extends BaseInfoStickerStateViewModel<InfoStickerEffect> {
    public final InterfaceC1354160lEZ e;

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel
    public final Observable<Tuple3<InfoStickerEffect, CommonDataState, Integer>> Yk1(InfoStickerEffect infoStickerEffect) {
        InfoStickerEffect sticker = infoStickerEffect;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Observable map = this.e.LIZJ(sticker).map(new AFunctionS462S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(448), 34));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1354130lEW(LifecycleOwner lifecycleOwner, InterfaceC1354160lEZ repository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.e = repository;
    }
}
