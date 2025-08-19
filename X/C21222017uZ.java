package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17uZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222017uZ implements InterfaceC21225317v6, C07VH {
    public final InterfaceC21225817vB a;
    public final InterfaceC1636450sZs b;
    public final BehaviorSubject<List<IProp>> c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    @Override // X.InterfaceC21225317v6
    public final BehaviorObservableImpl Kh() {
        String idString;
        InterfaceC21225817vB interfaceC21225817vB = this.a;
        long jLIZ = C20880316gY.LIZ(this.b.k6());
        IBaseUser owner = this.b.k6().getOwner();
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        DisposableKt.bind(interfaceC21225817vB.LIZ(jLIZ, C20880316gY.LIZ(this.b.k6()), idString).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 327), 593), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(153), 594)), this.d);
        return new BehaviorObservableImpl(this.c);
    }

    public C21222017uZ(InterfaceC21225817vB propListRemoteDataSource, InterfaceC1636450sZs roomDataService) {
        Intrinsics.checkNotNullParameter(propListRemoteDataSource, "propListRemoteDataSource");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = propListRemoteDataSource;
        this.b = roomDataService;
        BehaviorSubject<List<IProp>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(List_jvmAndroidSharedKt.kmpListOf(new IProp[0]));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.c = behaviorSubjectCreateDefault;
        this.d = new CompositeDisposable();
    }
}
