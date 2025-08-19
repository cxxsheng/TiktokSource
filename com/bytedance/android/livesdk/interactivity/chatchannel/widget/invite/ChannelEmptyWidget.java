package com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite;

import X.C05F3;
import X.C0XF0;
import X.C1366770lYu;
import X.C1366780lYv;
import X.C1578620r4b;
import X.C1578630r4c;
import X.C1578720r4l;
import X.C1578730r4m;
import X.C1578880r51;
import X.C1578890r52;
import X.C1578920r55;
import X.C1579400r5r;
import X.C1585180rFB;
import X.C1585190rFC;
import X.C1585210rFE;
import X.C1585220rFF;
import X.C1585240rFH;
import X.C1585250rFI;
import X.C1585270rFK;
import X.C1585280rFL;
import X.C1585300rFN;
import X.C1585320rFP;
import X.C1585330rFQ;
import X.C1585340rFR;
import X.C1585350rFS;
import X.C1585360rFT;
import X.C1585380rFV;
import X.C1585400rFX;
import X.C1585490rFg;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579120r5P;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579360r5n;
import X.InterfaceC1585310rFO;
import X.InterfaceC1585370rFU;
import X.InterfaceC1585430rFa;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AOSubscribeS372S0200000_32;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV2;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.adapter.InviteeGroupChatViewBinder;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.live.livehostimpl.im.IMServiceWrapper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.LambdaObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelEmptyWidget extends RoomRecyclableWidget implements InterfaceC1585430rFa, InterfaceC1585310rFO, InterfaceC1578860r4z, InterfaceC1585370rFU {
    public TextView a;
    public RecyclerView b;
    public C849740XEz c;
    public final List<Object> d = new ArrayList();
    public final Map<String, C1585360rFT> e = new LinkedHashMap();
    public final List<C1585380rFV> f = new ArrayList();
    public final List<C1585380rFV> g = new ArrayList();
    public CompositeDisposable h = new CompositeDisposable();

    @Override // X.InterfaceC1578860r4z
    public final void Bb(long j, Throwable th) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void D1(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void L1(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void M4(long j, long j2, Long l, Long l2, Throwable th) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void Mb() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void V8(long j) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e1f;
    }

    @Override // X.InterfaceC1578860r4z
    public final void h0(long j) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1578860r4z
    public final void u2() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void P6() {
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(getRoomContext());
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.Sr0(this);
        }
    }

    @Override // X.InterfaceC1585310rFO
    public final void LJJLIIIJILLIZJL() {
        RoomContext roomContext;
        DataCenter dataCenter;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
        Context context = this.context;
        if (context == null || (roomContext = getRoomContext()) == null || (dataCenter = this.dataCenter) == null || (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContext)) == null) {
            return;
        }
        interfaceC1579000r5DLIZIZ.ic0(this);
        C1578720r4l c1578720r4l = new C1578720r4l("chat_tab");
        C1578620r4b.LIZ(context, roomContext, interfaceC1579000r5DLIZIZ, new C1578630r4c(true, 0L, false, c1578720r4l), dataCenter).LIZJ(this.h);
        C1578730r4m.LIZ(c1578720r4l);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Ig("unload");
        ((ArrayList) this.d).clear();
        C849740XEz c849740XEz = this.c;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiTypeAdapter");
            c849740XEz = null;
        }
        c849740XEz.notifyDataSetChanged();
        ((ArrayList) this.g).clear();
        ((LinkedHashMap) this.e).clear();
        ((ArrayList) this.f).clear();
        CompositeDisposable compositeDisposable = this.h;
        compositeDisposable.dispose();
        compositeDisposable.clear();
    }

    public final void Kg() {
        Observable observableMergeDelayError;
        Observable<List<C1585380rFV>> observableDoOnNext;
        Observable<List<C1585380rFV>> observableDoOnError;
        ((ArrayList) this.g).clear();
        ((ArrayList) this.f).clear();
        IHostUser iHostUserLJIL = C1606010rmm.LIZIZ.user();
        if (iHostUserLJIL != null) {
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget$prepareInviteContactList$1$groupChatObservable$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<List<C1585380rFV>> emitter) {
                    InterfaceC1579120r5P hostIMService;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                    if (iHostBusiness != null && (hostIMService = iHostBusiness.getHostIMService()) != null) {
                        ((IMServiceWrapper) hostIMService).LIZ(new ALambdaS40S0200100_32(this.LIZ, (ChannelEmptyWidget) jCurrentTimeMillis, (long) emitter, (ObservableEmitter<List<C1585380rFV>>) 8));
                    } else {
                        emitter.onComplete();
                        this.LIZ.Ig("load group chat failed. hostIMService is null");
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableObserveOn = Observable.create(new AOSubscribeS372S0200000_32(iHostUserLJIL, this, 3)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<List<C1585380rFV>> observableLoadRecommendUserList = iHostUserLJIL.loadRecommendUserList(20);
            if (observableLoadRecommendUserList != null && (observableDoOnNext = observableLoadRecommendUserList.doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(this, jCurrentTimeMillis, 27), 298))) != null && (observableDoOnError = observableDoOnNext.doOnError(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 666), 298))) != null) {
                observableMergeDelayError = Observable.mergeDelayError(observableCreate, observableObserveOn, observableDoOnError);
            } else {
                observableMergeDelayError = Observable.mergeDelayError(observableCreate, observableObserveOn);
            }
            observableMergeDelayError.subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LambdaObserver(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 663), 298), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 664), 298), new AActionS592S0100000_32(this, 27), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 665), 298)));
        }
    }

    public final void Jg() {
        ImageModel imageModel;
        String idString;
        WidgetManager widgetManager;
        IHostUser iHostUserLJIL;
        WidgetManager widgetManager2;
        Object objLIZ;
        WidgetManager widgetManager3;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        InterfaceC1162204Zt<User> user;
        User value;
        ((ArrayList) this.d).clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        RoomContext dataContext = getDataContext();
        if (dataContext == null || (user = dataContext.getUser()) == null || (value = user.getValue()) == null || (imageModel = value.getAvatarLarge()) == null) {
            imageModel = new ImageModel();
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            idString = "";
        }
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            C1585380rFV c1585380rFV = (C1585380rFV) it.next();
            Widget.WidgetCallback widgetCallback = this.widgetCallback;
            if (widgetCallback != null) {
                widgetManager3 = widgetCallback.getWidgetManager();
            } else {
                widgetManager3 = null;
            }
            arrayList2.add(new C1585330rFQ(c1585380rFV, this, widgetManager3));
            arrayList5.add(c1585380rFV);
        }
        Iterator it2 = ((ArrayList) this.g).iterator();
        while (it2.hasNext()) {
            C1585380rFV c1585380rFV2 = (C1585380rFV) it2.next();
            if (!Intrinsics.areEqual(idString, c1585380rFV2.LJII)) {
                if (c1585380rFV2.LJ) {
                    c1585380rFV2.LJIIJJI.put("enter_from", "sjb_match_chat_channel");
                    c1585380rFV2.LJIIJJI.put("card_type", "card");
                    c1585380rFV2.LJIIJJI.put("rec_uid", c1585380rFV2.LJII);
                    c1585380rFV2.LJIIJJI.put("impr_order", String.valueOf(arrayList4.size()));
                    arrayList4.add(new C1585350rFS(c1585380rFV2, this, this));
                } else {
                    if (!c1585380rFV2.LIZLLL) {
                        Iterator it3 = ((ArrayList) this.f).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next = it3.next();
                            if (Intrinsics.areEqual(((C1585380rFV) next).LJII, c1585380rFV2.LJII)) {
                                if (next != null) {
                                }
                            }
                        }
                    }
                    Widget.WidgetCallback widgetCallback2 = this.widgetCallback;
                    if (widgetCallback2 != null) {
                        widgetManager2 = widgetCallback2.getWidgetManager();
                    } else {
                        widgetManager2 = null;
                    }
                    arrayList3.add(new C1585340rFR(c1585380rFV2, this, widgetManager2));
                    arrayList5.add(c1585380rFV2);
                    if (arrayList.size() < 2 && c1585380rFV2.LIZLLL && c1585380rFV2.LJI != null && (objLIZ = ModelUtilsKt.LIZ(ImageModel.class, c1585380rFV2.LJI)) != null) {
                        arrayList.add(objLIZ);
                    }
                }
            }
        }
        for (int i = 0; arrayList.size() < 2 && arrayList4.size() > 0 && i < arrayList4.size(); i++) {
            Object obj = arrayList4.get(i);
            if (((C1585360rFT) obj).LIZ.LJI == null) {
                obj = null;
            }
            C1585360rFT c1585360rFT = (C1585360rFT) obj;
            if (c1585360rFT != null) {
                Object objLIZ2 = ModelUtilsKt.LIZ(ImageModel.class, c1585360rFT.LIZ.LJI);
                if (objLIZ2 == null) {
                    return;
                } else {
                    arrayList.add(objLIZ2);
                }
            }
        }
        if (arrayList3.isEmpty() && arrayList4.isEmpty()) {
            ((ArrayList) this.d).clear();
            ((ArrayList) this.d).add(new C1585190rFC(this));
            C849740XEz c849740XEz = this.c;
            if (c849740XEz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiTypeAdapter");
                c849740XEz = null;
            }
            c849740XEz.notifyDataSetChanged();
            TextView textView = this.a;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                if (size == 2) {
                    ((ArrayList) this.d).add(new C1585250rFI(imageModel, (ImageModel) arrayList.get(0), (ImageModel) arrayList.get(1)));
                }
            } else {
                ((ArrayList) this.d).add(new C1585280rFL(imageModel, (ImageModel) arrayList.get(0)));
            }
        } else {
            ((ArrayList) this.d).add(new C1585220rFF(imageModel));
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ((ArrayList) this.d).add(new Object() { // from class: X.0rFP
        });
        if (arrayList3.size() > 0) {
            List<Object> list = this.d;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119351);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            ((ArrayList) list).add(new C1366780lYv(strLJJIII));
            ((ArrayList) this.d).addAll(arrayList2);
            ((ArrayList) this.d).addAll(arrayList3);
        }
        if (arrayList4.size() > 0) {
            List<Object> list2 = this.d;
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119352);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            ((ArrayList) list2).add(new C1366780lYv(strLJJIII2));
            ((ArrayList) this.d).addAll(arrayList4);
        }
        C849740XEz c849740XEz2 = this.c;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiTypeAdapter");
            c849740XEz2 = null;
        }
        c849740XEz2.notifyDataSetChanged();
        Widget.WidgetCallback widgetCallback3 = this.widgetCallback;
        if (widgetCallback3 != null && (widgetManager = widgetCallback3.getWidgetManager()) != null && (iHostUserLJIL = C1606010rmm.LIZIZ.user()) != null) {
            iHostUserLJIL.fetchActiveStatusList(widgetManager, arrayList5);
        }
    }

    @Override // X.InterfaceC1578860r4z
    public final void Dg(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void F0(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    public final void Ig(String str) {
        ALogger.i("ChannelEmptyWidget", str);
    }

    @Override // X.InterfaceC1578860r4z
    public final void S9(List<? extends InterfaceC1579180r5V> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
    }

    @Override // X.InterfaceC1578860r4z
    public final void af(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void f3(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void i6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void p6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1585370rFU
    public final void ig(C1585350rFS itemUser) {
        Intrinsics.checkNotNullParameter(itemUser, "itemUser");
        IHostUser iHostUserLJIL = C1606010rmm.LIZIZ.user();
        if (iHostUserLJIL != null) {
            iHostUserLJIL.followRecommendUser(itemUser.LIZ);
        }
    }

    @Override // X.InterfaceC1585370rFU
    public final void n8(C1585350rFS itemUser) {
        Intrinsics.checkNotNullParameter(itemUser, "itemUser");
        IHostUser iHostUserLJIL = C1606010rmm.LIZIZ.user();
        if (iHostUserLJIL != null) {
            iHostUserLJIL.logRecommendUserShow(itemUser.LIZ);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<C1578920r55> state;
        Disposable disposableLIZ;
        Ig(TrackLoadSettingsAtom.TYPE);
        if (this.h.isDisposed()) {
            this.h = new CompositeDisposable();
        }
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(getRoomContext());
        if (interfaceC1579360r5nLJII != null && (state = interfaceC1579360r5nLJII.getState()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(state, new ALambdaS916S0100000_32(this, 661))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.h);
        }
        Kg();
        TextView textView = this.a;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new Function1<View, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget$onLoad$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    RoomContext roomContext;
                    InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
                    C1578720r4l c1578720r4l;
                    View it = view;
                    Intrinsics.checkNotNullParameter(it, "it");
                    ChannelEmptyWidget channelEmptyWidget = this.this$0;
                    Context context = channelEmptyWidget.context;
                    if (context != null && (roomContext = channelEmptyWidget.getRoomContext()) != null && (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContext)) != null) {
                        interfaceC1579000r5DLIZIZ.ic0(channelEmptyWidget);
                        if (channelEmptyWidget.e.isEmpty()) {
                            c1578720r4l = new C1578720r4l("chat_tab");
                            DataCenter dataCenter = channelEmptyWidget.dataCenter;
                            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                            C1578620r4b.LIZ(context, roomContext, interfaceC1579000r5DLIZIZ, new C1578630r4c(false, 0L, false, c1578720r4l), dataCenter).LIZJ(channelEmptyWidget.h);
                        } else {
                            ArrayList arrayList = new ArrayList(channelEmptyWidget.e.size());
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            boolean z = false;
                            boolean z2 = false;
                            for (C1585360rFT c1585360rFT : ((LinkedHashMap) channelEmptyWidget.e).values()) {
                                if (c1585360rFT instanceof C1585330rFQ) {
                                    arrayList3.add(c1585360rFT.LIZ);
                                    z = true;
                                    z2 = true;
                                } else {
                                    C1585380rFV c1585380rFV = c1585360rFT.LIZ;
                                    if (!c1585380rFV.LIZLLL) {
                                        arrayList3.add(c1585380rFV);
                                        z = true;
                                    } else {
                                        arrayList2.add(c1585380rFV);
                                    }
                                }
                                arrayList.add(c1585360rFT.LIZ);
                            }
                            int size = arrayList.size();
                            Gson gson = GsonHelper.get();
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(((C1585380rFV) it2.next()).LJII);
                            }
                            String json = GsonProtectorUtils.toJson(gson, arrayList4);
                            Gson gson2 = GsonHelper.get();
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                arrayList5.add(((C1585380rFV) it3.next()).LJII);
                            }
                            c1578720r4l = new C1578720r4l(size, "chat_tab", json, z, z2, GsonProtectorUtils.toJson(gson2, arrayList5));
                            new ChatChannelCreateAndInviteRequestV2(context, roomContext, interfaceC1579000r5DLIZIZ, c1578720r4l, arrayList).LIZJ(channelEmptyWidget.h);
                        }
                        C1578730r4m.LIZ(c1578720r4l);
                    }
                    return Unit.INSTANCE;
                }
            }));
            LiveAccessibilityHelper.LIZLLL(textView, new AccessibilityDelegateCompat() { // from class: X.0Lx1
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 662), 298)), this.h);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.fd9);
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.recycler_view);
        C849740XEz c849740XEz = new C849740XEz(this.d);
        c849740XEz.LLLLJI(C1585220rFF.class, new C0XF0<C1585220rFF, C1585240rFH>() { // from class: X.0rFG
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1585220rFF c1585220rFF) {
                C1585240rFH holder = (C1585240rFH) viewHolder;
                C1585220rFF item = c1585220rFF;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ImageLoader.LJFF(holder.a, item.LIZ);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ccb, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1585240rFH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        c849740XEz.LLLLJI(C1585280rFL.class, new C0XF0<C1585280rFL, C1585300rFN>() { // from class: X.0rFM
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1585280rFL c1585280rFL) {
                C1585300rFN holder = (C1585300rFN) viewHolder;
                C1585280rFL item = c1585280rFL;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ImageLoader.LJFF(holder.a, item.LIZ);
                ImageLoader.LJFF(holder.b, item.LIZIZ);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ccd, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1585300rFN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        c849740XEz.LLLLJI(C1585250rFI.class, new C0XF0<C1585250rFI, C1585270rFK>() { // from class: X.0rFJ
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ccc, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1585270rFK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1585250rFI c1585250rFI) {
                C1585270rFK holder = (C1585270rFK) viewHolder;
                C1585250rFI item = c1585250rFI;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ImageLoader.LJFF(holder.a, item.LIZ);
                ImageLoader.LJFF(holder.b, item.LIZIZ);
                ImageLoader.LJFF(holder.c, item.LIZJ);
            }
        });
        c849740XEz.LLLLJI(C1585190rFC.class, new C0XF0<C1585190rFC, C1585210rFE>() { // from class: X.0rFD
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cca, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1585210rFE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1585190rFC c1585190rFC) {
                C1585210rFE holder = (C1585210rFE) viewHolder;
                C1585190rFC item = c1585190rFC;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, C05F3.LIZ(500L, new ALambdaS916S0100000_32(item, 667)));
            }
        });
        c849740XEz.LLLLJI(C1585320rFP.class, new C0XF0<C1585320rFP, C1585180rFB>() { // from class: X.0rFA
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C1585320rFP item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cd3, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0rFB
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }
        });
        c849740XEz.LLLLJI(C1366780lYv.class, new C0XF0<C1366780lYv, C1366770lYu>() { // from class: X.0lYt
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C1366780lYv c1366780lYv) {
                C1366780lYv item = c1366780lYv;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.zdu)).setText(item.LIZ);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cd2, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lYu
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }
        });
        c849740XEz.LLLLJI(C1585330rFQ.class, new InviteeGroupChatViewBinder());
        c849740XEz.LLLLJI(C1585340rFR.class, new C0XF0<C1585340rFR, C1585490rFg>() { // from class: X.0rFf
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cd0, parent, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        LiveAccessibilityHelper.LJIIIIZZ(viewGroup.getChildAt(i));
                    }
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1585490rFg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: Type inference failed for: r0v17, types: [X.0rFh] */
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1585340rFR c1585340rFR) {
                C1585520rFj c1585520rFj;
                Fragment fragment;
                final C1585490rFg holder = (C1585490rFg) viewHolder;
                final C1585340rFR item = c1585340rFR;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.h = item;
                if (item.LIZ.LIZLLL) {
                    holder.a.setVisibility(0);
                    holder.b.setVisibility(8);
                    ImageLoader.LJFF(holder.a, item.LIZ.LJI);
                } else {
                    holder.a.setVisibility(8);
                    holder.b.setVisibility(0);
                    ImageLoader.LJFF(holder.b, item.LIZ.LJI);
                }
                holder.d.setText(item.LIZ.LJFF);
                holder.e.setChecked(item.LIZIZ);
                if (holder.f == null && (fragment = item.LIZLLL) != null) {
                    holder.f = C1606010rmm.LIZIZ.user().createIContactActiveViewHolder(fragment, holder.c);
                }
                if (holder.g == null) {
                    holder.g = new InterfaceC1585530rFk() { // from class: X.0rFh
                        @Override // X.InterfaceC1585530rFk
                        public final void LIZ(boolean z) {
                            if (z) {
                                holder.c.setVisibility(0);
                                holder.c.setImageResource(R.drawable.__res_0x7f08665d);
                                holder.a.setCircleRadius(UtilityKotlinExtentionsKt.LJIIJ(10));
                                holder.b.setCircleRadius(UtilityKotlinExtentionsKt.LJIIJ(10));
                                return;
                            }
                            holder.c.setVisibility(8);
                            holder.a.setCircleRadius(0.0f);
                            holder.b.setCircleRadius(0.0f);
                        }
                    };
                }
                InterfaceC1485560oeV interfaceC1485560oeV = holder.f;
                if (interfaceC1485560oeV != null) {
                    C1585380rFV c1585380rFV = item.LIZ;
                    C1585500rFh c1585500rFh = holder.g;
                    C1585550rFm c1585550rFm = (C1585550rFm) interfaceC1485560oeV;
                    Object obj = c1585380rFV.LIZ;
                    if (obj instanceof IMContact) {
                        if (c1585500rFh != null) {
                            c1585520rFj = new C1585520rFj(c1585500rFh);
                        } else {
                            c1585520rFj = null;
                        }
                        c1585550rFm.LIZ.LIZ((IMContact) obj, c1585520rFj);
                    }
                }
                LiveAccessibilityHelper.LIZLLL(holder.itemView, new AccessibilityDelegateCompat() { // from class: X.0rFb
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        String str = item.LIZ.LJFF;
                        if (str == null) {
                            str = "未知用户";
                        }
                        info.setContentDescription(str);
                        info.setClassName(Button.class.getName());
                        info.setSelected(holder.e.isChecked());
                    }
                });
            }
        });
        c849740XEz.LLLLJI(C1585350rFS.class, new C0XF0<C1585350rFS, C1585400rFX>() { // from class: X.0rFW
            @Override // X.C0XF0
            public final void LJ(RecyclerView.ViewHolder viewHolder) {
                C1585400rFX holder = (C1585400rFX) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1585350rFS c1585350rFS = holder.f;
                if (c1585350rFS != null && (!c1585350rFS.LJ)) {
                    c1585350rFS.LJ = true;
                    InterfaceC1585370rFU interfaceC1585370rFU = c1585350rFS.LJFF;
                    if (interfaceC1585370rFU != null) {
                        interfaceC1585370rFU.n8(c1585350rFS);
                    }
                }
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cd1, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1585400rFX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1585350rFS c1585350rFS) {
                final C1585400rFX holder = (C1585400rFX) viewHolder;
                final C1585350rFS item = c1585350rFS;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ManyAnimator.Controller controller = holder.g;
                if (controller != null && controller.LIZIZ()) {
                    controller.LIZ();
                }
                holder.g = null;
                holder.f = item;
                ImageLoader.LJFF(holder.a, item.LIZ.LJI);
                holder.b.setText(item.LIZ.LJFF);
                holder.d.setText(item.LIZ.LJIIIIZZ);
                holder.e.setChecked(item.LIZIZ);
                if (item.LIZLLL) {
                    holder.c.setVisibility(8);
                    holder.e.setVisibility(0);
                } else {
                    holder.c.setVisibility(0);
                    holder.e.setVisibility(8);
                }
                LiveAccessibilityHelper.LIZLLL(holder.itemView, new AccessibilityDelegateCompat() { // from class: X.0rFY
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        C1585380rFV c1585380rFV = item.LIZ;
                        String strRelease = c1585380rFV.LJFF;
                        if (strRelease == null) {
                            strRelease = "未知用户";
                        }
                        String str = c1585380rFV.LJIIIIZZ;
                        if (str != null && str.length() != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append((char) 65292);
                            sb.append(item.LIZ.LJIIIIZZ);
                            strRelease = StringBuilderCache.release(sb);
                        }
                        info.setContentDescription(strRelease);
                        info.setSelected(holder.e.isChecked());
                    }
                });
            }
        });
        this.c = c849740XEz;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setAdapter(c849740XEz);
            SSLinearLayoutManager sSLinearLayoutManager = new SSLinearLayoutManager(recyclerView.getContext());
            sSLinearLayoutManager.setOrientation(1);
            if (!new SSettingKey<Boolean>() { // from class: X.0Opt
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                sSLinearLayoutManager.setItemPrefetchEnabled(false);
            }
            recyclerView.setLayoutManager(sSLinearLayoutManager);
            recyclerView.setItemAnimator(null);
        }
    }

    @Override // X.InterfaceC1578860r4z
    public final void Ab(long j, C1578890r52 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1578860r4z
    public final void F1(long j, C1578880r51 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1578860r4z
    public final void Vf(InterfaceC1579180r5V channel, int i) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1585430rFa
    public final void se(C1585360rFT itemUser, boolean z) {
        Intrinsics.checkNotNullParameter(itemUser, "itemUser");
        if (z) {
            this.e.put(itemUser.LIZ.LJII, itemUser);
        } else {
            this.e.remove(itemUser.LIZ.LJII);
        }
    }

    @Override // X.InterfaceC1578860r4z
    public final void Vc(InterfaceC1579180r5V channel, C1579400r5r c1579400r5r) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(getRoomContext());
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.Sr0(this);
        }
        Iterator it = ((LinkedHashMap) this.e).entrySet().iterator();
        while (it.hasNext()) {
            ((C1585360rFT) ((Map.Entry) it.next()).getValue()).LIZIZ = false;
        }
        ((LinkedHashMap) this.e).clear();
        C849740XEz c849740XEz = this.c;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiTypeAdapter");
            c849740XEz = null;
        }
        c849740XEz.notifyDataSetChanged();
    }
}
