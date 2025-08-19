package X;

import Y.AConsumerS130S0100000_43;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21196917qW implements C07VH {
    public final GiftScope a;
    public final C1642720sjz b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        if (GiftUtilsKt.LJIILJJIL()) {
            LIZ();
            return;
        }
        CompositeDisposable compositeDisposable = this.c;
        Observable<C1640920sh5> observableCb1 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).cb1();
        final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(112);
        Disposable disposableSubscribe = observableCb1.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17qX
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                this.a = aFLambdaS402S0000000_43;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 334), 174));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:5:0x0011, B:7:0x0017, B:10:0x0027, B:12:0x0055, B:14:0x0059, B:15:0x005d, B:17:0x006e, B:19:0x0072, B:20:0x0076), top: B:28:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r9 = this;
            boolean r0 = X.C1646760sqV.LIZLLL()
            r6 = 1
            if (r0 != 0) goto L11
            X.0sjz r1 = r9.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.LynxTouchViewVisibleChange r0 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.LynxTouchViewVisibleChange
            r0.<init>(r6, r6)
            r1.LIZ(r0)
        L11:
            boolean r0 = X.C1646760sqV.LIZ()     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L27
            X.17rF r0 = X.C21201417rF.LIZ     // Catch: java.lang.Exception -> L8d
            r0.getClass()     // Catch: java.lang.Exception -> L8d
            X.17tx r0 = X.C21201417rF.LIZLLL()     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.getDisableQueryUserHonor()     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L27
            goto L99
        L27:
            java.lang.Class<X.0ogW> r0 = X.InterfaceC1486810ogW.class
            X.06Cg r0 = X.C1486800ogV.LIZ(r0)     // Catch: java.lang.Exception -> L8d
            X.0ogW r0 = (X.InterfaceC1486810ogW) r0     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getCurrentUser()     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.live.api.IBaseUseHonor r8 = r0.getUserHonor()     // Catch: java.lang.Exception -> L8d
            kotlin.properties.ReadOnlyProperty r2 = X.C1646450sq0.LJIIIZ     // Catch: java.lang.Exception -> L8d
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1646450sq0.LIZ     // Catch: java.lang.Exception -> L8d
            r0 = 8
            r0 = r1[r0]     // Catch: java.lang.Exception -> L8d
            r7 = 0
            java.lang.Object r5 = r2.getValue(r7, r0)     // Catch: java.lang.Exception -> L8d
            X.17vk r5 = (X.C21229317vk) r5     // Catch: java.lang.Exception -> L8d
            r0 = 2
            kotlin.Pair[] r4 = new kotlin.Pair[r0]     // Catch: java.lang.Exception -> L8d
            java.lang.String r2 = "payGrade"
            com.google.gson.Gson r3 = X.C0E5W.LIZJ     // Catch: java.lang.Exception -> L8d
            com.google.gson.JsonElement r1 = r3.toJsonTree(r8)     // Catch: java.lang.Exception -> L8d
            boolean r0 = r1 instanceof com.google.gson.JsonObject     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L8b
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Exception -> L8d
            if (r1 == 0) goto L8b
            com.bytedance.android.annie.param.GsonMap r0 = com.bytedance.android.annie.param.UtilsKt.LJIIIIZZ(r1)     // Catch: java.lang.Exception -> L8d
        L5d:
            kotlin.Pair r1 = kotlin.TuplesKt.to(r2, r0)     // Catch: java.lang.Exception -> L8d
            r0 = 0
            r4[r0] = r1     // Catch: java.lang.Exception -> L8d
            java.lang.String r2 = "honorSetting"
            com.google.gson.JsonElement r1 = r3.toJsonTree(r5)     // Catch: java.lang.Exception -> L8d
            boolean r0 = r1 instanceof com.google.gson.JsonObject     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L76
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Exception -> L8d
            if (r1 == 0) goto L76
            com.bytedance.android.annie.param.GsonMap r7 = com.bytedance.android.annie.param.UtilsKt.LJIIIIZZ(r1)     // Catch: java.lang.Exception -> L8d
        L76:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r7)     // Catch: java.lang.Exception -> L8d
            r4[r6] = r0     // Catch: java.lang.Exception -> L8d
            java.util.Map r2 = kotlin.collections.MapsKt.mutableMapOf(r4)     // Catch: java.lang.Exception -> L8d
            X.0sjz r1 = r9.b     // Catch: java.lang.Exception -> L8d
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.QueryUserHonorMap r0 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.QueryUserHonorMap     // Catch: java.lang.Exception -> L8d
            r0.<init>(r2)     // Catch: java.lang.Exception -> L8d
            r1.LIZ(r0)     // Catch: java.lang.Exception -> L8d
            goto L99
        L8b:
            r0 = r7
            goto L5d
        L8d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.gi.pla.bu.di.v3.rep3.lyn68"
            java.lang.String r0 = "gushond"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L99:
            X.0sYi r0 = X.C1635900sYz.LJIIIIZZ()
            if (r0 == 0) goto Lce
            io.reactivex.disposables.CompositeDisposable r4 = r9.c
            X.04Zt r0 = r0.GO0()
            io.reactivex.Observable r1 = r0.onValueChanged()
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS927S0100000_43 r2 = new kotlin.jvm.internal.ALambdaS927S0100000_43
            r0 = 333(0x14d, float:4.67E-43)
            r2.<init>(r9, r0)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 174(0xae, float:2.44E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            r4.add(r0)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21196917qW.LIZ():void");
    }

    public C21196917qW(GiftScope scope, C1642720sjz giftMVIFacade) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(giftMVIFacade, "giftMVIFacade");
        this.a = scope;
        this.b = giftMVIFacade;
        this.c = new CompositeDisposable();
    }
}
