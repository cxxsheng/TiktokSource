package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.IBaseUser;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oe7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485320oe7 implements C07VH {
    public final InterfaceC1642330sjM a;
    public final CompositeDisposable b;
    public String c;

    @Override // X.C07VH
    public final void onStart() {
        LIZ(this, null, null, "enter_room", 3);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.dispose();
    }

    public C1485320oe7(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = new CompositeDisposable();
    }

    public static void LIZ(C1485320oe7 c1485320oe7, Function1 function1, Function0 function0, String scene, int i) {
        String userId;
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            scene = "gift_panel";
        }
        c1485320oe7.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!((Boolean) C0Q6S.LIZIZ.getValue(null, C0Q6S.LIZ[0])).booleanValue()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        IBaseUser owner = c1485320oe7.a.k6().getOwner();
        if (owner != null && (userId = owner.getUserId()) != null) {
            Disposable disposableSubscribe = ((InterfaceC1485310oe6) C658270Pl8.LIZ(InterfaceC1485310oe6.class)).queryAnchorStickerStatus(userId, owner.getSecUid(), scene).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS516S0200000_43(c1485320oe7, (C1485320oe7) function1, (Function1<? super String, Unit>) 81), 507), new AConsumerS117S0100000_30((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 49), 507));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            c1485320oe7.b.add(disposableSubscribe);
        } else {
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }
}
