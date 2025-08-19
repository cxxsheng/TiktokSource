package com.bytedance.android.live.broadcast.viewmodel;

import X.AbstractC19783912Ly;
import X.C06B7;
import X.C06B8;
import X.C07XA;
import X.C07XB;
import X.C07XL;
import X.C07XN;
import X.C07XO;
import X.C07XP;
import X.C09V6;
import X.C0CMU;
import X.C12M5;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C1639206Nf;
import X.C1639306Ng;
import X.C1639606Nj;
import X.C1918007Wl;
import X.C1918107Wm;
import X.C1918307Wo;
import X.C1918507Wq;
import X.C1918707Ws;
import X.C1919907Xe;
import X.C1920107Xg;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C274870AjC;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1456140nt3;
import X.InterfaceC1616790s4A;
import X.InterfaceC1920907Xo;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.broadcast.data.AnchorStatePanelApi;
import com.bytedance.android.live.broadcast.data.AnchorStatusData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.AnchorStatusNotifyMessage;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class AnchorStatusViewModel extends C1627510sLS implements InterfaceC1456140nt3 {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final Map<Integer, Boolean> A;
    public final Context b;
    public final DataCenter c;
    public final C07XA d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5653m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5654t;
    public String u;
    public final CompositeDisposable v;
    public final CompositeDisposable w;
    public Disposable x;
    public Disposable y;
    public Disposable z;

    public final InterfaceC1616790s4A<C09V6> Zk1() {
        return (InterfaceC1616790s4A) this.e.LIZ(this, B[0]);
    }

    public final InterfaceC1616790s4A<Unit> al1() {
        return (InterfaceC1616790s4A) this.i.LIZ(this, B[4]);
    }

    public final InterfaceC1616790s4A<Unit> bl1() {
        return (InterfaceC1616790s4A) this.h.LIZ(this, B[3]);
    }

    public final InterfaceC1162204Zt<InterfaceC1920907Xo> cl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, B[7]);
    }

    @Override // X.InterfaceC1456140nt3
    public final void closePanel() {
        bl1().LIZ(Unit.INSTANCE);
    }

    public final InterfaceC1162204Zt<C1918507Wq> dl1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, B[5]);
    }

    public final InterfaceC1162204Zt<C07XB> el1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, B[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnchorStatusViewModel.class, "bizMessageEvent", "getBizMessageEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnchorStatusViewModel.class, "hideInitPanelEvent", "getHideInitPanelEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnchorStatusViewModel.class, "showInitPanelEvent", "getShowInitPanelEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnchorStatusViewModel.class, "closePanelEvent", "getClosePanelEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnchorStatusViewModel.class, "clickEntranceDefaultOpenPanelEvent", "getClickEntranceDefaultOpenPanelEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AnchorStatusViewModel.class, "panelSuggestUIState", "getPanelSuggestUIState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AnchorStatusViewModel.class, "panelTabUIState", "getPanelTabUIState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AnchorStatusViewModel.class, "entranceUIState", "getEntranceUIState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AnchorStatusViewModel.class, "panelData", "getPanelData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // X.InterfaceC1456140nt3
    public final void H11(boolean z) {
        if (z) {
            jl1(new C06B8() { // from class: X.07Xb
            });
        } else {
            jl1(new C06B8() { // from class: X.07Xa
            });
        }
    }

    @Override // X.InterfaceC1456140nt3
    public final void e60(AnchorStatusNotifyMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C07XA c07xa = this.d;
        ((InterfaceC1162304Zu) c07xa.c.LIZ(c07xa, C07XA.e[0])).setValue(msg);
    }

    public final void gl1(C06B8 c06b8) {
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
        this.x = Observable.timer(6000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c06b8, 3), 18));
    }

    public final void hl1(int i) {
        long j;
        if (i > 0) {
            j = i;
        } else {
            j = 10;
        }
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.y = Observable.timer(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 27), 18));
    }

    public final void jl1(C06B8 newEvent) {
        Intrinsics.checkNotNullParameter(newEvent, "newEvent");
        InterfaceC1920907Xo interfaceC1920907XoLJIILIIL = cl1().getValue().LJIILIIL(newEvent);
        if (!Intrinsics.areEqual(interfaceC1920907XoLJIILIIL, cl1().getValue())) {
            cl1().setValue(interfaceC1920907XoLJIILIIL);
        }
    }

    @Override // X.InterfaceC1456140nt3
    public final void B30(int i) {
        if (i != 1) {
            if (i != 3) {
                if (i == 4) {
                    if (this.n) {
                        jl1(new C07XO() { // from class: X.07XS
                            public final int LIZ = R.drawable.__res_0x7f0871ec;

                            @Override // X.C07XO
                            public final int LIZ() {
                                return this.LIZ;
                            }
                        });
                        return;
                    }
                    jl1(new C07XO() { // from class: X.07XT
                        public final int LIZ = R.drawable.__res_0x7f0871ec;

                        @Override // X.C07XO
                        public final int LIZ() {
                            return this.LIZ;
                        }
                    });
                    gl1(new C06B8() { // from class: X.07XF
                    });
                    this.n = true;
                    return;
                }
                return;
            }
            if (this.o) {
                jl1(new C07XO() { // from class: X.07XU
                    public final int LIZ = R.drawable.__res_0x7f0871ed;

                    @Override // X.C07XO
                    public final int LIZ() {
                        return this.LIZ;
                    }
                });
                return;
            }
            jl1(new C07XO() { // from class: X.07XV
                public final int LIZ = R.drawable.__res_0x7f0871ed;

                @Override // X.C07XO
                public final int LIZ() {
                    return this.LIZ;
                }
            });
            gl1(new C06B8() { // from class: X.07XH
            });
            this.o = true;
            return;
        }
        cl1().setValue(cl1().getValue().LJIILIIL(new C06B8() { // from class: X.07XG
        }));
    }

    @Override // X.InterfaceC1456140nt3
    public final void yQ0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (this.s) {
                        jl1(new C07XP() { // from class: X.07XW
                            public final int LIZ = R.drawable.__res_0x7f0871ef;

                            @Override // X.C07XP
                            public final int LIZ() {
                                return this.LIZ;
                            }
                        });
                        return;
                    }
                    jl1(new C07XP() { // from class: X.07XX
                        public final int LIZ = R.drawable.__res_0x7f0871ef;

                        @Override // X.C07XP
                        public final int LIZ() {
                            return this.LIZ;
                        }
                    });
                    gl1(new C06B8() { // from class: X.07XI
                    });
                    this.s = true;
                    return;
                }
                return;
            }
            if (this.r) {
                jl1(new C07XP() { // from class: X.07XY
                    public final int LIZ = R.drawable.__res_0x7f0871f0;

                    @Override // X.C07XP
                    public final int LIZ() {
                        return this.LIZ;
                    }
                });
                return;
            }
            jl1(new C07XP() { // from class: X.07XZ
                public final int LIZ = R.drawable.__res_0x7f0871f0;

                @Override // X.C07XP
                public final int LIZ() {
                    return this.LIZ;
                }
            });
            gl1(new C06B8() { // from class: X.07XK
            });
            this.r = true;
            return;
        }
        jl1(new C06B8() { // from class: X.07XJ
        });
    }

    @Override // X.InterfaceC1456140nt3
    public final void J81(int i) {
        C0CMU pkService;
        if (i != 0 && i != 1 && i != 2 && i != 3 && i != 4) {
            if (i != 5) {
                if (i == 7) {
                    if (this.p) {
                        jl1(new C07XN() { // from class: X.07XQ
                            public final int LIZ = R.drawable.__res_0x7f0871ea;

                            @Override // X.C07XN
                            public final int LIZ() {
                                return this.LIZ;
                            }
                        });
                        return;
                    }
                    jl1(new C07XN() { // from class: X.07XR
                        public final int LIZ = R.drawable.__res_0x7f0871ea;

                        @Override // X.C07XN
                        public final int LIZ() {
                            return this.LIZ;
                        }
                    });
                    gl1(new C06B8() { // from class: X.07XC
                    });
                    this.p = true;
                    return;
                }
                return;
            }
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null && (pkService = iLinkServiceExternal.getPkService()) != null && pkService.Ec() > 0) {
                if (this.f5654t) {
                    jl1(new C07XN() { // from class: X.1IrM
                        public final int LIZ = C1481420oXp.LIZ();

                        @Override // X.C07XN
                        public final int LIZ() {
                            return this.LIZ;
                        }
                    });
                    return;
                }
                jl1(new C07XN() { // from class: X.1IrL
                    public final int LIZ = C1481420oXp.LIZ();

                    @Override // X.C07XN
                    public final int LIZ() {
                        return this.LIZ;
                    }
                });
                gl1(new C06B8() { // from class: X.07XD
                });
                this.f5654t = true;
                return;
            }
            if (this.q) {
                jl1(new C07XN() { // from class: X.1IrM
                    public final int LIZ = C1481420oXp.LIZ();

                    @Override // X.C07XN
                    public final int LIZ() {
                        return this.LIZ;
                    }
                });
                return;
            }
            jl1(new C07XN() { // from class: X.1IrL
                public final int LIZ = C1481420oXp.LIZ();

                @Override // X.C07XN
                public final int LIZ() {
                    return this.LIZ;
                }
            });
            gl1(new C06B8() { // from class: X.07XD
            });
            this.q = true;
            return;
        }
        jl1(new C06B8() { // from class: X.07XE
        });
    }

    public final void fl1(C1639306Ng action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C1918007Wl) {
            ALogger.i("AnchorStatusPanelData", "receive InitPanelAction");
            Observable<C12M5<AnchorStatusData>> observableQueryAnchorStatus = ((AnchorStatePanelApi) LiveClient.get().getService(AnchorStatePanelApi.class)).queryAnchorStatus(DataCenterExtensionsKt.room(this.c).getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableQueryAnchorStatus.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 24), 18), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(15), 18)), this.w);
            dl1().setValue(C1918707Ws.LIZ());
            ((InterfaceC1616790s4A) this.g.LIZ(this, B[2])).LIZ(Unit.INSTANCE);
            return;
        }
        if (action instanceof C1918107Wm) {
            ALogger.i("AnchorStatusPanelData", "receive ClickSuggestLayoutAction");
            String suggestId = dl1().getValue().LIZ;
            String curTabKey = ((C1918107Wm) action).LIZ;
            Map<String, String> map = dl1().getValue().LJII;
            Intrinsics.checkNotNullParameter(suggestId, "suggestId");
            Intrinsics.checkNotNullParameter(curTabKey, "curTabKey");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("suggest_id", suggestId);
            linkedHashMap.put("tab_key", curTabKey);
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_status_panel_suggest_click", linkedHashMap, new C274780Aj3(), Room.class);
            String str = dl1().getValue().LJFF;
            if (str == null || str.length() <= 0) {
                return;
            }
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, Uri.parse(dl1().getValue().LJFF));
            bl1().LIZ(Unit.INSTANCE);
            return;
        }
        if (action instanceof C1639206Nf) {
            bl1().LIZ(Unit.INSTANCE);
            return;
        }
        if (action instanceof C1918307Wo) {
            this.u = ((C1918307Wo) action).LIZ;
            return;
        }
        if (!(action instanceof C1639606Nj)) {
            return;
        }
        InterfaceC1920907Xo value = cl1().getValue();
        value.LIZIZ();
        Map<String, String> logParams = cl1().getValue().getLogParams();
        if (logParams == null) {
            logParams = new LinkedHashMap<>();
        }
        logParams.put("room_id", String.valueOf(DataCenterExtensionsKt.room(this.c).getId()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_live_realtime_suggestion_tray_click", logParams, new Object[0]);
        if (value instanceof C07XL) {
            C07XL c07xl = (C07XL) value;
            if (c07xl.LJII == 1) {
                String str2 = c07xl.LIZLLL;
                if (C274870AjC.LIZJ(str2)) {
                    Observable<AbstractC19783912Ly> observablePostClickStatusEntrance = ((AnchorStatePanelApi) LiveClient.get().getService(AnchorStatePanelApi.class)).postClickStatusEntrance(DataCenterExtensionsKt.room(this.c).getId(), str2);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(observablePostClickStatusEntrance.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(16), 18), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(17), 18)), this.v);
                }
            }
            if (C274870AjC.LIZJ(c07xl.LJI)) {
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, Uri.parse(c07xl.LJI));
            } else {
                al1().LIZ(Unit.INSTANCE);
            }
            jl1(new C06B7());
            return;
        }
        if (value instanceof C1919907Xe) {
            if (C274870AjC.LIZJ("sslocal://webcast_dispatch/AnchorPerfWidget/open")) {
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iBaseLiveActionHandler == null) {
                    return;
                }
                iBaseLiveActionHandler.handle(this.b, Uri.parse("sslocal://webcast_dispatch/AnchorPerfWidget/open"));
                return;
            }
            al1().LIZ(Unit.INSTANCE);
            return;
        }
        jl1(new C06B8() { // from class: X.07Xc
        });
        Object obj = ((LinkedHashMap) this.A).get(Integer.valueOf(value.LIZ()));
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj, bool) && C274870AjC.LIZJ(value.LJIIL())) {
            this.A.put(Integer.valueOf(value.LIZ()), bool);
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, Uri.parse(value.LJIIL()));
        } else if (C274870AjC.LIZJ(cl1().getValue().getSchema())) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.b, Uri.parse(cl1().getValue().getSchema()));
        } else {
            al1().LIZ(Unit.INSTANCE);
        }
    }

    public final void il1(long j, String str) {
        Disposable disposable = this.z;
        if (disposable != null) {
            disposable.dispose();
        }
        this.z = Observable.timer(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS129S1100000_3(this, str, 0), 18));
    }

    public AnchorStatusViewModel(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = context;
        this.c = dataCenter;
        C07XA c07xa = new C07XA(dataCenter);
        this.d = c07xa;
        this.e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.j = C1606420rnR.LIZ(this, new C1918507Wq(null, 0, null, null, 255), AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, new C07XB(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, new C1920107Xg(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f5653m = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.u = "";
        this.A = new LinkedHashMap();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.v = compositeDisposable;
        CompositeDisposable compositeDisposable2 = new CompositeDisposable();
        this.w = compositeDisposable2;
        C951570alE c951570alE = c07xa.c;
        KProperty<?>[] kPropertyArr = C07XA.e;
        RxUtilKt.LIZIZ(((InterfaceC1162704Zy) c951570alE.LIZ(c07xa, kPropertyArr[0])).onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 25), 18)), compositeDisposable);
        RxUtilKt.LIZIZ(((InterfaceC1162704Zy) c07xa.d.LIZ(c07xa, kPropertyArr[1])).onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 26), 18)), compositeDisposable2);
    }
}
