package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import X.AbstractC664820Pvh;
import X.C0C3A;
import X.C0C3W;
import X.C0C58;
import X.C0C5I;
import X.C0C6S;
import X.C0CI3;
import X.C0CI6;
import X.C0CID;
import X.C0Q2G;
import X.C0Q2J;
import X.C0Q32;
import X.C0Q35;
import X.C0Q36;
import X.C0Q37;
import X.C0Q39;
import X.C0Q4C;
import X.C0Q5V;
import X.C0Q6W;
import X.C0Q8A;
import X.C1486600ogB;
import X.C1486630ogE;
import X.C183P;
import X.C183Q;
import X.C308860Bwv;
import X.C315230CHe;
import X.C409870FvS;
import X.C663070Pss;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C667860Q1l;
import X.C667910Q1q;
import X.C667940Q1t;
import X.C667980Q1x;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668030Q2c;
import X.C668090Q2i;
import X.C668130Q2m;
import X.C668340Q3h;
import X.C669330Q7c;
import X.InterfaceC1162204Zt;
import X.InterfaceC668160Q2p;
import X.InterfaceC668180Q2r;
import X.InterfaceC668390Q3m;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.utils.ListDiffUtils;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.AudioChatStageUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.StageItemId;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.livesdk.chatroom.event.InteractPlayViewRefreshEvent;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class MultiLinkFeedDynamicWidget implements C0Q8A, Observer<KVData> {
    public boolean A;
    public final CompositeDisposable B;
    public final HashMap<String, Boolean> C;
    public final HashMap<String, Boolean> D;
    public Disposable E;
    public final CompositeDisposable F;
    public String G;
    public Integer H;
    public final ViewGroup a;
    public final Context b;
    public final DataCenter c;
    public final C0Q2G d;
    public final InterfaceC668160Q2p e;
    public final int f;
    public final C669330Q7c g;
    public final String h;
    public FeedViewWindowListHelper i;
    public IMultiScenePreviewStatistics j;
    public MultiLinkFeedHybridCardManager k;
    public final LinkedHashMap<String, C667980Q1x> l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f5935m;
    public final LinkedHashMap<String, InterfaceC668180Q2r> n;
    public IRoom o;
    public final List<InterfaceC668390Q3m> p;
    public boolean q;
    public final Map<String, LayoutConfigModel> r;
    public final Map<Integer, List<Integer>> s;

    /* renamed from: t, reason: collision with root package name */
    public List<? extends AbstractC664820Pvh> f5936t;
    public List<? extends AbstractC664820Pvh> u;
    public List<? extends AbstractC664820Pvh> v;
    public int w;
    public List<? extends AbstractC664820Pvh> x;
    public final HashMap<String, Boolean> y;
    public int z;

    @Override // X.InterfaceC314510CEk
    public final Object Be(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final Object Hc() {
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final JsonObject X5() {
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final InterfaceC668390Q3m i9() {
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final boolean isDynamicAnimating() {
        return false;
    }

    @Override // X.InterfaceC314510CEk
    public final boolean n5(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        return false;
    }

    @Override // X.C0Q8A
    public final void onPause() {
        this.A = true;
    }

    @Override // X.InterfaceC314510CEk
    public final void setDynamicAnimatorListener(Function0<Unit> function0) {
    }

    @Override // X.InterfaceC314510CEk
    public final Map<Integer, List<Integer>> Re() {
        return this.s;
    }

    @Override // X.InterfaceC314510CEk
    public final Map<String, LayoutConfigModel> pf() {
        return this.r;
    }

    @Override // X.C0Q8A
    public final void onResume() {
        if (this.A) {
            LJIIIIZZ();
            this.A = false;
        }
    }

    @Override // X.C0Q8A
    public final void pe() {
        InterfaceC668390Q3m interfaceC668390Q3m;
        MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.k;
        if (multiLinkFeedHybridCardManager != null) {
            interfaceC668390Q3m = multiLinkFeedHybridCardManager.LJII;
        } else {
            interfaceC668390Q3m = null;
        }
        x5(interfaceC668390Q3m);
    }

    @Override // X.C0Q8A
    public final void LIZIZ() {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        FeedViewWindowListHelper feedViewWindowListHelper = this.i;
        if (feedViewWindowListHelper != null && (behaviorSubject = feedViewWindowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            LJFF(value);
            LJI(value);
            LJ(value);
        }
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

    public final void LJIIIIZZ() {
        Observable<Long> observableTimer = Observable.timer(100L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 256), 104)), this.f5935m);
    }

    @Override // X.C0Q8A
    public final void initDataContext() {
        Pair pairLIZ = C183P.LIZ(MultiLinkFeedDynamicWidget$initDataContext$pair$1.INSTANCE);
        C667990Q1y c667990Q1y = (C667990Q1y) pairLIZ.getFirst();
        if (C0Q6W.LJJZZIII()) {
            c667990Q1y.al1().setValue(this);
        }
        c667990Q1y.bl1().LIZLLL(Boolean.TRUE);
        c667990Q1y.Zk1().LIZLLL(this);
        if (C668130Q2m.LIZ.getValue().booleanValue()) {
            C183Q.LIZ("MultiLinkDynamicFeedContext", c667990Q1y);
        } else {
            C183Q.LIZ(C0Q32.class, c667990Q1y);
        }
        this.f5935m.add((Disposable) pairLIZ.getSecond());
    }

    public final void LJII() {
        Object next;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        JsonArray jsonArray = new JsonArray();
        boolean z = false;
        boolean z2 = false;
        for (Map.Entry<String, Boolean> entry : this.C.entrySet()) {
            String key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            if (!Intrinsics.areEqual(this.D.get(key), Boolean.valueOf(zBooleanValue))) {
                this.D.put(key, Boolean.valueOf(zBooleanValue));
                z2 = true;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("linkmic_id_str", key);
            jsonObject.addProperty("is_speaking", Boolean.valueOf(zBooleanValue));
            jsonArray.add(jsonObject);
        }
        if (z2) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("sei_infos", jsonArray);
            X3("seat", jsonObject2, "seat_frequent", false);
            C669330Q7c c669330Q7c = this.g;
            String mInteractIdStr = null;
            if (c669330Q7c != null) {
                Iterator<T> it = c669330Q7c.LJJLJ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C0CI6) next).LIZ.isEnlarged()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0CI6 c0ci6 = (C0CI6) next;
                if (c0ci6 != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
                    mInteractIdStr = iLinkPlayerInfoBridge.getMInteractIdStr();
                }
            }
            boolean zAreEqual = Intrinsics.areEqual(this.C.get(mInteractIdStr), Boolean.TRUE);
            Integer num = this.H;
            if (num != null && num.intValue() == 0) {
                z = true;
            }
            LIZLLL(z, zAreEqual);
            this.D.clear();
            this.D.putAll(this.C);
        }
    }

    @Override // X.C0Q8A
    public final void onDestroy() {
        ALogger.i("MultiLinkFeedDynamicWidget", "onDestroy");
        for (C667980Q1x c667980Q1x : this.l.values()) {
            Intrinsics.checkNotNullExpressionValue(c667980Q1x, "next(...)");
            c667980Q1x.LIZ("feed_root_widget_destroy");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("解除麦位监听， dataCenter=");
        sb.append(this.c);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            dataCenter.removeObserver("data_multi_link_dynamic_frame_info_change", this);
        }
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver("data_multi_lick_dynamic_event_change", this);
        }
        DataCenter dataCenter3 = this.c;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver("data_multi_lick_dynamic_widget_start", this);
        }
        DataCenter dataCenter4 = this.c;
        if (dataCenter4 != null) {
            dataCenter4.removeObserver("data_multi_link_dynamic_layout_info_change", this);
        }
        DataCenter dataCenter5 = this.c;
        if (dataCenter5 != null) {
            dataCenter5.removeObserver("data_multi_link_dynamic_guest_list_change", this);
        }
        if (this.q) {
            C667990Q1y.h.getClass();
            C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
            if (c667990Q1yLIZ != null) {
                c667990Q1yLIZ.f = (int) 0.0f;
            }
            this.d.LJFF((int) 0.0f);
            this.q = false;
        }
        this.l.clear();
        MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.k;
        if (multiLinkFeedHybridCardManager != null) {
            multiLinkFeedHybridCardManager.LJ();
        }
        ((ArrayList) this.p).clear();
        this.f5935m.clear();
        this.B.clear();
        this.F.clear();
    }

    @Override // X.InterfaceC314510CEk
    public final void x5(InterfaceC668390Q3m interfaceC668390Q3m) {
        MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.k;
        if (multiLinkFeedHybridCardManager != null) {
            multiLinkFeedHybridCardManager.LJI(interfaceC668390Q3m);
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void i2(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.n.remove(bizId);
    }

    public final void LJ(List<? extends AbstractC664820Pvh> list) {
        if (!ListDiffUtils.LIZ(this.x, list)) {
            this.x = list;
            te(new C664430Pv4("fanticket", null, list, null, null, null, 118));
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void Na(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null && ((ArrayList) this.p).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.p).remove(interfaceC668390Q3m);
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void h4(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null && !((ArrayList) this.p).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.p).add(interfaceC668390Q3m);
        }
    }

    public final boolean LIZ(List<? extends AbstractC664820Pvh> list) {
        String idString;
        String ownerUserIdString;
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
                    C0CI6 c0ci6 = c664550PvG.LJIIJ;
                    IRoom iRoom = this.o;
                    if (iRoom != null) {
                        ownerUserIdString = iRoom.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    boolean zLIZ = C0C3A.LIZ(c0ci6, ownerUserIdString);
                    if (!Intrinsics.areEqual(this.y.get(idString), Boolean.valueOf(zLIZ))) {
                        this.y.put(idString, Boolean.valueOf(zLIZ));
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final void LJI(List<? extends AbstractC664820Pvh> list) {
        String value;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = "";
        }
        List<? extends AbstractC664820Pvh> list2 = this.v;
        int i = this.w;
        Integer numLJ = this.d.LJ();
        int i2 = 0;
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        if (!ListDiffUtils.LIZJ(i, iIntValue, list2, list) || !Intrinsics.areEqual(this.G, value)) {
            this.v = list;
            this.G = value;
            Integer numLJ2 = this.d.LJ();
            if (numLJ2 != null) {
                iIntValue2 = numLJ2.intValue();
            } else {
                iIntValue2 = 0;
            }
            this.w = iIntValue2;
            Integer numLJ3 = this.d.LJ();
            if (numLJ3 != null) {
                iIntValue3 = numLJ3.intValue();
            } else {
                iIntValue3 = 0;
            }
            te(new C664430Pv4("order_sing_visual", new C664440Pv5(i2, iIntValue3, null, 61), list, null, null, null, 116));
        }
    }

    @Override // X.C0Q8A
    public final void te(C664430Pv4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject jsonObjectLIZ = event.LIZ();
        if (jsonObjectLIZ == null) {
            return;
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("data", jsonObjectLIZ);
            jsonObject.addProperty("type", event.LIZ);
            MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.k;
            if (multiLinkFeedHybridCardManager != null) {
                multiLinkFeedHybridCardManager.LJII(jsonObject);
            }
            Iterator it = ((ArrayList) this.p).iterator();
            while (it.hasNext()) {
                ((InterfaceC668390Q3m) it.next()).sendJsEvent("onLinkmicStatusChange", jsonObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.mul29", "udyecha", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C0Q8A
    public final void updateRoom(IRoom room) {
        InterfaceC668390Q3m interfaceC668390Q3m;
        InterfaceC668390Q3m interfaceC668390Q3m2;
        Intrinsics.checkNotNullParameter(room, "room");
        this.o = room;
        if (!C0C6S.LIZLLL()) {
            try {
                JsonElement jsonElementLIZJ = LIZJ("", GsonUtil.LIZ.toJsonTree(room));
                MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.k;
                if (multiLinkFeedHybridCardManager != null && (interfaceC668390Q3m2 = multiLinkFeedHybridCardManager.LJII) != null) {
                    interfaceC668390Q3m2.updateData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("currentRoom", jsonElementLIZJ)));
                }
                MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager2 = this.k;
                if (multiLinkFeedHybridCardManager2 != null && (interfaceC668390Q3m = multiLinkFeedHybridCardManager2.LJIIIIZZ) != null) {
                    interfaceC668390Q3m.updateData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("currentRoom", jsonElementLIZJ)));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.mul29", "uro", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("MultiLinkFeedDynamicWidget", "updateRoom to AnnieCard failed", e);
            }
        }
    }

    @Override // X.C0Q8A
    public final void E8(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
        BehaviorSubject<List<LinkmicPositionItem>> behaviorSubject;
        Disposable disposableSubscribe;
        this.j = iMultiScenePreviewStatistics;
        initDataContext();
        C669330Q7c c669330Q7c = this.g;
        if (c669330Q7c != null && (behaviorSubject = c669330Q7c.LJII) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 253), 104))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f5935m);
        }
        if (this.b != null) {
            this.k = new MultiLinkFeedHybridCardManager(this.b, this.c, this.a, this.d, this.f, this.j, this, this.h);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("注册麦位监听， dataCenter=");
        sb.append(this.c);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            dataCenter.observeForever("data_multi_link_dynamic_frame_info_change", this, true);
        }
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("data_multi_lick_dynamic_event_change", this);
        }
        DataCenter dataCenter3 = this.c;
        if (dataCenter3 != null) {
            dataCenter3.observeForever("data_multi_lick_dynamic_widget_start", this);
        }
        DataCenter dataCenter4 = this.c;
        if (dataCenter4 != null) {
            dataCenter4.observeForever("data_multi_link_dynamic_layout_info_change", this, true);
        }
        DataCenter dataCenter5 = this.c;
        if (dataCenter5 != null) {
            dataCenter5.observeForever("data_multi_link_dynamic_guest_list_change", this, true);
        }
        MiddlewareLiveLogger.inst().addSendLogFilter(C308860Bwv.class, C308860Bwv.a);
        LJIIIIZZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(List<? extends AbstractC664820Pvh> list) {
        String idString;
        String ownerUserIdString;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            idString = null;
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
        boolean zLIZ = LIZ(arrayList);
        if (ListDiffUtils.LIZLLL(this.f5936t, arrayList) && !zLIZ) {
            ALogger.d("MultiLinkFeedDynamicWidget", "windowListObservable change same guest list return");
        } else {
            this.f5936t = arrayList;
            if (!C667910Q1q.LIZ.getValue().booleanValue() || z) {
                IRoom iRoom = this.o;
                if (iRoom != null) {
                    ownerUserIdString = iRoom.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                idString = null;
                te(new C664430Pv4("guest_list", null, list, null, null, ownerUserIdString, 54));
            }
        }
        boolean zLIZ2 = LIZ(list);
        if (ListDiffUtils.LIZLLL(this.u, list) && !zLIZ2) {
            ALogger.d("MultiLinkFeedDynamicWidget", "windowListObservable change same seat list return");
            return;
        }
        this.u = list;
        boolean z2 = C668340Q3h.LIZ;
        if (C668340Q3h.LIZ(Integer.valueOf(this.f), 2)) {
            return;
        }
        te(new C664430Pv4("seat", idString, list, idString, idString, idString, 118));
    }

    @Override // X.C0Q8A
    public final void he(FeedViewWindowListHelper feedViewWindowListHelper) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        Observable observableLJ;
        Disposable disposableSubscribe;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject2;
        Disposable disposableSubscribe2;
        if (feedViewWindowListHelper == null) {
            return;
        }
        this.i = feedViewWindowListHelper;
        this.B.clear();
        FeedViewWindowListHelper feedViewWindowListHelper2 = this.i;
        if (feedViewWindowListHelper2 != null && (behaviorSubject2 = feedViewWindowListHelper2.LJ) != null && (disposableSubscribe2 = behaviorSubject2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 254), 104))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.B);
        }
        C667860Q1l c667860Q1l = C667860Q1l.LIZ;
        if (c667860Q1l.getValue().longValue() > 0) {
            Disposable disposable = this.E;
            if (disposable != null) {
                disposable.dispose();
            }
            Long value = c667860Q1l.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Disposable disposableSubscribe3 = Observable.interval(0L, value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 255), 104));
            RxUtilKt.LIZIZ(disposableSubscribe3, this.B);
            this.E = disposableSubscribe3;
        }
        this.F.clear();
        FeedViewWindowListHelper feedViewWindowListHelper3 = this.i;
        if (feedViewWindowListHelper3 != null && (behaviorSubject = feedViewWindowListHelper3.LJ) != null && (observableLJ = RxUtilKt.LJ(behaviorSubject)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 252), 104))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.F);
        }
    }

    @Override // X.C0Q8A
    public final void z3(Integer num) {
        boolean z;
        Object next;
        C0CI3 c0ci3;
        if (num != null) {
            num.intValue();
            Integer numLJ = this.d.LJ();
            if (numLJ != null && numLJ.intValue() == 28 && !Intrinsics.areEqual(this.H, num)) {
                this.H = num;
                if (num.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("type", "render");
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("is_render", Boolean.valueOf(z));
                jsonObject.add("data", jsonObject2);
                X3("avatar", jsonObject, "avatar_event", false);
                C669330Q7c c669330Q7c = this.g;
                String str = null;
                if (c669330Q7c != null) {
                    Iterator<T> it = c669330Q7c.LJJLJ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C0CI6) next).LIZ.isEnlarged()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C0CI6 c0ci6 = (C0CI6) next;
                    if (c0ci6 != null && (c0ci3 = c0ci6.LIZIZ) != null) {
                        str = c0ci3.LIZ;
                    }
                }
                LIZLLL(!z, Intrinsics.areEqual(this.C.get(str), Boolean.TRUE));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.InterfaceC314510CEk
    public final JsonObject LJLZ(C668090Q2i getStatusData) {
        Intrinsics.checkNotNullParameter(getStatusData, "getStatusData");
        JsonObject jsonObject = getStatusData.LIZJ;
        if (jsonObject == null) {
            ALogger.e("MultiLinkFeedDynamicWidget", "get status but getExtraInfo is empty");
            return null;
        }
        boolean z = false;
        if (getStatusData.LIZIZ.length() == 0) {
            ALogger.e("MultiLinkFeedDynamicWidget", "get status but fromBizId is empty");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get status getExtraInfo=");
        sb.append(jsonObject);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        switch (C0Q2J.LIZIZ[getStatusData.LIZ.ordinal()]) {
            case 1:
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("ui_layout", this.d.LJ());
                jsonObject2.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(this.d.LJIIL()));
                return jsonObject2;
            case 2:
                IRoom iRoom = this.o;
                if (iRoom != null && iRoom.isLiveTypeAudio()) {
                    return this.d.getLinkmicSeatListInfo();
                }
                return null;
            case 3:
                return this.d.getLinkmicAreaFrameInfo();
            case 4:
                JsonObject jsonObject3 = new JsonObject();
                IRoom iRoom2 = this.o;
                if (iRoom2 != null) {
                    jsonObject3.add("room", GsonProtectorUtils.toJsonTree(new Gson(), iRoom2).getAsJsonObject());
                }
                return jsonObject3;
            case 5:
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("guest_subtitle_option", Boolean.TRUE);
                jsonObject4.addProperty("subtitle_status", Boolean.valueOf(this.d.LJI()));
                jsonObject4.addProperty("show_recognition_lyrics", Boolean.valueOf(this.d.LIZ()));
                return jsonObject4;
            case 6:
                JsonObject jsonObject5 = new JsonObject();
                if (Intrinsics.areEqual(jsonObject.get("type").getAsString(), "big_head")) {
                    Integer num = this.H;
                    if (num != null && num.intValue() == 1) {
                        z = true;
                    }
                    JsonObject jsonObject6 = new JsonObject();
                    jsonObject6.addProperty("display", Boolean.valueOf(!z));
                    jsonObject6.addProperty("talking", Boolean.FALSE);
                    jsonObject5.add("avatar", jsonObject6);
                }
                return jsonObject5;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidget.onChanged(java.lang.Object):void");
    }

    @Override // X.InterfaceC314510CEk
    public final void Z0(String bizId, InterfaceC668180Q2r callback) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.n.put(bizId, callback);
    }

    public final void LIZLLL(boolean z, boolean z2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "big_head");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("display", Boolean.valueOf(z));
        jsonObject2.addProperty("talking", Boolean.valueOf(z2));
        jsonObject.add("data", jsonObject2);
        X3("avatar", jsonObject, "avatar_event", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
    public final JsonElement LIZJ(String str, JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        int i = 0;
        if ("".length() == 0) {
            return element;
        }
        List paths = StringsKt__StringsKt.split$default((CharSequence) "", new char[]{'.'}, false, 0, 6, (Object) null);
        Intrinsics.checkNotNullParameter(paths, "paths");
        ?? jsonObject = new JsonObject();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = jsonObject;
        for (Object obj : paths) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (element instanceof JsonObject) {
                element = element.getAsJsonObject().get(str2);
            } else {
                element = JsonNull.INSTANCE;
            }
            if (i == paths.size() - 1) {
                ((JsonElement) objectRef.element).getAsJsonObject().add(str2, element);
            } else {
                ?? jsonObject2 = new JsonObject();
                ((JsonElement) objectRef.element).getAsJsonObject().add(str2, jsonObject2);
                objectRef.element = jsonObject2;
            }
            i = i2;
        }
        return jsonObject;
    }

    @Override // X.InterfaceC314510CEk
    public final void updateViewInLiveBg(String type, JsonObject data, C0C3W updateCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        this.d.updateViewInLiveBg(type, data, updateCallback);
    }

    @Override // X.InterfaceC314510CEk
    public final void LLIIIL(C668030Q2c updateStatus, C0C3W updateCallback, boolean z) {
        String asString;
        Context context;
        String asString2;
        int iOrdinal;
        JsonElement jsonElement;
        String asString3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl12;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject == null) {
            ALogger.e("MultiLinkFeedDynamicWidget", "update status but updateExtraInfo is empty");
            ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
            return;
        }
        String str = updateStatus.LIZJ;
        IRoom iRoom = this.o;
        if (iRoom != null) {
            iRoom.isLiveTypeAudio();
        }
        boolean asBoolean = false;
        if (str.length() == 0) {
            ALogger.e("MultiLinkFeedDynamicWidget", "update status but fromBizId is empty");
            ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update status type=");
        sb.append(updateStatus.LIZIZ);
        sb.append(" updateExtraInfo=");
        sb.append(jsonObject);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        switch (C0Q2J.LIZ[updateStatus.LIZIZ.ordinal()]) {
            case 1:
                JsonElement jsonElement4 = jsonObject.get("biz_id");
                if (jsonElement4 != null && (asString = jsonElement4.getAsString()) != null && asString.length() != 0) {
                    boolean z2 = C668340Q3h.LIZ;
                    if (!C668340Q3h.LJII(asString, updateStatus.LIZIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateStatus type=");
                        sb2.append(updateStatus.LIZIZ);
                        sb2.append(" fromBizId=");
                        sb2.append(asString);
                        sb2.append(" not support dynamic return");
                        ALogger.e("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb2));
                        ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
                        return;
                    }
                    if (this.l.get(asString) == null && (context = this.b) != null) {
                        C667980Q1x c667980Q1x = new C667980Q1x(this, context, this.a, asString);
                        this.l.put(asString, c667980Q1x);
                        C0Q37.LIZIZ(c667980Q1x.LIZLLL);
                        break;
                    } else {
                        ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
                        return;
                    }
                } else {
                    ALogger.e("MultiLinkFeedDynamicWidget", "Load Biz but bizId is empty");
                    ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
                    return;
                }
                break;
            case 2:
                JsonElement jsonElement5 = jsonObject.get("biz_id");
                if (jsonElement5 != null && (asString2 = jsonElement5.getAsString()) != null && asString2.length() != 0) {
                    boolean z3 = C668340Q3h.LIZ;
                    if (!C668340Q3h.LJII(asString2, updateStatus.LIZIZ)) {
                        ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("removeBizController, bidId: ");
                    sb3.append(asString2);
                    ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb3));
                    C667980Q1x c667980Q1xRemove = this.l.remove(asString2);
                    if (c667980Q1xRemove != null) {
                        c667980Q1xRemove.LIZ("jsb");
                        break;
                    }
                } else {
                    ALogger.e("MultiLinkFeedDynamicWidget", "Unload Biz but bizId is empty");
                    ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
                    return;
                }
                break;
            case 3:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SEAT_ANIMATE ");
                sb4.append(updateStatus.LIZLLL);
                ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb4));
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(Object.class, new PointOrNumberDeserializer());
                Object objFromJson = GsonProtectorUtils.fromJson(gsonBuilder.create(), (JsonElement) updateStatus.LIZLLL, (Class<Object>) C0Q5V.class);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("post DATA_DYNAMIC_ISLAND_LAYOUT_ANIMTE, dataCenter=");
                sb5.append(this.c);
                ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb5));
                this.c.lambda$put$1("data_dynamic_island_layout_animte", objFromJson);
                break;
            case 4:
                C667980Q1x c667980Q1x2 = this.l.get(str);
                if (c667980Q1x2 != null) {
                    c667980Q1x2.LIZJ(updateStatus);
                    break;
                }
                break;
            case 5:
                if (this.l.get(str) != null) {
                    InterfaceC668160Q2p interfaceC668160Q2p = this.e;
                    JsonObject jsonObject2 = updateStatus.LIZLLL;
                    if (jsonObject2 != null && (jsonElement3 = jsonObject2.get("type")) != null) {
                        iOrdinal = jsonElement3.getAsInt();
                    } else {
                        iOrdinal = AudioChatStageUpdateType.UNKNOWN.ordinal();
                    }
                    if (iOrdinal == AudioChatStageUpdateType.AUDIO_STAGE_UPDATE_SEAT_LOCATION.ordinal()) {
                        List<C0Q36> listLIZJ = C667940Q1t.LIZJ(updateStatus.LIZLLL);
                        boolean zLIZ = C667940Q1t.LIZ(updateStatus.LIZLLL);
                        JsonObject jsonObject3 = updateStatus.LIZLLL;
                        if (jsonObject3 != null && (jsonElement2 = jsonObject3.get("item_id")) != null) {
                            asString3 = jsonElement2.getAsString();
                        } else {
                            asString3 = null;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("seatLocationList.size=");
                        sb6.append(listLIZJ.size());
                        C0Q35.LJI("audio_stage_update_seat_location_event", StringBuilderCache.release(sb6));
                        if (Intrinsics.areEqual(asString3, StageItemId.ORDER_SING_STAGE.getValue())) {
                            InteractiveSongContext.x.getClass();
                            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
                            if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtFl12 = interactiveSongContextLIZIZ.fl1()) == null || interfaceC1162204ZtFl12.getValue().booleanValue() != zLIZ) {
                                InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
                                if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ2.fl1()) != null) {
                                    interfaceC1162204ZtFl1.setValue(Boolean.valueOf(zLIZ));
                                }
                                if (interfaceC668160Q2p != null) {
                                    interfaceC668160Q2p.audioStageUpdateSeatLocation(listLIZJ);
                                    break;
                                }
                            }
                        }
                    } else if (iOrdinal == AudioChatStageUpdateType.STAGE_IS_INSERT.ordinal()) {
                        JsonObject jsonObject4 = updateStatus.LIZLLL;
                        if (jsonObject4 != null && (jsonElement = jsonObject4.get("stage_is_insert")) != null) {
                            asBoolean = jsonElement.getAsBoolean();
                        }
                        if (interfaceC668160Q2p != null) {
                            interfaceC668160Q2p.LIZLLL(asBoolean);
                            break;
                        }
                    }
                }
                break;
            case 6:
                C409870FvS c409870FvSLJII = C667940Q1t.LJII(jsonObject);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("UPDATE_SEATLIST_OFFSET updateOffsetObject=");
                sb7.append(c409870FvSLJII);
                ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb7));
                if (c409870FvSLJII != null) {
                    float f = c409870FvSLJII.LIZIZ;
                    if (f > 0.0f) {
                        this.q = true;
                    }
                    C667990Q1y.h.getClass();
                    C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
                    if (c667990Q1yLIZ != null) {
                        c667990Q1yLIZ.f = (int) f;
                    }
                    this.d.LJFF((int) f);
                    break;
                }
                break;
            case 7:
                if (!C0C5I.LIZ.getValue().booleanValue()) {
                    Map<String, LayoutConfigModel> mapLJI = C667940Q1t.LJI(jsonObject);
                    ((LinkedHashMap) this.r).clear();
                    this.r.putAll(mapLJI);
                    this.d.LJII();
                    RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
                    break;
                }
                break;
            case 8:
                if (C0C5I.LIZ.getValue().booleanValue()) {
                    Map<Integer, List<Integer>> mapLJIIIIZZ = C667940Q1t.LJIIIIZZ(jsonObject);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("dynamicUpdateUIFeature, current ui_layout: ");
                    sb8.append(this.d.LJ());
                    sb8.append(" offset_config: ");
                    sb8.append(mapLJIIIIZZ.get(this.d.LJ()));
                    ALogger.d("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb8));
                    ((LinkedHashMap) this.s).clear();
                    this.s.putAll(mapLJIIIIZZ);
                    this.d.LJII();
                    RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
                    break;
                }
                break;
            case 9:
                try {
                    ALogger.i("MultiLinkFeedDynamicWidget", "ITEM_LOAD_DURATION " + updateStatus.LIZLLL);
                    C0Q4C c0q4c = (C0Q4C) new GsonBuilder().create().fromJson((JsonElement) updateStatus.LIZLLL, C0Q4C.class);
                    IMultiScenePreviewStatistics iMultiScenePreviewStatistics = this.j;
                    if (iMultiScenePreviewStatistics != null) {
                        Intrinsics.checkNotNull(c0q4c);
                        iMultiScenePreviewStatistics.handleDynamicViewLoadDuration(c0q4c);
                        break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.mul29", "dyhlodu", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("MultiLinkFeedDynamicWidget", "dynamicHandleLoadDuration gson failed!", e);
                    ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "dynamicHandleLoadDuration gson failed!", null);
                    break;
                }
                break;
        }
        ((C0Q39) updateCallback).LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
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
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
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

    public /* synthetic */ MultiLinkFeedDynamicWidget(ViewGroup viewGroup, Context context, DataCenter dataCenter, C0Q2G c0q2g, InterfaceC668160Q2p interfaceC668160Q2p, int i) {
        this(viewGroup, context, dataCenter, c0q2g, interfaceC668160Q2p, i, null, "");
    }

    public MultiLinkFeedDynamicWidget(ViewGroup mLinkRootView, Context context, DataCenter dataCenter, C0Q2G feedInfoProvider, InterfaceC668160Q2p interfaceC668160Q2p, int i, C669330Q7c c669330Q7c, String str) {
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(feedInfoProvider, "feedInfoProvider");
        this.a = mLinkRootView;
        this.b = context;
        this.c = dataCenter;
        this.d = feedInfoProvider;
        this.e = interfaceC668160Q2p;
        this.f = i;
        this.g = c669330Q7c;
        this.h = str;
        this.l = new LinkedHashMap<>();
        this.f5935m = new CompositeDisposable();
        this.n = new LinkedHashMap<>();
        this.p = new ArrayList();
        this.r = new LinkedHashMap();
        this.s = new LinkedHashMap();
        this.y = new HashMap<>();
        this.B = new CompositeDisposable();
        this.C = new HashMap<>();
        this.D = new HashMap<>();
        this.F = new CompositeDisposable();
        this.G = "";
    }
}
