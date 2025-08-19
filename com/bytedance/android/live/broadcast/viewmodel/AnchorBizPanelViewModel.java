package com.bytedance.android.live.broadcast.viewmodel;

import X.C07Z8;
import X.C07ZH;
import X.C07ZI;
import X.C07ZJ;
import X.C07ZK;
import X.C07ZL;
import X.C07ZP;
import X.C07ZT;
import X.C07ZU;
import X.C07ZW;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C1925107Ze;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.broadcast.datalayer.AnchorBizPanelData;
import com.bytedance.android.live.broadcast.datalayer.AnchorBizPanelDataSource;
import com.bytedance.android.live.broadcast.datalayer.Suggest;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class AnchorBizPanelViewModel extends C1627510sLS {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f5652m;
    public final Context b;
    public final DataCenter c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(8));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE h = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE i = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final CompositeDisposable j;
    public Disposable k;
    public Disposable l;

    public final AnchorBizPanelDataSource Zk1() {
        return (AnchorBizPanelDataSource) this.d.getValue();
    }

    public final InterfaceC1162704Zy<C07ZW> al1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, f5652m[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnchorBizPanelViewModel.class, "indicatorAreaUIState", "getIndicatorAreaUIState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnchorBizPanelViewModel.class, "flucAreaUIState", "getFlucAreaUIState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnchorBizPanelViewModel.class, "suggestAreaUIState", "getSuggestAreaUIState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnchorBizPanelViewModel.class, "interTimeState", "getInterTimeState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnchorBizPanelViewModel.class, "nextRequestTrigger", "getNextRequestTrigger()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        f5652m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void bl1(C07ZL action) {
        Disposable disposable;
        Room room;
        Observable observableLIZ;
        List<Suggest> suggestList;
        Suggest suggest;
        String schema;
        Disposable disposableSubscribe;
        Observable observableLJII;
        AnchorBizPanelData anchorBizPanelData;
        String schema2;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C1925107Ze) {
            C07ZU.LIZIZ("process ChangeIndicatorAction");
            AnchorBizPanelDataSource anchorBizPanelDataSourceZk1 = Zk1();
            if (anchorBizPanelDataSourceZk1 != null) {
                C1925107Ze c1925107Ze = (C1925107Ze) action;
                IndicatorTitleType indicatorTitleType = c1925107Ze.LIZ;
                Intrinsics.checkNotNullParameter(indicatorTitleType, "<set-?>");
                anchorBizPanelDataSourceZk1.LIZIZ = indicatorTitleType;
                al1().setValue(new C07ZW(anchorBizPanelDataSourceZk1.LJI(), anchorBizPanelDataSourceZk1.LJ(c1925107Ze.LIZ)));
            }
        }
        Disposable disposableSubscribe2 = null;
        if (action instanceof C07ZI) {
            C07ZU.LIZIZ("process ClickAbnormalDataAction");
            AnchorBizPanelDataSource anchorBizPanelDataSourceZk12 = Zk1();
            if (anchorBizPanelDataSourceZk12 != null && (anchorBizPanelData = anchorBizPanelDataSourceZk12.LIZ) != null && (schema2 = anchorBizPanelData.getSchema()) != null && (!StringsKt__StringsKt.isBlank(schema2))) {
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, schema2);
            }
        }
        if (action instanceof C07ZP) {
            C07ZU.LIZIZ("process ClickSuggestAction");
            AnchorBizPanelDataSource anchorBizPanelDataSourceZk13 = Zk1();
            if (anchorBizPanelDataSourceZk13 != null) {
                C07ZP c07zp = (C07ZP) action;
                int i = c07zp.LIZ;
                AnchorBizPanelData anchorBizPanelData2 = anchorBizPanelDataSourceZk13.LIZ;
                if (anchorBizPanelData2 != null && (suggestList = anchorBizPanelData2.getSuggestList()) != null && (suggest = suggestList.get(i)) != null && (schema = suggest.getSchema()) != null) {
                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, schema);
                    if (c07zp.LIZIZ != -1) {
                        if (Zk1() != null && (observableLJII = AnchorBizPanelDataSource.LJII(c07zp.LIZIZ)) != null) {
                            disposableSubscribe = observableLJII.subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(14), 17), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(action, 22), 17));
                        } else {
                            disposableSubscribe = null;
                        }
                        this.l = disposableSubscribe;
                    }
                }
            }
        }
        if (action instanceof C07ZK) {
            C07ZU.LIZ("process StartNextRequestAction");
            DataCenter dataCenter = this.c;
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                long id = room.getId();
                Disposable disposable2 = this.k;
                if (disposable2 != null && !disposable2.isDisposed()) {
                    disposable2.dispose();
                }
                if (Zk1() != null && (observableLIZ = AnchorBizPanelDataSource.LIZ(id)) != null) {
                    disposableSubscribe2 = observableLIZ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3(this, id, 0), 17), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 23), 17));
                }
                this.k = disposableSubscribe2;
            } else {
                return;
            }
        }
        if (action instanceof C07ZJ) {
            C07ZU.LIZ("process ShowDefaultDataAction");
            AnchorBizPanelDataSource anchorBizPanelDataSourceZk14 = Zk1();
            if (anchorBizPanelDataSourceZk14 != null) {
                Triple<C07ZW, C07Z8, C07ZT> tripleLIZLLL = anchorBizPanelDataSourceZk14.LIZLLL();
                C07ZW first = tripleLIZLLL.getFirst();
                C07Z8 second = tripleLIZLLL.getSecond();
                C07ZT third = tripleLIZLLL.getThird();
                al1().setValue(first);
                C951570alE c951570alE = this.f;
                KProperty<?>[] kPropertyArr = f5652m;
                ((InterfaceC1162304Zu) c951570alE.LIZ(this, kPropertyArr[1])).setValue(second);
                ((InterfaceC1162304Zu) this.g.LIZ(this, kPropertyArr[2])).setValue(third);
            }
        }
        if ((action instanceof C07ZH) && (disposable = this.k) != null && !disposable.isDisposed() && disposable != null) {
            disposable.dispose();
        }
    }

    public AnchorBizPanelViewModel(Context context, DataCenter dataCenter) {
        this.b = context;
        this.c = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.j = compositeDisposable;
        compositeDisposable.add(Yk1().subscribe(new AActionS571S0100000_3(this, 0)));
    }
}
