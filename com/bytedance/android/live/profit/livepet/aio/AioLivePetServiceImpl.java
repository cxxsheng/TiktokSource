package com.bytedance.android.live.profit.livepet.aio;

import X.C07VH;
import X.C1920670zyI;
import X.C21061117Ne;
import X.C21061217Nf;
import X.C21061417Nh;
import X.C21064017Oh;
import X.C21064117Oi;
import X.C21064217Oj;
import X.C21064317Ok;
import X.C779040UaR;
import X.CallableC21064517Om;
import X.InterfaceC21060117Mu;
import X.InterfaceC21063917Og;
import Y.ACallableS419S0100000_32;
import Y.AFunctionS475S0100000_43;
import android.graphics.RectF;
import com.bytedance.android.live.profit.livepet.container.LivePetContainerWidget;
import com.bytedance.android.live.profit.livepet.container.LivePetMessageDispatcher;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AioLivePetServiceImpl implements C07VH, InterfaceC21063917Og {
    public final C21061217Nf a;
    public final LivePetMessageDispatcher b;
    public final LivePetContainerWidget c;
    public final C21064317Ok<Pair<Long, InterfaceC21060117Mu>> d;
    public final PublishSubject<Pair<Boolean, Long>> e;
    public Long f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21063917Og
    public final void unloadPet() {
        this.c.Kg();
    }

    @Override // X.InterfaceC21063917Og
    public final Observable<IPetEffectInfo> observePetEffectInfo() {
        C21064317Ok<IPetEffectInfo> c21064317Ok = this.b.d;
        c21064317Ok.getClass();
        Observable<IPetEffectInfo> observableDefer = Observable.defer(new CallableC21064517Om(true, c21064317Ok));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        return observableDefer;
    }

    @Override // X.InterfaceC21063917Og
    public final Observable<C1920670zyI> observeLinkRegion() {
        C21061117Ne parent = this.a.d;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Observable observableDefer = Observable.defer(new ACallableS419S0100000_32(parent, 3));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        Observable<C1920670zyI> map = observableDefer.map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(this, 150), 23));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC21063917Og
    public final Observable<C21064217Oj> observePetRegion() {
        C21061217Nf c21061217Nf = this.a;
        Observable<C21064217Oj> map = c21061217Nf.g.startWith((PublishSubject) c21061217Nf.e).map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(this, 151), 23)).distinctUntilChanged().map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(this, 152), 23));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.17Oh] */
    public static C21064017Oh LIZ(RectF rectF) {
        ?? r1 = new Object() { // from class: X.17Oh

            @SerializedName("left")
            public float LIZ;

            @SerializedName("top")
            public float LIZIZ;

            @SerializedName("right")
            public float LIZJ;

            @SerializedName("bottom")
            public float LIZLLL;

            public final void LIZ(float f) {
                this.LIZLLL = f;
            }

            public final void LIZIZ(float f) {
                this.LIZ = f;
            }

            public final void LIZJ(float f) {
                this.LIZJ = f;
            }

            public final void LIZLLL(float f) {
                this.LIZIZ = f;
            }
        };
        r1.LIZIZ(rectF.left);
        r1.LIZLLL(rectF.top);
        r1.LIZJ(rectF.right);
        r1.LIZ(rectF.bottom);
        return r1;
    }

    @Override // X.InterfaceC21063917Og
    public final Observable<C779040UaR> observeGiftEffectEvent(final List<Long> giftIds) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Observable map = this.e.filter(new C21064117Oi(new Function1<Pair<? extends Boolean, ? extends Long>, Boolean>() { // from class: com.bytedance.android.live.profit.livepet.aio.AioLivePetServiceImpl.observeGiftEffectEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends Boolean, ? extends Long> pair) {
                Pair<? extends Boolean, ? extends Long> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(giftIds.contains(it.getSecond()));
            }
        })).map(new AFunctionS475S0100000_43((Function1) AFLambdaS377S0000000_19.get$arr$(56), 23));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC21063917Og
    public final Observable<C21061417Nh> observeGiftTrayEvent(List<Long> giftIds) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        C21064317Ok<Pair<Long, InterfaceC21060117Mu>> c21064317Ok = this.d;
        c21064317Ok.getClass();
        Observable observableDefer = Observable.defer(new CallableC21064517Om(true, c21064317Ok));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        Observable<C21061417Nh> map = observableDefer.filter(new C21064117Oi(new ALambdaS885S0100000_1(giftIds, (List<Long>) 10))).map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(this, 149), 23));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public AioLivePetServiceImpl(C21061217Nf layoutManager, LivePetMessageDispatcher messageDispatcher, LivePetContainerWidget widget) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(messageDispatcher, "messageDispatcher");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a = layoutManager;
        this.b = messageDispatcher;
        this.c = widget;
        this.d = new C21064317Ok<>("GiftTrayRegion");
        PublishSubject<Pair<Boolean, Long>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
    }
}
