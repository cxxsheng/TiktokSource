package com.bytedance.android.livesdk.gift.grouplive.component.viewmodel;

import X.AbstractC21210017sd;
import X.C07VH;
import X.C1483690obU;
import X.C1646500sq5;
import X.C1651970syu;
import X.C17G4;
import X.C21109317cO;
import X.C21209717sa;
import X.C21209817sb;
import X.C903280ZOx;
import X.InterfaceC1642620sjp;
import X.InterfaceC21118217dp;
import X.InterfaceC289520BGh;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentDataStore;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentState;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupScope;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GroupComponentViewModel extends BaseMVIComposableViewModel<GroupComponentState, AbstractC21210017sd> implements C07VH {
    public final GroupComponentDataStore v;
    public final GroupScope w;
    public final C17G4 x;
    public final CompositeDisposable y;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return SetsKt__SetsJVMKt.setOf(this.v);
    }

    @Override // X.C07VH
    public final void onStart() {
        Observable<RevPadOrientation> observableU9;
        Disposable disposableSubscribe;
        if (PadConfigUtils.LIZJ() && ((Boolean) C1646500sq5.LIZJ.getValue(null, C1646500sq5.LIZ[1])).booleanValue() && (observableU9 = this.x.U9()) != null && (disposableSubscribe = observableU9.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 300), 162))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.y);
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        GroupScope groupScope = this.w;
        ScopeManager.LIZ.getClass();
        C1483690obU c1483690obU = (C1483690obU) ScopeManager.LJFF(groupScope, C1483690obU.class);
        if (c1483690obU != null) {
            c1483690obU.c.onNext(new C903280ZOx(false, false, 0));
        }
        this.y.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GroupComponentState();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJIILL(InterfaceC1642620sjp interfaceC1642620sjp, InterfaceC289520BGh interfaceC289520BGh) {
        AbstractC21210017sd action = (AbstractC21210017sd) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(interfaceC1642620sjp, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C21209817sb) {
            GroupScope groupScope = this.w;
            ScopeManager.LIZ.getClass();
            C1483690obU c1483690obU = (C1483690obU) ScopeManager.LJFF(groupScope, C1483690obU.class);
            if (c1483690obU != null) {
                C21209817sb c21209817sb = (C21209817sb) action;
                c1483690obU.c.onNext(new C903280ZOx(c21209817sb.LIZ, c21209817sb.LIZIZ, c21209817sb.LIZJ));
                return;
            }
            return;
        }
        if (!(action instanceof C21209717sa)) {
            return;
        }
        C21209717sa c21209717sa = (C21209717sa) action;
        this.v.LJIIIZ(c21209717sa.LIZ, c21209717sa.LIZIZ);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GroupComponentState state = (GroupComponentState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.v.LJIILIIL(), new ALambdaS980S0100000_43(state, 45));
        c21109317cO.LJ(this.v.LJIILLIIL(), new ALambdaS980S0100000_43(state, 46));
        c21109317cO.LJ(this.v.LJIIJJI(), new ALambdaS980S0100000_43(state, 47));
        c21109317cO.LJ(this.v.LJIJ(), new ALambdaS980S0100000_43(state, 48));
        c21109317cO.LJ(this.v.LJIILL(), new ALambdaS980S0100000_43(state, 49));
        c21109317cO.LJ(this.v.LJIIZILJ(), new ALambdaS980S0100000_43(state, 50));
        GroupComponentDataStore groupComponentDataStore = this.v;
        ReadOnlyProperty readOnlyProperty = groupComponentDataStore.q;
        KProperty<?>[] kPropertyArr = GroupComponentDataStore.C;
        c21109317cO.LJ((InterfaceC21118217dp) readOnlyProperty.getValue(groupComponentDataStore, kPropertyArr[8]), new ALambdaS980S0100000_43(state, 51));
        GroupComponentDataStore groupComponentDataStore2 = this.v;
        c21109317cO.LJ((InterfaceC21118217dp) groupComponentDataStore2.r.getValue(groupComponentDataStore2, kPropertyArr[9]), new ALambdaS980S0100000_43(state, 52));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupComponentViewModel(GroupComponentDataStore dataStore, GroupScope scope, C17G4 roomContext) {
        super(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.v = dataStore;
        this.w = scope;
        this.x = roomContext;
        LJIJI();
        this.y = new CompositeDisposable();
    }
}
