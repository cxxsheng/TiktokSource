package com.bytedance.android.livesdk.castscreen.pc.vm;

import X.C1606450rnU;
import X.C2517009mv;
import X.C951570alE;
import X.InterfaceC1616790s4A;
import Y.AActionS605S0100000_47;
import Y.AConsumerS134S0100000_47;
import Y.AFunctionS478S0100000_47;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.castscreen.api.CastScreenEpisodeApi;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PushPcOpenLiveMessageResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.RelatedPcDevicesData;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS56S2100000_47;
import kotlin.jvm.internal.ALambdaS69S0210000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes43.dex */
public final class PcPlayViewModel extends CommonPlayViewModel {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final PropertyOwner<Optional<RelatedPcDevicesData.Data>> f6241m;
    public final PropertyOwner<List<C2517009mv>> n;
    public final PropertyOwner o;
    public final PropertyOwner<C2517009mv> p;
    public final PropertyOwner q;
    public final C951570alE r;
    public final InterfaceC1616790s4A<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6242t;
    public Disposable u;

    @Override // com.bytedance.android.livesdk.castscreen.pc.vm.CommonPlayViewModel, X.C07HI
    public final void release() {
        Zk1(false);
        this.k.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PcPlayViewModel.class, "_showGuide", "get_showGuide()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        v = new KProperty[]{propertyReference1Impl};
    }

    public PcPlayViewModel() {
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        this.f6241m = new PropertyOwner<>(optional);
        PropertyOwner<List<C2517009mv>> propertyOwner = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.n = propertyOwner;
        this.o = propertyOwner;
        PropertyOwner<C2517009mv> propertyOwner2 = new PropertyOwner<>(new C2517009mv());
        this.p = propertyOwner2;
        this.q = propertyOwner2;
        C951570alE c951570alELIZ = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.r = c951570alELIZ;
        this.s = (InterfaceC1616790s4A) c951570alELIZ.LIZ(this, v[0]);
    }

    public final void el1(long j, String anchorId, PlayType playType, String str) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(playType, "playType");
        Disposable disposable = this.f6242t;
        if (disposable != null) {
            disposable.dispose();
        }
        Zk1(true);
        this.n.LIZJ(CollectionsKt__CollectionsKt.emptyList());
        Observable observableJust = Observable.just(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        Disposable disposableSubscribe = observableJust.flatMap(new AFunctionS478S0100000_47((Function1) new ALambdaS56S2100000_47(anchorId, playType, str, 0), 4)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS69S0210000_47(this, playType, false, 1), 10), new AConsumerS134S0100000_47((Function1) new ALambdaS69S0210000_47(this, false, playType, 2), 10), new AActionS605S0100000_47(this, 1));
        RxUtilKt.LIZIZ(disposableSubscribe, this.k);
        this.f6242t = disposableSubscribe;
    }

    public final void fl1(long j, final String anchorId, PlayType playType, C2517009mv deviceInfo, final String str) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(playType, "playType");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Long l = deviceInfo.b;
        if (l != null) {
            final long jLongValue = l.longValue();
            Long l2 = this.p.c.b;
            if (l2 != null && l2.longValue() == jLongValue) {
                return;
            }
            this.p.LIZJ(deviceInfo);
            Disposable disposable = this.u;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<R> observableFlatMap = al1(j, PlayType.PC, true).flatMap(new AFunctionS478S0100000_47((Function1) new Function1<Boolean, ObservableSource<? extends PushPcOpenLiveMessageResponse>>() { // from class: com.bytedance.android.livesdk.castscreen.pc.vm.PcPlayViewModel$pushPcPlayMsg$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ ObservableSource<? extends PushPcOpenLiveMessageResponse> invoke(Boolean bool) {
                    Boolean it = bool;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.booleanValue()) {
                        CastScreenEpisodeApi castScreenEpisodeApi = (CastScreenEpisodeApi) LiveClient.get().getService(CastScreenEpisodeApi.class);
                        String str2 = anchorId;
                        long j2 = jLongValue;
                        String str3 = str;
                        if (str3 == null) {
                            str3 = "";
                        }
                        return castScreenEpisodeApi.pushPcPlay(str2, j2, str3);
                    }
                    return Observable.empty();
                }
            }, 4));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            Disposable disposableSubscribe = RxUtilKt.LJ(observableFlatMap).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS519S0200000_47(this, playType, 4), 10), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 27), 10));
            RxUtilKt.LIZIZ(disposableSubscribe, this.k);
            this.u = disposableSubscribe;
        }
    }
}
