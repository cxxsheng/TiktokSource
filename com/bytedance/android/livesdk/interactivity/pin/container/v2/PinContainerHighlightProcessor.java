package com.bytedance.android.livesdk.interactivity.pin.container.v2;

import X.AbstractC1595250rVQ;
import X.C06EP;
import X.C06EX;
import X.C06LK;
import X.C1589730rMW;
import X.C1592160rQR;
import X.C1595140rVF;
import X.C1595150rVG;
import X.C1595490rVo;
import X.C1595560rVv;
import X.C267290ASu;
import X.C309320Bxf;
import X.C944720aaB;
import X.InterfaceC1162204Zt;
import X.InterfaceC1245504nK;
import X.InterfaceC1485280oe3;
import X.InterfaceC1595260rVR;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595350rVa;
import X.InterfaceC1595370rVc;
import X.InterfaceC1595400rVf;
import X.InterfaceC1595470rVm;
import X.InterfaceC1595550rVu;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.highlight.container.HighlightPsId;
import com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.PinCommentProcessor;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.ChatHighlightRequest;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.ChatHighlightResponseData;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.api.PinCommentApi;
import com.bytedance.android.livesdk.interactivity.pin.business.common.PinCommonPictureTextProcessor;
import com.bytedance.android.livesdk.interactivity.pin.business.im.PinImProcessor;
import com.bytedance.android.livesdk.interactivity.pin.business.microapp.PinMicroAppProcessor;
import com.bytedance.android.livesdk.interactivity.pin.business.qa.PinAnswerProcessor;
import com.bytedance.android.livesdk.interactivity.pin.business.video.PinVideoProcessor;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinWidget;
import com.bytedance.android.livesdk.interactivity.pin.ui.PinAndQARemoveDialog;
import com.bytedance.android.livesdk.interactivity.pin.ui.RemovePinConfirmDialog;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.CarouselInfo;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS21S0300100_32;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.ALambdaS60S0500000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class PinContainerHighlightProcessor extends WidgetHighlightProcessor implements InterfaceC1595270rVS, OnMessageListener {
    public final String f;
    public final List<InterfaceC1595400rVf> g;
    public final Map<Integer, InterfaceC1595400rVf> h;
    public final Map<String, C1595560rVv> i;
    public final Map<String, HighlightItem> j;
    public final Map<Integer, InterfaceC1595400rVf> k;
    public final Map<PinType, List<InterfaceC1595350rVa>> l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f6646m;
    public final Map<String, Disposable> n;
    public final C1595490rVo o;
    public final BehaviorSubject<List<HighlightItem>> p;
    public final BehaviorSubject q;
    public final int r;
    public final AObjectS169S0100000_32 s;

    @Override // X.InterfaceC1595270rVS
    public final BehaviorSubject LJIIJ() {
        return this.q;
    }

    @Override // X.InterfaceC1595270rVS
    public final Map<String, HighlightItem> LJIILJJIL() {
        return this.j;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor
    public C06LK LJIILLIIL() {
        return this.o;
    }

    @Override // X.AbstractC1595480rVn, X.InterfaceC1595520rVr
    public String getId() {
        return this.f;
    }

    public final boolean LJJ() {
        return DataCenterExtensionsKt.isAnchor(getDataCenter(), false);
    }

    @Override // X.InterfaceC1595520rVr
    public final boolean canShow() {
        return !this.i.isEmpty();
    }

    @Override // X.InterfaceC1595270rVS
    public final Context getContext() {
        return LJIILL().getContext();
    }

    @Override // X.InterfaceC1595270rVS
    public final DataCenter getDataCenter() {
        return LJIILL().getDataCenter();
    }

    @Override // X.InterfaceC1595270rVS
    public final RoomContext getDataContext() {
        return LJIILL().getDataContext();
    }

    @Override // X.InterfaceC1595270rVS
    public final long LJII() {
        HighlightContainerSyncData highlightContainerSyncDataLIZJ;
        CarouselInfo carouselInfo;
        WRDSSettingItem<HighlightContainerSyncData> wRDSSettingItemLJIJJLI = LJIJJLI();
        if (wRDSSettingItemLJIJJLI != null && (highlightContainerSyncDataLIZJ = wRDSSettingItemLJIJJLI.LIZJ()) != null && (carouselInfo = highlightContainerSyncDataLIZJ.carouselInfo) != null) {
            return carouselInfo.getTime();
        }
        return 15000L;
    }

    public final WRDSSettingItem<HighlightContainerSyncData> LJIJJLI() {
        InterfaceC1702406ep<C1592160rQR> interfaceC1702406epJo1;
        C1592160rQR value;
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (interfaceC1702406epJo1 = dataContext.jo1()) != null && (value = interfaceC1702406epJo1.getValue()) != null) {
            return value.al1();
        }
        return null;
    }

    public final Room LJIL() {
        InterfaceC1162204Zt<Room> room;
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1595270rVS
    public final String getCurrentUserId() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String idString;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            return "0";
        }
        return idString;
    }

    public List<InterfaceC1595400rVf> LJIJJ() {
        ArrayList arrayList = new ArrayList();
        if (!C1589730rMW.LIZ(getDataCenter())) {
            arrayList.add(new PinCommentProcessor());
        }
        arrayList.add(new PinAnswerProcessor());
        arrayList.add(new PinVideoProcessor());
        arrayList.add(new PinMicroAppProcessor());
        arrayList.add(new PinImProcessor());
        arrayList.add(new PinCommonPictureTextProcessor());
        return arrayList;
    }

    public final void LJJII() {
        RxUtilKt.LIZIZ(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 816), 363)), this.e);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0rVo] */
    public PinContainerHighlightProcessor() {
        super("");
        this.f = HighlightPsId.Pin.getKey();
        this.g = new ArrayList();
        this.h = new HashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.k = new HashMap();
        this.l = new EnumMap(PinType.class);
        this.f6646m = new CompositeDisposable();
        this.n = new HashMap();
        this.o = new C06LK() { // from class: X.0rVo
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return null;
            }

            @Override // X.C06LK
            public final /* synthetic */ Object[] getArgs() {
                return null;
            }

            @Override // X.C06LK
            public final boolean isHighPriorityAsyncLoad() {
                return false;
            }

            @Override // X.C06LK
            public final boolean isServiceWidget() {
                return false;
            }

            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final /* synthetic */ boolean needBuildContainer() {
                return true;
            }

            @Override // X.C06LK
            public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
                final PinContainerHighlightProcessor pinContainerHighlightProcessor = this.LIZ;
                return new InterfaceC15965066u<LayerContext>() { // from class: X.0rVs
                    @Override // X.InterfaceC15965066u
                    public final Widget LIZ(LayerContext layerContext) {
                        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                        return new PinWidget(pinContainerHighlightProcessor);
                    }
                };
            }

            @Override // X.C06LK
            public final ViewGroup widgetContainer(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                View viewLIZ = this.LIZ.LJIILL().LIZ(R.layout.__res_0x7f0d401d);
                Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewLIZ;
            }
        };
        BehaviorSubject<List<HighlightItem>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.p = behaviorSubjectCreate;
        this.q = behaviorSubjectCreate;
        this.r = UtilityKotlinExtentionsKt.LJIIJ(124);
        this.s = new AObjectS169S0100000_32(this, 60);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor, X.InterfaceC1595520rVr
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        super.onDestroy();
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (interfaceC1702406epLJIIL = dataContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(InteractivityMessageType.AnswerReview.getMessageIntType(), this);
        }
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.removeObserver("cmd_portrait_row_3_load", this.s);
        }
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((InterfaceC1595400rVf) it.next()).onDestroy();
        }
        ((ArrayList) this.g).clear();
        ((HashMap) this.h).clear();
        ((HashMap) this.k).clear();
        ((LinkedHashMap) this.i).clear();
        ((LinkedHashMap) this.j).clear();
        ((EnumMap) this.l).clear();
        ((HashMap) this.n).clear();
        this.f6646m.clear();
    }

    @Override // X.InterfaceC1595270rVS
    public final boolean LJFF(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.i.containsKey(LIZ(item));
    }

    @Override // X.InterfaceC1595270rVS
    public final InterfaceC1595400rVf LJI(HighlightItem highlightItem) {
        if (highlightItem == null) {
            return null;
        }
        return (InterfaceC1595400rVf) ((HashMap) this.h).get(Integer.valueOf(highlightItem.dataType));
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor, X.InterfaceC1595520rVr
    public final void LJIIJJI(InterfaceC1595550rVu loader) {
        C06EP c06ep;
        Intrinsics.checkNotNullParameter(loader, "loader");
        super.LJIIJJI(loader);
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            c06ep = (C06EP) dataCenter.get("cmd_portrait_row_3_load");
        } else {
            c06ep = null;
        }
        LJJIII(c06ep);
    }

    @Override // X.InterfaceC1595270rVS
    public final String LIZ(HighlightItem item) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1595400rVf interfaceC1595400rVf = (InterfaceC1595400rVf) ((HashMap) this.h).get(Integer.valueOf(item.dataType));
        if (interfaceC1595400rVf == null || (strLIZ = interfaceC1595400rVf.LIZ(item)) == null) {
            return String.valueOf(item.hashCode());
        }
        return strLIZ;
    }

    @Override // X.InterfaceC1595520rVr
    public final boolean LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1595400rVf interfaceC1595400rVf = (InterfaceC1595400rVf) ((HashMap) this.h).get(Integer.valueOf(item.dataType));
        if (interfaceC1595400rVf != null && interfaceC1595400rVf.LIZIZ(item) && TimeUtil.LIZJ() < item.endTime) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1595270rVS
    public final void LIZJ(InterfaceC1595260rVR pinWidget) {
        Intrinsics.checkNotNullParameter(pinWidget, "pinWidget");
        C267290ASu.LIZ("onPinWidgetUnload");
        Iterator<InterfaceC1595400rVf> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(pinWidget);
        }
    }

    @Override // X.InterfaceC1595270rVS
    public final void LIZLLL(InterfaceC1595260rVR pinWidget) {
        Intrinsics.checkNotNullParameter(pinWidget, "pinWidget");
        C267290ASu.LIZ("onPinWidgetLoaded");
        Iterator<InterfaceC1595400rVf> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(pinWidget);
        }
    }

    @Override // X.InterfaceC1595270rVS
    public final List<InterfaceC1595350rVa> LJIIIIZZ(PinType pinType) {
        List list;
        if (pinType == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        PinType pinType2 = PinType.All;
        if (pinType != pinType2 && (list = (List) ((EnumMap) this.l).get(pinType2)) != null) {
            arrayList.addAll(list);
        }
        List list2 = (List) ((EnumMap) this.l).get(pinType);
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    public final void LJJIFFI(List<? extends HighlightItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDisplayingItems. num=");
        sb.append(items.size());
        C267290ASu.LIZ(StringBuilderCache.release(sb));
        this.p.onNext(items);
        if (items.isEmpty()) {
            LJJII();
        }
    }

    public final void LJJIII(C06EP c06ep) {
        C06EX c06exLJII;
        if (c06ep != null && Intrinsics.areEqual(c06ep.LIZ, Boolean.TRUE)) {
            int iLJIIJ = c06ep.LIZIZ - UtilityKotlinExtentionsKt.LJIIJ(16);
            Element<?> element = this.d;
            if (element != null) {
                c06exLJII = element.LJII();
            } else {
                c06exLJII = null;
            }
            ViewProxy viewProxy = (ViewProxy) new WeakReference(c06exLJII).get();
            if (iLJIIJ > this.r && viewProxy != null) {
                viewProxy.LIZIZ(-3, iLJIIJ, -3, -3);
            }
        }
    }

    public final void onUnpinEvent(C1595140rVF<?> c1595140rVF) {
        if (c1595140rVF == null) {
            return;
        }
        PinType pinType = c1595140rVF.LIZ;
        InterfaceC1595400rVf interfaceC1595400rVf = (InterfaceC1595400rVf) ((HashMap) this.h).get(Integer.valueOf(pinType.getDataType()));
        if (interfaceC1595400rVf == null) {
            return;
        }
        String strValueOf = String.valueOf(c1595140rVF.LIZJ);
        HighlightItem highlightItem = (HighlightItem) ((LinkedHashMap) this.j).get(strValueOf);
        if (highlightItem != null && !this.i.containsKey(strValueOf)) {
            final ALambdaS60S0500000_32 aLambdaS60S0500000_32 = new ALambdaS60S0500000_32(pinType, (PinType) c1595140rVF, (C1595140rVF<?>) interfaceC1595400rVf, (InterfaceC1595400rVf) this, (PinContainerHighlightProcessor) highlightItem, (HighlightItem) 0);
            if (c1595140rVF.LIZLLL) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RemovePinConfirmDialog(getContext(), aLambdaS60S0500000_32));
                return;
            }
            PinAndQARemoveDialog pinAndQARemoveDialog = new PinAndQARemoveDialog(getContext(), new InterfaceC1245504nK() { // from class: X.0rVC
                @Override // X.InterfaceC1245504nK
                public final void LIZ() {
                    aLambdaS60S0500000_32.invoke();
                }

                @Override // X.InterfaceC1245504nK
                public final void LIZIZ() {
                    long roomId;
                    ArrayList arrayList;
                    HighlightContainerSyncData highlightContainerSyncDataLIZJ;
                    List<HighlightItem> list;
                    Room room;
                    PinContainerHighlightProcessor pinContainerHighlightProcessor = this;
                    pinContainerHighlightProcessor.getClass();
                    C267290ASu.LIZ("removeAllPinItems");
                    ChatHighlightRequest chatHighlightRequest = new ChatHighlightRequest();
                    chatHighlightRequest.actionType = 4;
                    DataCenter dataCenter = pinContainerHighlightProcessor.getDataCenter();
                    if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                        roomId = room.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    chatHighlightRequest.roomId = roomId;
                    chatHighlightRequest.scene = "comment_highlight";
                    WRDSSettingItem<HighlightContainerSyncData> wRDSSettingItemLJIJJLI = pinContainerHighlightProcessor.LJIJJLI();
                    if (wRDSSettingItemLJIJJLI != null && (highlightContainerSyncDataLIZJ = wRDSSettingItemLJIJJLI.LIZJ()) != null && (list = highlightContainerSyncDataLIZJ.highlightItems) != null) {
                        arrayList = new ArrayList(list);
                    } else {
                        arrayList = null;
                    }
                    C1595140rVF c1595140rVF2 = new C1595140rVF(PinType.All, new Object(), 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    PinCommentApi.LIZ.getClass();
                    Observable<C941030aUE<ChatHighlightResponseData>> observablePin = C1595160rVH.LIZ().pin(chatHighlightRequest.toRequestFieldMap());
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(observablePin.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS21S0300100_32(c1595140rVF2, (C1595140rVF<Object>) jCurrentTimeMillis, (long) pinContainerHighlightProcessor, (PinContainerHighlightProcessor) arrayList, (ArrayList<HighlightItem>) 1), 363), new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(pinContainerHighlightProcessor, (PinContainerHighlightProcessor) c1595140rVF2, (C1595140rVF<?>) jCurrentTimeMillis, 11L), 363)), pinContainerHighlightProcessor.e);
                }
            });
            C267290ASu.LIZ("remove pin content dialog show");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(pinAndQARemoveDialog);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("item not exists. pinId=");
        sb.append(c1595140rVF.LIZJ);
        C267290ASu.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1595520rVr
    public final void LJIIL(InterfaceC1595470rVm container) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Observable<HighlightContainerSyncData> observable;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(container, "container");
        this.c = container;
        for (InterfaceC1595400rVf interfaceC1595400rVf : LJIJJ()) {
            ((ArrayList) this.g).add(interfaceC1595400rVf);
            ((HashMap) this.h).put(Integer.valueOf(interfaceC1595400rVf.LJIILIIL().getDataType()), interfaceC1595400rVf);
            Integer numLJIILJJIL = interfaceC1595400rVf.LJIILJJIL();
            if (numLJIILJJIL != null) {
                ((HashMap) this.k).put(Integer.valueOf(numLJIILJJIL.intValue()), interfaceC1595400rVf);
            }
        }
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ((InterfaceC1595400rVf) it.next()).LJIIL(this);
        }
        WRDSSettingItem<HighlightContainerSyncData> wRDSSettingItemLJIJJLI = LJIJJLI();
        if (wRDSSettingItemLJIJJLI != null && (observable = wRDSSettingItemLJIJJLI.LJ) != null && (disposableSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) new Function1<HighlightContainerSyncData, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor$onCreate$1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData r26) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 521
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor$onCreate$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 363))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        LJIIZILJ(C1595150rVG.class, new ALambdaS916S0100000_32(this, 813));
        LJIIZILJ(C1595140rVF.class, new ALambdaS916S0100000_32(this, 814));
        LJ(PinType.All, new InterfaceC1595350rVa() { // from class: X.0rVB
            @Override // X.InterfaceC1595350rVa
            public final void LIZIZ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZIZ(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZJ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJFF(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZLLL(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZLLL(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJ(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJI(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJFF(C1595150rVG<?> c1595150rVG, Map<String, String> map) {
                C1595130rVE.LIZ(c1595150rVG, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJI(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LIZJ(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LJII(HighlightItem highlightItem, Map<String, String> map) {
                C1595130rVE.LJ(this, highlightItem, map);
            }

            @Override // X.InterfaceC1595350rVa
            public final void LIZ(HighlightItem item, Map<String, String> map) {
                String str;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(map, "map");
                if (C1589730rMW.LIZ(this.LIZ.getDataCenter())) {
                    str = "public_screen_emphasize";
                } else {
                    str = "sticker";
                }
                map.put("show_area", str);
            }
        });
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.observe("cmd_portrait_row_3_load", this.s, true);
        }
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (interfaceC1702406epLJIIL = dataContext.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 815));
        }
    }

    public final void LJIJI(final HighlightItem item) {
        Long lLJIIJ;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1595400rVf interfaceC1595400rVfLJI = LJI(item);
        if (interfaceC1595400rVfLJI != null && (lLJIIJ = interfaceC1595400rVfLJI.LJIIJ(item)) != null) {
            long jLongValue = lLJIIJ.longValue();
            String strLIZ = interfaceC1595400rVfLJI.LIZ(item);
            PinType pinTypeLJIILIIL = interfaceC1595400rVfLJI.LJIILIIL();
            if (jLongValue <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("no need to countdown. duration=");
                sb.append(jLongValue);
                sb.append(" type=");
                sb.append(pinTypeLJIILIIL);
                sb.append(" uniqueKey=");
                sb.append(strLIZ);
                C267290ASu.LIZ(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start countdown. item can display ");
            sb2.append(jLongValue);
            sb2.append(" ms. type=");
            sb2.append(pinTypeLJIILIIL);
            sb2.append(" uniqueKey=");
            sb2.append(strLIZ);
            C267290ASu.LIZ(StringBuilderCache.release(sb2));
            Disposable disposableSubscribe = Observable.timer(jLongValue, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor$countdown$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    boolean zIsReviewing;
                    C1595560rVv c1595560rVv;
                    InterfaceC1595370rVc interfaceC1595370rVcLJIIJJI;
                    PinContainerHighlightProcessor pinContainerHighlightProcessor = this.this$0;
                    HighlightItem highlightItem = item;
                    if (C309320Bxf.LIZIZ(pinContainerHighlightProcessor.LJJ())) {
                        pinContainerHighlightProcessor.LJJI(highlightItem, "over_time");
                    }
                    String strLIZ2 = pinContainerHighlightProcessor.LIZ(highlightItem);
                    InterfaceC1595400rVf interfaceC1595400rVfLJI2 = pinContainerHighlightProcessor.LJI(highlightItem);
                    if (interfaceC1595400rVfLJI2 != null && (interfaceC1595370rVcLJIIJJI = interfaceC1595400rVfLJI2.LJIIJJI(highlightItem)) != null) {
                        zIsReviewing = interfaceC1595370rVcLJIIJJI.isReviewing();
                    } else {
                        zIsReviewing = false;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("itemTimeout type=");
                    sb3.append(highlightItem.dataType);
                    sb3.append(" key=");
                    sb3.append(strLIZ2);
                    sb3.append(" isReviewing=");
                    sb3.append(zIsReviewing);
                    C267290ASu.LIZ(StringBuilderCache.release(sb3));
                    if (zIsReviewing && (c1595560rVv = (C1595560rVv) ((LinkedHashMap) pinContainerHighlightProcessor.i).get(strLIZ2)) != null) {
                        c1595560rVv.LIZJ = true;
                    }
                    if (pinContainerHighlightProcessor.j.remove(strLIZ2) != null) {
                        Map<String, HighlightItem> map = pinContainerHighlightProcessor.j;
                        ArrayList arrayList = new ArrayList(map.size());
                        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Map.Entry) it.next()).getValue());
                        }
                        pinContainerHighlightProcessor.LJJIFFI(arrayList);
                    }
                    return Unit.INSTANCE;
                }
            }, 363));
            Map<String, Disposable> map = this.n;
            Intrinsics.checkNotNull(disposableSubscribe);
            Disposable disposable = (Disposable) ((HashMap) map).put(strLIZ, disposableSubscribe);
            if (disposable != null) {
                this.f6646m.remove(disposable);
            }
            this.f6646m.add(disposableSubscribe);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        if (iMessage instanceof AnswerReviewMessage) {
            AnswerReviewMessage answerReviewMessage = (AnswerReviewMessage) iMessage;
            if (answerReviewMessage.f == 1) {
                InterfaceC1595400rVf interfaceC1595400rVf = (InterfaceC1595400rVf) ((HashMap) this.k).get(Integer.valueOf(answerReviewMessage.c));
                if (interfaceC1595400rVf == null) {
                    return;
                }
                PinType pinTypeLJIILIIL = interfaceC1595400rVf.LJIILIIL();
                long j = answerReviewMessage.h;
                String strLJIIIZ = interfaceC1595400rVf.LJIIIZ(answerReviewMessage);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("review failed. pinType=");
                sb.append(pinTypeLJIILIIL);
                sb.append(" uniqueKey=");
                sb.append(strLJIIIZ);
                sb.append(" commentId=");
                sb.append(j);
                C267290ASu.LIZ(StringBuilderCache.release(sb));
                C1595560rVv c1595560rVv = (C1595560rVv) ((LinkedHashMap) this.i).get(strLJIIIZ);
                if (c1595560rVv != null) {
                    long j2 = c1595560rVv.LIZIZ;
                    C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.PinReview, LJIL(), String.valueOf(j));
                    c944720aaBLIZ.LJIILIIL(-1);
                    c944720aaBLIZ.LJIILJJIL("pin review failed");
                    if (pinTypeLJIILIIL == null) {
                        pinTypeLJIILIIL = PinType.Unknown;
                    }
                    c944720aaBLIZ.LJ("pin_type", pinTypeLJIILIIL.getDesc());
                    c944720aaBLIZ.LJII(System.currentTimeMillis() - j2);
                    c944720aaBLIZ.LIZ().LIZ();
                }
                if (this.i.remove(strLJIIIZ) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("removeReviewItem. key=");
                    sb2.append(strLJIIIZ);
                    C267290ASu.LIZ(StringBuilderCache.release(sb2));
                    if (this.j.remove(strLJIIIZ) != null) {
                        Disposable disposable = (Disposable) ((HashMap) this.n).remove(strLJIIIZ);
                        if (disposable != null) {
                            this.f6646m.remove(disposable);
                        }
                        Map<String, HighlightItem> map = this.j;
                        ArrayList arrayList = new ArrayList(map.size());
                        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Map.Entry) it.next()).getValue());
                        }
                        LJJIFFI(arrayList);
                    }
                }
                interfaceC1595400rVf.LJII(answerReviewMessage);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPinEvent(X.C1595150rVG<?> r14) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor.onPinEvent(X.0rVG):void");
    }

    @Override // X.InterfaceC1595270rVS
    public final void LJ(PinType pinType, InterfaceC1595350rVa injector) {
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        Intrinsics.checkNotNullParameter(injector, "injector");
        List arrayList = (List) ((EnumMap) this.l).get(pinType);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((EnumMap) this.l).put((EnumMap) pinType, (PinType) arrayList);
        }
        arrayList.add(injector);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[PHI: r1
      0x0030: PHI (r1v1 com.bytedance.android.livesdk.interactivity.api.pin.container.PinType) = 
      (r1v0 com.bytedance.android.livesdk.interactivity.api.pin.container.PinType)
      (r1v4 com.bytedance.android.livesdk.interactivity.api.pin.container.PinType)
     binds: [B:3:0x0006, B:5:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem r10, java.lang.String r11) {
        /*
            r9 = this;
            r8 = r10
            X.0rVf r0 = r9.LJI(r8)
            r1 = 0
            if (r0 == 0) goto L30
            com.bytedance.android.livesdk.interactivity.api.pin.container.PinType r1 = r0.LJIILIIL()
            X.0rVc r0 = r0.LJIIJJI(r8)
            if (r0 == 0) goto L30
            long r2 = r0.getMessageId()
            java.lang.String r4 = r0.getCommentContent()
            if (r4 != 0) goto L1e
        L1c:
            java.lang.String r4 = ""
        L1e:
            com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger r0 = com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger.LIZ
            boolean r5 = r9.LJJ()
            java.util.List r7 = r9.LJIIIIZZ(r1)
            r0.getClass()
            r6 = r11
            com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger.LJFF(r1, r2, r4, r5, r6, r7, r8)
            return
        L30:
            r2 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor.LJJI(com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem, java.lang.String):void");
    }

    public void LJIJ(InterfaceC1595400rVf processor, HighlightItem item) {
        AbstractC1595250rVQ abstractC1595250rVQ;
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(item, "item");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1595370rVc interfaceC1595370rVcLJIIJJI = processor.LJIIJJI(item);
        if (interfaceC1595370rVcLJIIJJI != null && (interfaceC1595370rVcLJIIJJI instanceof AbstractC1595250rVQ) && (abstractC1595250rVQ = (AbstractC1595250rVQ) interfaceC1595370rVcLJIIJJI) != null) {
            abstractC1595250rVQ.setReviewing(true);
            abstractC1595250rVQ.setReviewingTime(jCurrentTimeMillis);
        }
        String strLIZ = processor.LIZ(item);
        this.i.put(strLIZ, new C1595560rVv(item, jCurrentTimeMillis));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addReviewingItem key=");
        sb.append(strLIZ);
        C267290ASu.LIZ(StringBuilderCache.release(sb));
        LJIJI(item);
        this.j.put(strLIZ, item);
        Map<String, HighlightItem> map = this.j;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        LJJIFFI(arrayList);
    }
}
