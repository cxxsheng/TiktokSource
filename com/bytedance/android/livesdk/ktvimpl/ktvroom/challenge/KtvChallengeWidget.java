package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge;

import X.C0PR0;
import X.C0PR3;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.InterfaceC1702506eq;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes8.dex */
public final class KtvChallengeWidget extends C0PR3 {
    public KtvSingChallengeViewModel d;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.e.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        final DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.d = (KtvSingChallengeViewModel) new ViewModelProvider(this, new ViewModelProvider.Factory(dataCenter) { // from class: X.0PTM
            public final DataCenter a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = dataCenter;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new KtvSingChallengeViewModel(this.a);
            }
        }).get(KtvSingChallengeViewModel.class);
        Pair pairLIZ = C183P.LIZ(KtvChallengeWidget$onCreate$dataContext$1.INSTANCE);
        C183Q.LIZ(C0PR0.class, (C1627510sLS) pairLIZ.getFirst());
        C0PR0 c0pr0 = (C0PR0) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0pr0.b.LIZ(c0pr0, C0PR0.e[0])).LIZLLL(this.d);
        this.e.add((Disposable) pairLIZ.getSecond());
    }
}
