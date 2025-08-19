package com.bytedance.android.livesdk.castscreen.pc.vm;

import X.C07HI;
import X.C07HN;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1616790s4A;
import Y.AFunctionS478S0100000_47;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.castscreen.api.CastScreenEpisodeApi;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS69S0210000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes43.dex */
public class CommonPlayViewModel extends C1627510sLS implements C07HI {
    public static final /* synthetic */ KProperty<Object>[] l;
    public DataCenter b;
    public final PropertyOwner<Boolean> c;
    public final PropertyOwner d;
    public final C951570alE e;
    public final InterfaceC1616790s4A<Unit> f;
    public final C951570alE g;
    public final InterfaceC1616790s4A<C07HN> h;
    public final C951570alE i;
    public final InterfaceC1616790s4A<Unit> j;
    public final CompositeDisposable k;

    @Override // X.C07HI
    public final InterfaceC1616790s4A<C07HN> H10() {
        return this.h;
    }

    @Override // X.C07HI
    public final InterfaceC1616790s4A<Unit> Hf1() {
        return this.f;
    }

    @Override // X.C07HI
    public final PropertyOwner vt0() {
        return this.d;
    }

    public final InterfaceC1616790s4A<Unit> bl1() {
        return (InterfaceC1616790s4A) this.e.LIZ(this, l[0]);
    }

    public final boolean cl1() {
        return this.c.c.booleanValue();
    }

    public void release() {
        this.k.clear();
        Zk1(false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CommonPlayViewModel.class, "_playSuccess", "get_playSuccess()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CommonPlayViewModel.class, "_castResult", "get_castResult()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CommonPlayViewModel.class, "_scanTimeOut", "get_scanTimeOut()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public CommonPlayViewModel() {
        PropertyOwner<Boolean> propertyOwner = new PropertyOwner<>(Boolean.FALSE);
        this.c = propertyOwner;
        this.d = propertyOwner;
        this.e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f = bl1();
        C951570alE c951570alELIZ = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.g = c951570alELIZ;
        KProperty<?>[] kPropertyArr = l;
        this.h = (InterfaceC1616790s4A) c951570alELIZ.LIZ(this, kPropertyArr[1]);
        C951570alE c951570alELIZ2 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.i = c951570alELIZ2;
        this.j = (InterfaceC1616790s4A) c951570alELIZ2.LIZ(this, kPropertyArr[2]);
        this.k = new CompositeDisposable();
    }

    public final void Zk1(boolean z) {
        this.c.LIZJ(Boolean.valueOf(z));
    }

    public final void dl1(C07HN castResult) {
        Intrinsics.checkNotNullParameter(castResult, "castResult");
        ((InterfaceC1616790s4A) this.g.LIZ(this, l[1])).LIZ(castResult);
    }

    public final Observable<Boolean> al1(long j, PlayType playType, boolean z) {
        Intrinsics.checkNotNullParameter(playType, "playType");
        Observable<Boolean> observableOnErrorReturn = ((CastScreenEpisodeApi) LiveClient.get().getService(CastScreenEpisodeApi.class)).featPadPlay(j, playType.getValue()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS69S0210000_47(this, playType, z, 0), 3)).onErrorReturn(new AFunctionS478S0100000_47((Function1) AFLambdaS356S0000000_4.get$arr$(79), 3));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        return observableOnErrorReturn;
    }
}
