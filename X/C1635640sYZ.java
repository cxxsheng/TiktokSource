package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.vip.VipRepository;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sYZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635640sYZ implements C07VH {
    public final InterfaceC1642330sjM a;
    public final VipRepository b;
    public final CompositeDisposable c;
    public Disposable d;
    public final long e;

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.d;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.d = null;
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        String userId;
        InterfaceC1642330sjM interfaceC1642330sjM;
        IRoom iRoomK6;
        IRoom iRoomK62;
        IBaseUser owner;
        if (((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            this.b.LIZ("enter");
        } else {
            RxUtilKt.LIZIZ(RxUtilKt.LJ(this.a.Oh()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 67), 57)), this.c);
        }
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        InterfaceC1642330sjM interfaceC1642330sjM2 = this.a;
        if (interfaceC1642330sjM2 != null && (iRoomK62 = interfaceC1642330sjM2.k6()) != null && (owner = iRoomK62.getOwner()) != null) {
            userId = owner.getUserId();
        } else {
            userId = null;
        }
        if (!Intrinsics.areEqual(userId, idString) && (interfaceC1642330sjM = this.a) != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null && iRoomK6.isPaidSubscribeRoom()) {
            Disposable disposable = this.d;
            if (disposable != null && !disposable.isDisposed()) {
                Disposable disposable2 = this.d;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.d = null;
            }
            this.d = Observable.interval(this.e, TimeUnit.MINUTES).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 68), 57), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(92), 57));
        }
    }

    public C1635640sYZ(InterfaceC1642330sjM roomDataService, VipRepository repository) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = roomDataService;
        this.b = repository;
        this.c = new CompositeDisposable();
        this.e = 5L;
    }
}
