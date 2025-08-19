package com.bytedance.android.live.profit.redpacket;

import X.C17SY;
import X.C21075117So;
import X.C2481609hD;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.ILuckyBoxMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RedPacketIMDataSource implements Disposable {
    public final CompositeDisposable a;
    public final PublishSubject<C17SY> b;
    public final PublishSubject c;
    public final PublishSubject<ILuckyBoxMessage> d;
    public final PublishSubject e;
    public final PublishSubject<String> f;
    public final PublishSubject g;
    public final PublishSubject<Unit> h;
    public final PublishSubject i;
    public final PropertyOwner<Pair<String, List<String>>> j;
    public final PropertyOwner<Pair<String, List<String>>> k;
    public final PropertyOwner<C21075117So> l;

    /* renamed from: m, reason: collision with root package name */
    public final PropertyOwner<C21075117So> f6052m;
    public final Function1<InterfaceC1638720sdX, Unit> n;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    public RedPacketIMDataSource(InterfaceC1641580si9 messageService, CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(cd, "cd");
        this.a = cd;
        PublishSubject<C17SY> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = publishSubjectCreate;
        PublishSubject<ILuckyBoxMessage> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.d = publishSubjectCreate2;
        this.e = publishSubjectCreate2;
        PublishSubject<String> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.f = publishSubjectCreate3;
        this.g = publishSubjectCreate3;
        PublishSubject<Unit> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.h = publishSubjectCreate4;
        this.i = publishSubjectCreate4;
        PropertyOwner<Pair<String, List<String>>> propertyOwner = new PropertyOwner<>(new Pair("", CollectionsKt__CollectionsKt.emptyList()));
        this.j = propertyOwner;
        this.k = propertyOwner;
        PropertyOwner<C21075117So> propertyOwner2 = new PropertyOwner<>(new C21075117So(null, null, null));
        this.l = propertyOwner2;
        this.f6052m = propertyOwner2;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 64);
        this.n = aLambdaS916S0100000_32;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJIJJ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) aLambdaS916S0100000_32, 55)), cd);
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJIJJLI, false, null).subscribe(new AConsumerS119S0100000_32((Function1) aLambdaS916S0100000_32, 55)), cd);
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJIL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) aLambdaS916S0100000_32, 55)), cd);
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJJ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) aLambdaS916S0100000_32, 55)), cd);
        RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS592S0100000_32(this, 2)), cd);
    }
}
