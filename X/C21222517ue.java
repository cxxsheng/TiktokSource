package X;

import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222517ue implements InterfaceC21225517v8, C07VH {
    public final InterfaceC1651140sxZ a;
    public final InterfaceC1636450sZs b;
    public final GiftScope c;
    public final BehaviorSubject<List<GiftExtraInfo>> d;
    public final CompositeDisposable e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC21225517v8
    public final BehaviorObservableImpl LIZ() {
        return new BehaviorObservableImpl(this.d);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.clear();
    }

    public C21222517ue(InterfaceC1651140sxZ giftExtraDataStore, InterfaceC1636450sZs roomDataService, GiftScope scope) {
        Intrinsics.checkNotNullParameter(giftExtraDataStore, "giftExtraDataStore");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = giftExtraDataStore;
        this.b = roomDataService;
        this.c = scope;
        BehaviorSubject<List<GiftExtraInfo>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(List_jvmAndroidSharedKt.kmpListOf(new GiftExtraInfo[0]));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.d = behaviorSubjectCreateDefault;
        this.e = new CompositeDisposable();
    }
}
