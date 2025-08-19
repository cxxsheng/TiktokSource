package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import X.AbstractC664820Pvh;
import X.C0C3A;
import X.C0C3F;
import X.C0C3I;
import X.C0C3W;
import X.C0C58;
import X.C0C7H;
import X.C0C8B;
import X.C0C8D;
import X.C0C8O;
import X.C0C8P;
import X.C0CAV;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C0Q32;
import X.C0Q38;
import X.C0Q39;
import X.C0Q4F;
import X.C0Q6W;
import X.C0Q7B;
import X.C1483580obJ;
import X.C1486600ogB;
import X.C1486630ogE;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C183P;
import X.C183Q;
import X.C294740Ba9;
import X.C294880BaN;
import X.C294960BaV;
import X.C307000Btv;
import X.C307960BvT;
import X.C307980BvV;
import X.C308860Bwv;
import X.C309430Bxq;
import X.C309840ByV;
import X.C311230C1u;
import X.C312030C4w;
import X.C312800C7v;
import X.C313420CAf;
import X.C313820CBt;
import X.C313830CBu;
import X.C315230CHe;
import X.C663070Pss;
import X.C664030PuQ;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C664810Pvg;
import X.C665260PwP;
import X.C665270PwQ;
import X.C666420PyH;
import X.C666530PyS;
import X.C666850Pyy;
import X.C667860Q1l;
import X.C667870Q1m;
import X.C667890Q1o;
import X.C667910Q1q;
import X.C667930Q1s;
import X.C667940Q1t;
import X.C667970Q1w;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668130Q2m;
import X.C668330Q3g;
import X.C668340Q3h;
import X.InterfaceC1162204Zt;
import X.InterfaceC1698806eF;
import X.InterfaceC292650BSi;
import X.InterfaceC294680Ba3;
import X.InterfaceC294910BaQ;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC314510CEk;
import X.InterfaceC667920Q1r;
import X.InterfaceC668180Q2r;
import X.InterfaceC668390Q3m;
import X.InterfaceC918970Zue;
import X.ViewTreeObserverOnGlobalLayoutListenerC307890BvM;
import X.ViewTreeObserverOnGlobalLayoutListenerC307900BvN;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.utils.ListDiffUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.IncreasePriceApplyDialog;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.MultiLinkPanelLifecycle;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SeatUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.utils.MessageProcessor;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.InteractPlayViewRefreshEvent;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class MultiLinkDynamicWidget extends C0C8D implements InterfaceC314510CEk, Observer<KVData> {
    public static final /* synthetic */ int K = 0;
    public final CompositeDisposable A;
    public String B;
    public final HashMap<String, Boolean> C;
    public final HashMap<String, Boolean> D;
    public final HashMap<String, Boolean> E;
    public Disposable F;
    public Function0<Unit> G;
    public final AObjectS153S0100000_15 H;
    public ViewTreeObserverOnGlobalLayoutListenerC307900BvN I;

    /* renamed from: J, reason: collision with root package name */
    public ViewTreeObserverOnGlobalLayoutListenerC307890BvM f5932J;
    public final ViewGroup a;
    public final Long b;
    public HashMap<String, C665270PwQ> c;
    public C668330Q3g d;
    public final LinkedHashMap<String, C667970Q1w> e;
    public final CompositeDisposable f;
    public final CompositeDisposable g;
    public MessageProcessor h;
    public C666850Pyy i;
    public final LinkedHashMap<String, InterfaceC668180Q2r> j;
    public int k;
    public final List<InterfaceC668390Q3m> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, LayoutConfigModel> f5933m;
    public final Map<Integer, List<Integer>> n;
    public C667870Q1m o;
    public boolean p;
    public IUserAttr q;
    public final C312030C4w r;
    public final C667890Q1o s;

    /* renamed from: t, reason: collision with root package name */
    public List<? extends AbstractC664820Pvh> f5934t;
    public List<? extends AbstractC664820Pvh> u;
    public List<? extends AbstractC664820Pvh> v;
    public int w;
    public boolean x;
    public List<? extends AbstractC664820Pvh> y;
    public List<? extends AbstractC664820Pvh> z;

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC314510CEk
    public final void updateViewInLiveBg(String type, JsonObject data, C0C3W updateCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
    }

    @Override // X.InterfaceC314510CEk
    public final void x5(InterfaceC668390Q3m interfaceC668390Q3m) {
    }

    @Override // X.InterfaceC314510CEk
    public final Object Hc() {
        return this.i;
    }

    @Override // X.InterfaceC314510CEk
    public final Map<Integer, List<Integer>> Re() {
        return this.n;
    }

    @Override // X.InterfaceC314510CEk
    public final boolean isDynamicAnimating() {
        return this.p;
    }

    @Override // X.InterfaceC314510CEk
    public final Map<String, LayoutConfigModel> pf() {
        return this.f5933m;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0865 A[PHI: r5
      0x0865: PHI (r5v10 long) = (r5v9 long), (r5v11 long), (r5v11 long) binds: [B:375:0x0862, B:364:0x0836, B:366:0x0840] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v94, types: [T, kotlin.jvm.internal.ALambdaS144S1200000_15] */
    @Override // X.InterfaceC314510CEk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIIL(X.C668030Q2c r20, X.C0C3W r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 2942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget.LLIIIL(X.0Q2c, X.0C3W, boolean):void");
    }

    @Override // X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    public final IRoom getRoom() {
        IRoom iRoomSafeRoom;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter)) == null) {
            return DataCenterMiddlewareExKt.getEMPTY_IROOM();
        }
        return iRoomSafeRoom;
    }

    @Override // X.InterfaceC314510CEk
    public final InterfaceC668390Q3m i9() {
        C668330Q3g c668330Q3g = this.d;
        if (c668330Q3g != null) {
            return c668330Q3g.LJ;
        }
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final int N0() {
        C667990Q1y.h.getClass();
        C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
        if (c667990Q1yLIZ != null) {
            return c667990Q1yLIZ.f;
        }
        return 0;
    }

    @Override // X.InterfaceC314510CEk
    public final JsonObject X5() {
        C667970Q1w c667970Q1w = this.e.get("adventure");
        if (c667970Q1w != null) {
            return c667970Q1w.LIZLLL();
        }
        return null;
    }

    public final JsonObject Ch() {
        C0C3F videoTalkService;
        C0C3I audioTalkService;
        if (getRoom().isLiveTypeAudio()) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService == null || (audioTalkService = iInteractService.getAudioTalkService()) == null) {
                return null;
            }
            return audioTalkService.getLinkmicAreaFrameInfo();
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 == null || (videoTalkService = iInteractService2.getVideoTalkService()) == null) {
            return null;
        }
        return videoTalkService.getLinkmicAreaFrameInfo();
    }

    public final void Nh() {
        JsonArray jsonArray = new JsonArray();
        boolean z = false;
        for (Map.Entry<String, Boolean> entry : this.D.entrySet()) {
            String key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            if (!Intrinsics.areEqual(this.E.get(key), Boolean.valueOf(zBooleanValue))) {
                this.E.put(key, Boolean.valueOf(zBooleanValue));
                z = true;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("linkmic_id_str", key);
            jsonObject.addProperty("is_speaking", Boolean.valueOf(zBooleanValue));
            jsonArray.add(jsonObject);
        }
        if (z) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("sei_infos", jsonArray);
            X3("seat", jsonObject2, "seat_frequent", false);
            this.E.clear();
            this.E.putAll(this.D);
        }
    }

    public final void Fh() {
        BaseMultiLinkWindowManager baseMultiLinkWindowManager;
        WindowListHelper windowListHelper;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        Disposable disposableSubscribe;
        this.g.clear();
        C0CAV c0cavLJI = C309840ByV.LJI();
        if ((c0cavLJI instanceof BaseMultiLinkWindowManager) && (baseMultiLinkWindowManager = (BaseMultiLinkWindowManager) c0cavLJI) != null && (windowListHelper = baseMultiLinkWindowManager.q) != null && (behaviorSubject = windowListHelper.LJ) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 247), 103))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        C667860Q1l c667860Q1l = C667860Q1l.LIZ;
        if (c667860Q1l.getValue().longValue() > 0) {
            Disposable disposable = this.F;
            if (disposable != null) {
                disposable.dispose();
            }
            Long value = c667860Q1l.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Disposable disposableSubscribe2 = Observable.interval(0L, value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 251), 103));
            RxUtilKt.LIZIZ(disposableSubscribe2, this.g);
            this.F = disposableSubscribe2;
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws JSONException {
        IUserAttr userUserAttr;
        Observable<? extends IBaseUser> observableObserveCurrentUser;
        Observable<? extends IBaseUser> observableObserveOn;
        Disposable disposableSubscribe;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
        }
        super.onCreate();
        C1633706Lc.LIZJ(this);
        C0Q38.LIZ();
        Pair pairLIZ = C183P.LIZ(MultiLinkDynamicWidget$initDataContext$pair$1.INSTANCE);
        C667990Q1y c667990Q1y = (C667990Q1y) pairLIZ.getFirst();
        if (C0Q6W.LJJZZIII()) {
            c667990Q1y.al1().setValue(this);
        }
        c667990Q1y.bl1().LIZLLL(Boolean.FALSE);
        c667990Q1y.Zk1().LIZLLL(this);
        if (C668130Q2m.LIZ.getValue().booleanValue()) {
            C183Q.LIZ("MultiLinkDynamicContext", c667990Q1y);
        } else {
            C183Q.LIZ(C0Q32.class, c667990Q1y);
        }
        this.f.add((Disposable) pairLIZ.getSecond());
        Context context = this.context;
        if (context != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            this.d = new C668330Q3g(context, this.a, dataCenter);
            C668330Q3g c668330Q3g = this.d;
            if (c668330Q3g != null) {
                c668330Q3g.LJI(this.b);
            }
        }
        ALogger.e("MultiLinkDynamicWidgetNew", "MultiLinkDynamicWidget， call onCreate");
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_multi_link_dynamic_frame_info_change", this, true);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_multi_link_dynamic_layout_info_change", this, true);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observeForever("data_multi_lick_dynamic_event_change", this, true);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observeForever("data_multi_lick_dynamic_widget_start", this, true);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observeForever("data_multi_link_dynamic_guest_list_change", this, true);
        }
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null) {
            dataCenter7.observeForever("data_multi_link_data_merge_center_init", this, true);
        }
        DataCenter dataCenter8 = this.dataCenter;
        if (dataCenter8 != null) {
            dataCenter8.observeForever("data_multi_link_window_list_helper_init", this, true);
        }
        C307000Btv.LIZ();
        MessageProcessor messageProcessor = new MessageProcessor(this.dataCenter);
        this.h = messageProcessor;
        messageProcessor.LIZIZ();
        MiddlewareLiveLogger.inst().addSendLogFilter(C308860Bwv.class, C308860Bwv.a);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1483580obJ.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS102S0100000_15(this, 102));
        C0CAV c0cavLJ = C309840ByV.LJ();
        if (c0cavLJ != null || (c0cavLJ = C309840ByV.LJFF()) != null) {
            c0cavLJ.i();
        }
        C0C7H.LJIIJ().LJI(this.r);
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser != null) {
            userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr();
        } else {
            userUserAttr = null;
        }
        this.q = userUserAttr;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("user_attr", GsonProtectorUtils.toJson(GsonHelper.get(), this.q));
        X3("root", jsonObject, "current_user_attr_changed", false);
        IMiddlewareUserCenter iMiddlewareUserCenterUser2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser2 != null && (observableObserveCurrentUser = iMiddlewareUserCenterUser2.observeCurrentUser()) != null && (observableObserveOn = observableObserveCurrentUser.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 250), 103))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        DataCenter dataCenter9 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter9, "dataCenter");
        this.o = new C667870Q1m(context2, dataCenter9, this);
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() throws JSONException {
        C0CAV c0cavLJJIJIIJI;
        C0CAV c0cavLJJIJIIJI2;
        C0Q7B themeManager;
        int i;
        ALogger.i("MultiLinkDynamicWidgetNew", "onDestroy");
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        MessageProcessor messageProcessor = this.h;
        if (messageProcessor != null) {
            messageProcessor.LIZJ();
        }
        for (C667970Q1w c667970Q1w : this.e.values()) {
            Intrinsics.checkNotNullExpressionValue(c667970Q1w, "next(...)");
            c667970Q1w.LJIIIZ("root_widget_destory");
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver("data_multi_link_dynamic_frame_info_change", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver("data_multi_link_dynamic_layout_info_change", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver("data_multi_lick_dynamic_event_change", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.removeObserver("data_multi_lick_dynamic_widget_start", this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.removeObserver("data_multi_link_dynamic_guest_list_change", this);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.removeObserver("data_multi_link_data_merge_center_init", this);
        }
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null) {
            dataCenter7.removeObserver("data_multi_link_window_list_helper_init", this);
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        RecyclerView micSeatRecyclerView = null;
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(C309430Bxq.LJJI())) != null) {
            AObjectS153S0100000_15 aObjectS153S0100000_15 = this.H;
            IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
            if (iRoomLIZLLL != null && iRoomLIZLLL.isLiveTypeAudio()) {
                i = 2;
            } else {
                i = 3;
            }
            themeManager.LJFF(aObjectS153S0100000_15, i);
        }
        this.e.clear();
        ((ArrayList) this.l).clear();
        C668330Q3g c668330Q3g = this.d;
        if (c668330Q3g != null) {
            c668330Q3g.LJII();
        }
        this.f.dispose();
        this.A.clear();
        this.g.clear();
        C307000Btv.LIZIZ();
        MiddlewareLiveLogger.inst().removeSendLogFilter(C308860Bwv.class);
        if (isAnchor()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null && (c0cavLJJIJIIJI2 = interfaceC309910BycLIZ.LJJIJIIJI()) != null) {
                micSeatRecyclerView = c0cavLJJIJIIJI2.getMicSeatRecyclerView();
            }
        } else {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null && (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) != null) {
                micSeatRecyclerView = c0cavLJJIJIIJI.getMicSeatRecyclerView();
            }
        }
        Jg(micSeatRecyclerView);
        Kg(micSeatRecyclerView);
        C0C7H.LJIIJ().LJIIIZ(this.r);
        C0C7H.LJIIJ().LJIIIZ(this.s);
        C667870Q1m c667870Q1m = this.o;
        if (c667870Q1m != null) {
            c667870Q1m.LIZLLL();
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void setDynamicAnimatorListener(Function0<Unit> function0) {
        this.G = function0;
    }

    @Override // X.InterfaceC314510CEk
    public final Object Be(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        HashMap<String, C665270PwQ> map = this.c;
        if (map != null) {
            return map.get(userId);
        }
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final void i2(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.j.remove(bizId);
    }

    public static int Bh(int i) {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && (numLJI.intValue() == 57 || numLJI.intValue() == 58)) {
            return (i / 2) + 1;
        }
        return i;
    }

    public static void th(JsonObject jsonObject) {
        int iOrdinal;
        JsonElement jsonElement = jsonObject.get("life_cycle");
        if (jsonElement != null) {
            iOrdinal = jsonElement.getAsInt();
        } else {
            iOrdinal = MultiLinkPanelLifecycle.HIDE.ordinal();
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.nC(iOrdinal);
        }
    }

    public final void Jg(RecyclerView recyclerView) {
        ViewTreeObserver viewTreeObserver;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.I);
        }
        this.I = null;
    }

    public final void Jh(List<? extends AbstractC664820Pvh> list) {
        if (!ListDiffUtils.LIZ(this.y, list)) {
            this.y = list;
            te(new C664430Pv4("fanticket", null, list, null, null, null, 118));
        }
    }

    public final void Kg(RecyclerView recyclerView) {
        ViewTreeObserver viewTreeObserver;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.f5932J);
        }
        this.f5932J = null;
    }

    public final void Lh(List<? extends AbstractC664820Pvh> list) {
        if (!ListDiffUtils.LIZIZ(this.z, list)) {
            this.dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", new C664430Pv4("avatar_event", null, list, null, null, null, 118));
            this.z = list;
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void Na(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null && ((ArrayList) this.l).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.l).remove(interfaceC668390Q3m);
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void h4(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (!((ArrayList) this.l).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.l).add(interfaceC668390Q3m);
        }
    }

    @Override // X.InterfaceC314510CEk
    public final boolean n5(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        C667970Q1w c667970Q1w = this.e.get(bizId);
        if (c667970Q1w != null) {
            return c667970Q1w.LIZ();
        }
        return false;
    }

    public static void uh(JsonObject jsonObject) {
        long asLong = jsonObject.get("match_room_id").getAsLong();
        String asString = jsonObject.get("request_id").getAsString();
        String asString2 = jsonObject.get("match_type").getAsString();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.fastMatchJump(asLong, asString, asString2);
        }
    }

    public final void Ih(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeBizController, bidId: ");
        sb.append(str);
        ALogger.i("MultiLinkDynamicWidgetNew", StringBuilderCache.release(sb));
        C667970Q1w c667970Q1wRemove = this.e.remove(str);
        if (c667970Q1wRemove != null) {
            c667970Q1wRemove.LJIIIZ("jsb");
        }
    }

    public final void zh(JsonObject jsonObject) {
        Map<String, LayoutConfigModel> mapLJI = C667940Q1t.LJI(jsonObject);
        ((LinkedHashMap) this.f5933m).clear();
        this.f5933m.putAll(mapLJI);
        C666420PyH c666420PyH = C666420PyH.LIZIZ;
        C667930Q1s c667930Q1s = new C667930Q1s();
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJLLL(c666420PyH, c667930Q1s);
        }
        RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Q1o] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0C4w] */
    public MultiLinkDynamicWidget(ViewGroup mLinkRootView) {
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        this.a = mLinkRootView;
        this.b = null;
        this.e = new LinkedHashMap<>();
        this.f = new CompositeDisposable();
        this.g = new CompositeDisposable();
        this.j = new LinkedHashMap<>();
        this.l = new ArrayList();
        this.f5933m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.r = new InterfaceC1698806eF() { // from class: X.0C4w
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null) {
                    MultiLinkDynamicWidget multiLinkDynamicWidget = this.a;
                    int iIntValue = num.intValue();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("apply_state", Integer.valueOf(iIntValue));
                    multiLinkDynamicWidget.X3("apply_waiting_dialog", jsonObject, "apply_state", false);
                }
            }
        };
        this.s = new InterfaceC1698806eF() { // from class: X.0Q1o
            /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
            @Override // X.InterfaceC1698806eF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    com.google.gson.JsonObject r4 = new com.google.gson.JsonObject
                    r4.<init>()
                    r3 = 0
                    r2 = 2
                    if (r6 == 0) goto L33
                    int r1 = r6.intValue()
                    r0 = 1
                    if (r1 == r0) goto L19
                    int r0 = r6.intValue()
                    if (r0 != r2) goto L33
                    r2 = 4
                L19:
                    java.lang.String r1 = "linkmic_audience_status"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                    r4.addProperty(r1, r0)
                    java.lang.String r1 = "is_audience"
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r4.addProperty(r1, r0)
                    com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget r2 = r5.a
                    java.lang.String r1 = "root"
                    java.lang.String r0 = "self_apply_type"
                    r2.X3(r1, r4, r0, r3)
                    return
                L33:
                    r2 = 0
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C667890Q1o.onChanged(java.lang.Object):void");
            }
        };
        this.A = new CompositeDisposable();
        this.B = "";
        this.C = new HashMap<>();
        this.D = new HashMap<>();
        this.E = new HashMap<>();
        this.H = new AObjectS153S0100000_15(this, 38);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void xh(com.google.gson.JsonObject r6) {
        /*
            java.lang.String r0 = "sort_mode"
            com.google.gson.JsonElement r0 = r6.get(r0)
            int r1 = r0.getAsInt()
            java.lang.String r0 = "current_user_offset"
            com.google.gson.JsonElement r0 = r6.get(r0)
            long r2 = r0.getAsLong()
            java.lang.String r0 = "current_user_paid_amount"
            com.google.gson.JsonElement r0 = r6.get(r0)
            long r4 = r0.getAsLong()
            r6 = 41
            if (r1 == r6) goto L58
            r0 = 42
            if (r1 == r0) goto L4b
            r0 = 71
            if (r1 == r0) goto L58
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE
            r0 = 40
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
        L38:
            java.lang.String r0 = "GuestApplyViewModel"
            X.0sLS r1 = X.C183P.LJFF(r0)
            boolean r0 = r1 instanceof X.C294740Ba9
            if (r0 == 0) goto L4a
            X.0Ba9 r1 = (X.C294740Ba9) r1
            if (r1 == 0) goto L4a
            r1.v = r2
            r1.w = r4
        L4a:
            return
        L4b:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            goto L38
        L58:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r1 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget.xh(com.google.gson.JsonObject):void");
    }

    public final void Ah(JsonObject jsonObject) {
        Map<Integer, List<Integer>> mapLJIIIIZZ = C667940Q1t.LJIIIIZZ(jsonObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dynamicUpdateUIFeature, current ui_layout: ");
        sb.append(C309430Bxq.LJI());
        sb.append(" offset_config: ");
        sb.append(mapLJIIIIZZ.get(C309430Bxq.LJI()));
        ALogger.d("MultiLinkDynamicWidgetNew", StringBuilderCache.release(sb));
        ((LinkedHashMap) this.n).clear();
        this.n.putAll(mapLJIIIIZZ);
        C666420PyH c666420PyH = C666420PyH.LIZIZ;
        C667930Q1s c667930Q1s = new C667930Q1s();
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJLLL(c666420PyH, c667930Q1s);
        }
        RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
    }

    public final void Eh(C666850Pyy c666850Pyy) {
        C307980BvV c307980BvV;
        if (c666850Pyy.LIZIZ == SeatUpdateType.UPDATE_BY_UID) {
            List<C665270PwQ> list = c666850Pyy.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C665260PwP) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            List<C665270PwQ> list2 = c666850Pyy.LIZJ;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof C664810Pvg) {
                    arrayList2.add(obj2);
                }
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            if (!mutableList.isEmpty()) {
                C666850Pyy c666850Pyy2 = new C666850Pyy(c666850Pyy.LIZ, c666850Pyy.LIZIZ, mutableList);
                this.i = c666850Pyy2;
                C307980BvV c307980BvV2 = C311230C1u.LIZ;
                if (c307980BvV2 != null) {
                    c307980BvV2.LJLLL(C666530PyS.LIZIZ, c666850Pyy2);
                }
            }
            if ((!mutableList2.isEmpty()) && (c307980BvV = C311230C1u.LIZ) != null) {
                c307980BvV.LJLLL(C666530PyS.LIZIZ, new C666850Pyy(c666850Pyy.LIZ, c666850Pyy.LIZIZ, mutableList2));
            }
        }
    }

    public final boolean Ig(List<? extends AbstractC664820Pvh> list) {
        String idString;
        boolean z = false;
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            if (abstractC664820Pvh instanceof C664550PvG) {
                C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
                IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                if (user == null || (idString = user.getIdString()) == null) {
                    idString = "";
                }
                if (idString.length() > 0) {
                    C315230CHe c315230CHe = C0C3A.LIZ;
                    boolean zLIZ = C0C3A.LIZ(c664550PvG.LJIIJ, null);
                    if (!Intrinsics.areEqual(this.C.get(idString), Boolean.valueOf(zLIZ))) {
                        this.C.put(idString, Boolean.valueOf(zLIZ));
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final void onEvent(C1483580obJ c1483580obJ) {
        int i;
        if (C309430Bxq.LJIL()) {
            boolean z = c1483580obJ.LIZIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.gqv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (z) {
                    i = -C1621630sBy.LIZJ(90.0f);
                } else {
                    i = 0;
                }
                ObjectAnimator duration = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", i).setDuration(300L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                duration.start();
            }
            C668330Q3g c668330Q3g = this.d;
            if (c668330Q3g != null) {
                c668330Q3g.LJIIL(c1483580obJ.LIZIZ);
            }
        }
    }

    public final void vh(JsonObject jsonObject) {
        int iOrdinal;
        String asString;
        DataCenter dataCenter;
        boolean z;
        JsonElement jsonElement = jsonObject.get("life_cycle");
        if (jsonElement != null) {
            iOrdinal = jsonElement.getAsInt();
        } else {
            iOrdinal = MultiLinkPanelLifecycle.HIDE.ordinal();
        }
        JsonElement jsonElement2 = jsonObject.get("panel_name");
        if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
            asString = "";
        }
        if (Intrinsics.areEqual(asString, "interaction_panel") && (dataCenter = this.dataCenter) != null) {
            if (iOrdinal == MultiLinkPanelLifecycle.SHOW.ordinal()) {
                z = true;
            } else {
                z = false;
            }
            dataCenter.lambda$put$1("data_multi_link_interaction_dialog_show", Boolean.valueOf(z));
        }
    }

    public final void wh(JsonObject jsonObject) {
        String asString;
        Boolean bool;
        Boolean bool2;
        JsonElement jsonElement = jsonObject.get("request_page");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "link_setting_click";
        }
        if (getRoom().isLiveTypeAudio()) {
            InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ != null) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                IRoom room = getRoom();
                isAnchor();
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null && (bool2 = (Boolean) dataCenter2.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
                    bool2.booleanValue();
                }
                interfaceC292650BSiLIZ.iG0(context, dataCenter, room, asString, this);
                return;
            }
            return;
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ2 = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ2 == null) {
            return;
        }
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        IRoom room2 = getRoom();
        isAnchor();
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && (bool = (Boolean) dataCenter4.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            bool.booleanValue();
        }
        interfaceC292650BSiLIZ2.h41(context2, dataCenter3, room2, false, this);
    }

    public final RecyclerView Dh(boolean z) {
        C0CAV c0cavLJJIJIIJI;
        C0CAV c0cavLJJIJIIJI2;
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ;
        C0CAV c0cavCommonWindowManager;
        InterfaceC309820ByT interfaceC309820ByTLIZ;
        C0CAV c0cavCommonWindowManager2;
        if (z) {
            if (isAnchor()) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ2 = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ2 != null && interfaceC309820ByTLIZ2.isNewWidget() && (interfaceC309820ByTLIZ = C313830CBu.LIZ()) != null && (c0cavCommonWindowManager2 = interfaceC309820ByTLIZ.commonWindowManager()) != null) {
                    return c0cavCommonWindowManager2.getMicSeatRecyclerView();
                }
                return null;
            }
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ2 != null && iVoiceChatGuestServiceLIZ2.isNewWidget() && (iVoiceChatGuestServiceLIZ = C313820CBt.LIZ()) != null && (c0cavCommonWindowManager = iVoiceChatGuestServiceLIZ.commonWindowManager()) != null) {
                return c0cavCommonWindowManager.getMicSeatRecyclerView();
            }
            return null;
        }
        if (isAnchor()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null && (c0cavLJJIJIIJI2 = interfaceC309910BycLIZ.LJJIJIIJI()) != null) {
                return c0cavLJJIJIIJI2.getMicSeatRecyclerView();
            }
            return null;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) != null) {
            return c0cavLJJIJIIJI.getMicSeatRecyclerView();
        }
        return null;
    }

    public final void Hh(C666850Pyy c666850Pyy) {
        List<C665270PwQ> list;
        C0CHZ c0chzLIZIZ;
        BehaviorSubject<List<C0CI6>> behaviorSubject;
        Disposable disposableSubscribe;
        if (c666850Pyy.LIZIZ == SeatUpdateType.UPDATE_BY_UID && (list = c666850Pyy.LIZJ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C664810Pvg) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C665270PwQ c665270PwQ = (C665270PwQ) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("记录随机数据");
                sb.append(c665270PwQ.LIZJ());
                sb.append("---");
                sb.append(c665270PwQ);
                ALogger.w("MultiLinkDynamicWidgetNew", StringBuilderCache.release(sb));
                if (this.c == null) {
                    this.c = new HashMap<>();
                    if (C0C8O.e != null && (c0chzLIZIZ = C0C8P.LIZIZ()) != null && (behaviorSubject = c0chzLIZIZ.LJI) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 288), 103))) != null) {
                        this.f.add(disposableSubscribe);
                    }
                }
                HashMap<String, C665270PwQ> map = this.c;
                if (map != null) {
                    map.put(c665270PwQ.LIZJ(), c665270PwQ);
                }
            }
        }
    }

    public final void Kh(List<? extends AbstractC664820Pvh> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            String idString = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Object c663070Pss = (AbstractC664820Pvh) next;
            if (c663070Pss instanceof C664550PvG) {
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                C664550PvG c664550PvG = (C664550PvG) c663070Pss;
                IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
                Map.Entry<Long, ? extends IRoomLinkerContentBridge> entryLJIIJJI = c0c58LJIIL.LJIIJJI(idString);
                if (entryLJIIJJI != null) {
                    c664550PvG.LJIIJ.LIZ.setOtherRoomInfo(entryLJIIJJI);
                }
                z = true;
            } else {
                c663070Pss = new C663070Pss(i, null, null, false, false, false, false, false, false, 1022);
            }
            arrayList.add(c663070Pss);
            i = i2;
        }
        boolean zIg = Ig(arrayList);
        if (ListDiffUtils.LIZLLL(this.f5934t, arrayList) && !zIg) {
            ALogger.d("BaseMultiLinkWindowManager", "windowListObservable change same guest list return");
        } else {
            this.f5934t = arrayList;
            if (!C667910Q1q.LIZ.getValue().booleanValue() || z) {
                C0Q4F.LIZLLL("MultiLinkDynamicWidget", "update EventType_Guest_List");
                te(new C664430Pv4("guest_list", null, list, null, null, null, 118));
            }
        }
        boolean zIg2 = Ig(list);
        if (ListDiffUtils.LIZLLL(this.u, list) && !zIg2) {
            ALogger.d("BaseMultiLinkWindowManager", "windowListObservable change same seat list return");
            return;
        }
        this.u = list;
        if (C668340Q3h.LIZ(null, 3)) {
            return;
        }
        C0Q4F.LIZLLL("MultiLinkDynamicWidget", "update EventType_Seat");
        te(new C664430Pv4("seat", null, list, null, null, null, 118));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Lg(JsonObject jsonObject) {
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext;
        InterfaceC294910BaQ widget;
        int asInt = jsonObject.get("waiting_list_type").getAsInt();
        int i = 0;
        if (LinkPanelUtilKt.LJJ(getRoom()) && (interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext()) != null && (widget = interfaceC294680Ba3PaidLinkMicContext.getWidget()) != null && widget.He()) {
            i = 1;
        } else if (LinkPanelUtilKt.LJIL()) {
            i = 3;
        }
        if (C0C7H.LJIIJ().LJIILJJIL()) {
            Context context = this.context;
            if (context != null) {
                C294880BaN c294880BaN = IncreasePriceApplyDialog.Companion;
                C294740Ba9 c294740Ba9 = (C294740Ba9) C183P.LJFF("GuestApplyViewModel");
                c294880BaN.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C294880BaN.LIZ(context, i, c294740Ba9, asInt));
            }
            ALogger.i("MultiLinkDynamicWidgetNew", "audience clicks the increase price button");
        } else if (C0C7H.LJIIJ().LJIIJJI()) {
            ToastUtil.centerToast(R.string.__res_0x7f119022);
        }
        T t2 = C0C7H.LJIIJ().LIZIZ;
        Intrinsics.checkNotNullExpressionValue(t2, "getData(...)");
        C294960BaV.LIZ(((Number) t2).intValue(), i);
    }

    public final void Mh(List<? extends AbstractC664820Pvh> list) {
        String value;
        boolean zBooleanValue;
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue2;
        int iIntValue3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl12;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = "";
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        int i = 0;
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtKl12 = interactiveSongContextLIZIZ2.kl1()) != null) {
            zBooleanValue = interfaceC1162204ZtKl12.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        List<? extends AbstractC664820Pvh> list2 = this.v;
        int i2 = this.w;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (!ListDiffUtils.LIZJ(i2, iIntValue, list2, list) || !Intrinsics.areEqual(this.B, value) || this.x != zBooleanValue) {
            this.v = list;
            this.B = value;
            Integer numLJI2 = C309430Bxq.LJI();
            if (numLJI2 != null) {
                iIntValue2 = numLJI2.intValue();
            } else {
                iIntValue2 = 0;
            }
            this.w = iIntValue2;
            InteractiveSongContext interactiveSongContextLIZIZ3 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ3 != null && (interfaceC1162204ZtKl1 = interactiveSongContextLIZIZ3.kl1()) != null) {
                zBooleanValue2 = interfaceC1162204ZtKl1.getValue().booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            this.x = zBooleanValue2;
            Integer numLJI3 = C309430Bxq.LJI();
            if (numLJI3 != null) {
                iIntValue3 = numLJI3.intValue();
            } else {
                iIntValue3 = 0;
            }
            te(new C664430Pv4("order_sing_visual", new C664440Pv5(i, iIntValue3, null, 61), list, null, null, null, 116));
        }
    }

    public final void te(C664430Pv4 c664430Pv4) {
        long jLJFF;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ;
        C664030PuQ c664030PuQ;
        JsonObject jsonObjectLIZ = c664430Pv4.LIZ();
        if (jsonObjectLIZ == null) {
            return;
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("data", jsonObjectLIZ);
            jsonObject.addProperty("type", c664430Pv4.LIZ);
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
                jLJFF = multiSceneEnterRoomStatisticsUtilsLIZ2.LJFF();
            } else {
                jLJFF = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("发送uiLayout给Lynx 耗时 use: ");
            sb.append(System.currentTimeMillis() - jLJFF);
            ALogger.e("livesdk_audience_loading_detail", StringBuilderCache.release(sb));
            String str = c664430Pv4.LIZ;
            if (Intrinsics.areEqual(str, "layout_info")) {
                MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ3 = C307960BvT.LIZ();
                if (multiSceneEnterRoomStatisticsUtilsLIZ3 != null) {
                    IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ3, "native_ready_send_layout_info", 0L, 2, null);
                }
                InterfaceC667920Q1r interfaceC667920Q1rLIZLLL = C309840ByV.LIZLLL();
                if ((interfaceC667920Q1rLIZLLL instanceof C664030PuQ) && (c664030PuQ = (C664030PuQ) interfaceC667920Q1rLIZLLL) != null) {
                    c664030PuQ.LJ = System.currentTimeMillis();
                }
            } else if (Intrinsics.areEqual(str, "guest_list") && (multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ()) != null) {
                IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "native_ready_send_guest_list", 0L, 2, null);
            }
            C668330Q3g c668330Q3g = this.d;
            if (c668330Q3g != null) {
                c668330Q3g.LJIILIIL(jsonObject, false);
            }
            Iterator it = ((ArrayList) this.l).iterator();
            while (it.hasNext()) {
                ((InterfaceC668390Q3m) it.next()).sendJsEvent("onLinkmicStatusChange", jsonObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.mul17", "udyecha", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05ec  */
    @Override // X.InterfaceC314510CEk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject LJLZ(X.C668090Q2i r13) {
        /*
            Method dump skipped, instructions count: 1790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget.LJLZ(X.0Q2i):com.google.gson.JsonObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01fb  */
    /* JADX WARN: Type inference failed for: r2v107, types: [X.0BvN] */
    /* JADX WARN: Type inference failed for: r2v77, types: [X.0BvM] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1115
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget.onChanged(java.lang.Object):void");
    }

    public static void Qh(MultiLinkDynamicWidget multiLinkDynamicWidget, C0Q39 c0q39) {
        multiLinkDynamicWidget.getClass();
        c0q39.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
    }

    public final void Oh(C0C3W c0c3w, JsonObject jsonObject) {
        ((C0Q39) c0c3w).LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", jsonObject);
    }

    @Override // X.InterfaceC314510CEk
    public final void Z0(String bizId, InterfaceC668180Q2r callback) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.j.put(bizId, callback);
    }

    @Override // X.InterfaceC314510CEk
    public final void X3(String bizId, JsonObject jsonObject, String eventType, boolean z) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJSEvent, bidId: ");
        sb.append(bizId);
        sb.append(", eventName: ");
        sb.append(eventType);
        sb.append(", content: ");
        sb.append(jsonObject);
        ALogger.i("MultiLinkDynamicWidgetNew", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(bizId, "root") && this.e.get(bizId) == null && !Intrinsics.areEqual(eventType, "playmode_action") && !Intrinsics.areEqual(eventType, "playmode_api_start") && !Intrinsics.areEqual(eventType, "playmode_request_api_end") && !Intrinsics.areEqual(eventType, "playmode_manage_result") && !Intrinsics.areEqual(eventType, "schema_event") && !Intrinsics.areEqual(eventType, "subtitle") && !Intrinsics.areEqual(eventType, "seat_frequent") && !Intrinsics.areEqual(eventType, "position_item_list") && !Intrinsics.areEqual(eventType, "apply_state") && !Intrinsics.areEqual(eventType, "dismiss_interact_emoji_panel") && !Intrinsics.areEqual(eventType, "avatar_event")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendJSEvent, bidId: ");
            sb2.append(bizId);
            sb2.append(", biz not exist return");
            ALogger.i("MultiLinkDynamicWidgetNew", StringBuilderCache.release(sb2));
            if (Intrinsics.areEqual(bizId, "adventure") && Intrinsics.areEqual(eventType, "schema_event")) {
                ToastUtil.centerToast(R.string.__res_0x7f11ab29);
                return;
            }
            return;
        }
        if (jsonObject != null) {
            jsonObject.addProperty("biz_id", bizId);
        }
        te(new C664430Pv4(eventType, null, null, null, jsonObject, null, 94));
    }

    @Override // X.InterfaceC314510CEk
    public final C1486630ogE v6(Context context, Uri uri, CommonLifecycle commonLifecycle, long j, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(commonLifecycle, "commonLifecycle");
        return C1486600ogB.LIZ(context, uri, commonLifecycle, j, dataCenter);
    }
}
