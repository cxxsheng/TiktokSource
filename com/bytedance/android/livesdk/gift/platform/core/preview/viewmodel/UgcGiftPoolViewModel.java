package com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel;

import X.C07VH;
import X.C21231917wA;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.gift.platform.core.preview.InteractGiftRepository;
import com.bytedance.android.livesdk.gift.platform.core.preview.RequestTimer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class UgcGiftPoolViewModel implements C07VH {
    public final UgcPoolPanelScope a;
    public final PropertyOwner<C21231917wA> b;
    public final PropertyOwner c;
    public final Lazy d;

    public final InteractGiftRepository LIZIZ() {
        return (InteractGiftRepository) this.d.getValue();
    }

    @Override // X.C07VH
    public final void onStart() {
        LIZIZ().LIZLLL(this.a.getSourceFrom(), 1, new ALambdaS980S0100000_43(this, 62));
    }

    @Override // X.C07VH
    public final void onStop() {
        InteractGiftRepository interactGiftRepositoryLIZIZ = LIZIZ();
        interactGiftRepositoryLIZIZ.LJ.clear();
        RequestTimer requestTimer = interactGiftRepositoryLIZIZ.LJFF;
        Disposable disposable = requestTimer.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        requestTimer.LIZ = null;
    }

    public UgcGiftPoolViewModel(UgcPoolPanelScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        PropertyOwner<C21231917wA> propertyOwner = new PropertyOwner<>(new C21231917wA(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()));
        this.b = propertyOwner;
        this.c = propertyOwner;
        new PropertyOwner(PanelOperationState.UNKNOWN);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(74));
    }

    public final void LIZ(List<Long> topList, List<Long> dislikeList, PanelOperationState action) {
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(dislikeList, "dislikeList");
        Intrinsics.checkNotNullParameter(action, "action");
        LIZIZ().LIZIZ(topList, dislikeList, this.a.getSourceFrom(), new ALambdaS568S0200000_43(action, this, 28));
    }
}
