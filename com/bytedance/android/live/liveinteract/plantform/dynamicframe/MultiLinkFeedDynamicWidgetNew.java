package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import X.AbstractC664820Pvh;
import X.C0C3I;
import X.C0C3R;
import X.C0C3W;
import X.C0C5I;
import X.C0C6S;
import X.C0CI3;
import X.C0CI6;
import X.C0CID;
import X.C0PN5;
import X.C0Q20;
import X.C0Q21;
import X.C0Q26;
import X.C0Q27;
import X.C0Q2A;
import X.C0Q2C;
import X.C0Q2E;
import X.C0Q2G;
import X.C0Q2I;
import X.C0Q2L;
import X.C0Q2M;
import X.C0Q2U;
import X.C0Q2Y;
import X.C0Q2Z;
import X.C0Q32;
import X.C0Q35;
import X.C0Q36;
import X.C0Q37;
import X.C0Q4C;
import X.C0Q5V;
import X.C0Q8A;
import X.C1486600ogB;
import X.C1486630ogE;
import X.C183P;
import X.C183Q;
import X.C308860Bwv;
import X.C312020C4v;
import X.C645310PCs;
import X.C664430Pv4;
import X.C667940Q1t;
import X.C667980Q1x;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668010Q2a;
import X.C668030Q2c;
import X.C668090Q2i;
import X.C668120Q2l;
import X.C668130Q2m;
import X.C668140Q2n;
import X.C668340Q3h;
import X.C669330Q7c;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC668160Q2p;
import X.InterfaceC668180Q2r;
import X.InterfaceC668390Q3m;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.feed.MicSeatFeedDynamicHandler;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.AudioChatStageUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.StageItemId;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SubtitleUpdateType;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.InteractPlayViewRefreshEvent;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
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
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class MultiLinkFeedDynamicWidgetNew implements C0Q8A, Observer<KVData>, C0C3R {
    public final ViewGroup a;
    public final Context b;
    public final DataCenter c;
    public final C0Q2G d;
    public final InterfaceC668160Q2p e;
    public final int f;
    public final C669330Q7c g;
    public final String h;
    public MultiLinkFeedHybridCardManager i;
    public final LinkedHashMap<String, C667980Q1x> j;
    public final CompositeDisposable k;
    public final LinkedHashMap<String, InterfaceC668180Q2r> l;

    /* renamed from: m, reason: collision with root package name */
    public IRoom f5937m;
    public final List<InterfaceC668390Q3m> n;
    public C0Q20 o;
    public MicSeatFeedDynamicHandler p;
    public C0Q2Y q;
    public C0Q2Z r;
    public C0Q2U s;

    /* renamed from: t, reason: collision with root package name */
    public C668010Q2a f5938t;
    public List<? extends C0Q21> u;
    public boolean v;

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

    @Override // X.InterfaceC314510CEk
    public final void setDynamicAnimatorListener(Function0<Unit> function0) {
    }

    @Override // X.InterfaceC314510CEk
    public final Map<Integer, List<Integer>> Re() {
        MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = this.p;
        if (micSeatFeedDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatFeedDynamicHandler = null;
        }
        return micSeatFeedDynamicHandler.LJIIIIZZ;
    }

    @Override // X.C0Q8A
    public final void pe() {
        InterfaceC668390Q3m interfaceC668390Q3m;
        MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.i;
        if (multiLinkFeedHybridCardManager != null) {
            interfaceC668390Q3m = multiLinkFeedHybridCardManager.LJII;
        } else {
            interfaceC668390Q3m = null;
        }
        x5(interfaceC668390Q3m);
    }

    @Override // X.InterfaceC314510CEk
    public final Map<String, LayoutConfigModel> pf() {
        MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = this.p;
        if (micSeatFeedDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatFeedDynamicHandler = null;
        }
        return micSeatFeedDynamicHandler.LJII;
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

    @Override // X.C0Q8A
    public final void LIZIZ() {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = this.p;
        if (micSeatFeedDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatFeedDynamicHandler = null;
        }
        FeedViewWindowListHelper feedViewWindowListHelper = micSeatFeedDynamicHandler.LJIJJLI;
        if (feedViewWindowListHelper != null && (behaviorSubject = feedViewWindowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            micSeatFeedDynamicHandler.LJIIL(value);
            micSeatFeedDynamicHandler.LJIILIIL(value);
            micSeatFeedDynamicHandler.LJIIJJI(value);
        }
    }

    @Override // X.C0Q8A
    public final void onPause() {
        List<? extends C0Q21> list = this.u;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C0Q21) it.next()).LIZLLL();
        }
        this.v = true;
    }

    @Override // X.C0Q8A
    public final void onResume() {
        List<? extends C0Q21> list = this.u;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C0Q21) it.next()).LJ();
        }
        if (this.v) {
            this.v = false;
        }
    }

    @Override // X.C0Q8A
    public final void initDataContext() {
        Object objValueOf;
        Pair pairLIZ = C183P.LIZ(MultiLinkFeedDynamicWidgetNew$initDataContext$pair$1.INSTANCE);
        C667990Q1y c667990Q1y = (C667990Q1y) pairLIZ.getFirst();
        if (C668120Q2l.LIZ.getValue().booleanValue()) {
            c667990Q1y.al1().setValue(this);
        }
        c667990Q1y.bl1().LIZLLL(Boolean.TRUE);
        c667990Q1y.Zk1().LIZLLL(this);
        if (C668130Q2m.LIZ.getValue().booleanValue()) {
            C183Q.LIZ("MultiLinkDynamicFeedContext", c667990Q1y);
            if (C668140Q2n.LIZ.getValue().booleanValue()) {
                IRoom iRoomLJIILL = this.d.LJIILL();
                if (iRoomLJIILL != null) {
                    objValueOf = Long.valueOf(iRoomLJIILL.getRoomId());
                } else {
                    objValueOf = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiLinkDynamicFeedContext_");
                sb.append(objValueOf);
                C183Q.LIZ(StringBuilderCache.release(sb), c667990Q1y);
            }
        } else {
            C183Q.LIZ(C0Q32.class, c667990Q1y);
        }
        this.k.add((Disposable) pairLIZ.getSecond());
    }

    @Override // X.C0Q8A
    public final void onDestroy() {
        ALogger.i("MultiLinkFeedDynamicWidget", "onDestroy");
        for (C667980Q1x c667980Q1x : this.j.values()) {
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
        this.j.clear();
        MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.i;
        if (multiLinkFeedHybridCardManager != null) {
            multiLinkFeedHybridCardManager.LJ();
        }
        ((ArrayList) this.n).clear();
        this.k.clear();
        List<? extends C0Q21> list = this.u;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C0Q21) it.next()).LIZJ();
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void x5(InterfaceC668390Q3m interfaceC668390Q3m) {
        MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.i;
        if (multiLinkFeedHybridCardManager != null) {
            multiLinkFeedHybridCardManager.LJI(interfaceC668390Q3m);
        }
    }

    @Override // X.C0Q8A
    public final void he(FeedViewWindowListHelper feedViewWindowListHelper) {
        MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = this.p;
        if (micSeatFeedDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatFeedDynamicHandler = null;
        }
        micSeatFeedDynamicHandler.LJII(feedViewWindowListHelper);
    }

    @Override // X.InterfaceC314510CEk
    public final void i2(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.l.remove(bizId);
    }

    @Override // X.InterfaceC314510CEk
    public final void Na(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null && ((ArrayList) this.n).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.n).remove(interfaceC668390Q3m);
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void h4(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null && !((ArrayList) this.n).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.n).add(interfaceC668390Q3m);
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
            MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.i;
            if (multiLinkFeedHybridCardManager != null) {
                multiLinkFeedHybridCardManager.LJII(jsonObject);
            }
            Iterator it = ((ArrayList) this.n).iterator();
            while (it.hasNext()) {
                ((InterfaceC668390Q3m) it.next()).sendJsEvent("onLinkmicStatusChange", jsonObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.MultiLinkFeedDynamicWidgetNew", "udyecha", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C0Q8A
    public final void updateRoom(IRoom room) {
        InterfaceC668390Q3m interfaceC668390Q3m;
        InterfaceC668390Q3m interfaceC668390Q3m2;
        Intrinsics.checkNotNullParameter(room, "room");
        this.f5937m = room;
        if (!C0C6S.LIZLLL()) {
            try {
                JsonElement jsonElementLIZ = LIZ("", GsonUtil.LIZ.toJsonTree(room));
                MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.i;
                if (multiLinkFeedHybridCardManager != null && (interfaceC668390Q3m2 = multiLinkFeedHybridCardManager.LJII) != null) {
                    interfaceC668390Q3m2.updateData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("currentRoom", jsonElementLIZ)));
                }
                MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager2 = this.i;
                if (multiLinkFeedHybridCardManager2 != null && (interfaceC668390Q3m = multiLinkFeedHybridCardManager2.LJIIIIZZ) != null) {
                    interfaceC668390Q3m.updateData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("currentRoom", jsonElementLIZ)));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.MultiLinkFeedDynamicWidgetNew", "uro", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("MultiLinkFeedDynamicWidget", "updateRoom to AnnieCard failed", e);
            }
        }
    }

    @Override // X.C0Q8A
    public final void z3(Integer num) {
        boolean z;
        Object next;
        C0CI3 c0ci3;
        MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = this.p;
        String str = null;
        if (micSeatFeedDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatFeedDynamicHandler = null;
        }
        micSeatFeedDynamicHandler.getClass();
        if (num != null) {
            num.intValue();
            Integer numLJ = micSeatFeedDynamicHandler.LIZJ.LJ();
            if (numLJ != null && numLJ.intValue() == 28 && !Intrinsics.areEqual(micSeatFeedDynamicHandler.LJJ, num)) {
                micSeatFeedDynamicHandler.LJJ = num;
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
                micSeatFeedDynamicHandler.LJ.X3("avatar", jsonObject, "avatar_event", false);
                C669330Q7c c669330Q7c = micSeatFeedDynamicHandler.LJFF;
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
                micSeatFeedDynamicHandler.LJIIJ(!z, Intrinsics.areEqual(micSeatFeedDynamicHandler.LJIIIZ.get(str), Boolean.TRUE));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [X.0Q2a] */
    @Override // X.C0Q8A
    public final void E8(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
        initDataContext();
        this.o = new C0Q20(this.b, this.c, this.d, this.a, this);
        MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = new MicSeatFeedDynamicHandler(this.b, this.c, this.d, this, this.g);
        this.p = micSeatFeedDynamicHandler;
        micSeatFeedDynamicHandler.LJIJJ = iMultiScenePreviewStatistics;
        this.q = new C0Q2Y(this.b, this.c, this.d);
        this.r = new C0Q2Z(this.b, this.c, this.d);
        this.s = new C0Q2U(this.b, this.c, this.d, this.e);
        final Context context = this.b;
        final DataCenter dataCenter = this.c;
        final C0Q2G c0q2g = this.d;
        this.f5938t = new C0Q21(context, dataCenter, c0q2g) { // from class: X.0Q2a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, dataCenter, c0q2g);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "feedDataCenter");
                Intrinsics.checkNotNullParameter(c0q2g, "feedInfoProvider");
            }
        };
        C0Q21[] c0q21Arr = new C0Q21[6];
        C0Q20 c0q20 = this.o;
        List<? extends C0Q21> list = null;
        if (c0q20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
            c0q20 = null;
        }
        c0q21Arr[0] = c0q20;
        MicSeatFeedDynamicHandler micSeatFeedDynamicHandler2 = this.p;
        if (micSeatFeedDynamicHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatFeedDynamicHandler2 = null;
        }
        c0q21Arr[1] = micSeatFeedDynamicHandler2;
        C0Q2Y c0q2y = this.q;
        if (c0q2y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioLayoutHandler");
            c0q2y = null;
        }
        c0q21Arr[2] = c0q2y;
        C0Q2Z c0q2z = this.r;
        if (c0q2z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarHandler");
            c0q2z = null;
        }
        c0q21Arr[3] = c0q2z;
        C0Q2U c0q2u = this.s;
        if (c0q2u == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioChatStageHandler");
            c0q2u = null;
        }
        c0q21Arr[4] = c0q2u;
        C668010Q2a c668010Q2a = this.f5938t;
        if (c668010Q2a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ktvHandler");
            c668010Q2a = null;
        }
        c0q21Arr[5] = c668010Q2a;
        List<? extends C0Q21> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) c0q21Arr);
        this.u = listListOf;
        if (listListOf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
        } else {
            list = listListOf;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C0Q21) it.next()).LIZIZ();
        }
        if (this.b != null) {
            this.i = new MultiLinkFeedHybridCardManager(this.b, this.c, this.a, this.d, this.f, iMultiScenePreviewStatistics, this, this.h);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("注册麦位监听， dataCenter=");
        sb.append(this.c);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("data_multi_link_dynamic_frame_info_change", this, true);
        }
        DataCenter dataCenter3 = this.c;
        if (dataCenter3 != null) {
            dataCenter3.observeForever("data_multi_lick_dynamic_event_change", this);
        }
        DataCenter dataCenter4 = this.c;
        if (dataCenter4 != null) {
            dataCenter4.observeForever("data_multi_lick_dynamic_widget_start", this);
        }
        DataCenter dataCenter5 = this.c;
        if (dataCenter5 != null) {
            dataCenter5.observeForever("data_multi_link_dynamic_layout_info_change", this, true);
        }
        DataCenter dataCenter6 = this.c;
        if (dataCenter6 != null) {
            dataCenter6.observeForever("data_multi_link_dynamic_guest_list_change", this, true);
        }
        MiddlewareLiveLogger.inst().addSendLogFilter(C308860Bwv.class, C308860Bwv.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidgetNew.onChanged(java.lang.Object):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC314510CEk
    public final JsonObject LJLZ(C668090Q2i getStatusData) {
        boolean z;
        long jLongValue;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyAl1;
        Long value;
        C0C3I audioTalkService;
        boolean zO5;
        String string;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        Long value2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value3;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl12;
        C0Q26 value4;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl13;
        C0Q26 value5;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl14;
        C0Q26 value6;
        Map<Long, Float> map;
        boolean zO52;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl15;
        C0Q26 value7;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl16;
        C0Q26 value8;
        Intrinsics.checkNotNullParameter(getStatusData, "getStatusData");
        JsonObject jsonObject = getStatusData.LIZJ;
        JsonObject jsonObject2 = null;
        numberK3 = null;
        numberK3 = null;
        Number numberK3 = null;
        boolValueOf = null;
        boolValueOf = null;
        Boolean boolValueOf = null;
        topLeftSeatFrameInfo = null;
        JsonElement topLeftSeatFrameInfo = null;
        jsonObject2 = null;
        if (jsonObject == null) {
            ALogger.e("MultiLinkFeedDynamicWidget", "get status but getExtraInfo is empty");
            return null;
        }
        int i = 0;
        zSc = false;
        zSc = false;
        boolean zSc = false;
        i = 0;
        i = 0;
        i = 0;
        int i2 = 0;
        i = 0;
        i = 0;
        if (getStatusData.LIZIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALogger.e("MultiLinkFeedDynamicWidget", "get status but fromBizId is empty");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get status getExtraInfo=");
        sb.append(jsonObject);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        switch (C0Q2I.LIZIZ[getStatusData.LIZ.ordinal()]) {
            case 1:
            case 2:
            case 3:
                MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = this.p;
                if (micSeatFeedDynamicHandler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
                    micSeatFeedDynamicHandler = null;
                }
                micSeatFeedDynamicHandler.getClass();
                JsonObject jsonObject3 = getStatusData.LIZJ;
                if (jsonObject3 != null) {
                    String str = micSeatFeedDynamicHandler.LJI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get status getExtraInfo=");
                    sb2.append(jsonObject3);
                    sb2.append(", type = ");
                    sb2.append(getStatusData.LIZ);
                    ALogger.i(str, StringBuilderCache.release(sb2));
                    int i3 = C0Q2L.LIZIZ[getStatusData.LIZ.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                break;
                            }
                        } else {
                            IRoom iRoomLIZ = micSeatFeedDynamicHandler.LIZ();
                            if (iRoomLIZ != null && iRoomLIZ.isLiveTypeAudio()) {
                                break;
                            }
                        }
                    } else {
                        JsonObject jsonObject4 = new JsonObject();
                        jsonObject4.addProperty("ui_layout", micSeatFeedDynamicHandler.LIZJ.LJ());
                        jsonObject4.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(micSeatFeedDynamicHandler.LIZJ.LJIIL()));
                        break;
                    }
                }
                break;
            case 4:
                C0Q20 c0q20 = this.o;
                if (c0q20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
                    c0q20 = null;
                }
                c0q20.getClass();
                JsonObject jsonObject5 = getStatusData.LIZJ;
                if (jsonObject5 == null) {
                    ALogger.e("MultiLinkFeedDynamicWidget", "get status but getExtraInfo is empty");
                    break;
                } else if (getStatusData.LIZIZ.length() == 0) {
                    ALogger.e("MultiLinkFeedDynamicWidget", "get status but fromBizId is empty");
                    break;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get status getExtraInfo=");
                    sb3.append(jsonObject5);
                    ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb3));
                    if (C0Q27.LIZIZ[getStatusData.LIZ.ordinal()] == 1) {
                        jsonObject2 = new JsonObject();
                        IRoom iRoomLIZ2 = c0q20.LIZ();
                        if (iRoomLIZ2 != null) {
                            jsonObject2.add("room", GsonProtectorUtils.toJsonTree(new Gson(), iRoomLIZ2).getAsJsonObject());
                            break;
                        }
                    }
                }
                break;
            case 5:
                C0Q2U c0q2u = this.s;
                if (c0q2u == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioChatStageHandler");
                    c0q2u = null;
                }
                c0q2u.getClass();
                JsonObject jsonObject6 = getStatusData.LIZJ;
                if (jsonObject6 != null) {
                    String str2 = c0q2u.LJFF;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("get status getExtraInfo=");
                    sb4.append(jsonObject6);
                    sb4.append(", type = ");
                    sb4.append(getStatusData.LIZ);
                    ALogger.i(str2, StringBuilderCache.release(sb4));
                    if (C0Q2A.LIZIZ[getStatusData.LIZ.ordinal()] == 1) {
                        JsonObject jsonObject7 = new JsonObject();
                        jsonObject7.addProperty("guest_subtitle_option", Boolean.TRUE);
                        jsonObject7.addProperty("subtitle_status", Boolean.valueOf(c0q2u.LIZJ.LJI()));
                        jsonObject7.addProperty("show_recognition_lyrics", Boolean.valueOf(c0q2u.LIZJ.LIZ()));
                        break;
                    }
                }
                break;
            case 6:
                C0Q2Z c0q2z = this.r;
                if (c0q2z == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarHandler");
                    c0q2z = null;
                }
                c0q2z.getClass();
                JsonObject jsonObject8 = getStatusData.LIZJ;
                if (jsonObject8 != null) {
                    String str3 = c0q2z.LJ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("get status getExtraInfo=");
                    sb5.append(jsonObject8);
                    sb5.append(", type = ");
                    sb5.append(getStatusData.LIZ);
                    ALogger.i(str3, StringBuilderCache.release(sb5));
                    if (C0Q2C.LIZ[getStatusData.LIZ.ordinal()] == 1) {
                        JsonObject jsonObject9 = new JsonObject();
                        String asString = jsonObject8.get("type").getAsString();
                        if (asString != null) {
                            switch (asString.hashCode()) {
                                case -1822196135:
                                    if (asString.equals("default_animation_index")) {
                                        C0PN5.G.getClass();
                                        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                                        if (c0pn5LIZ != null && (interfaceC1162704ZyAl1 = c0pn5LIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                                            jLongValue = value.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        JsonObject jsonObject10 = new JsonObject();
                                        jsonObject10.addProperty("default_animation_index", Long.valueOf(jLongValue));
                                        jsonObject9.add("avatar", jsonObject10);
                                        break;
                                    }
                                    break;
                                case -1094219786:
                                    if (asString.equals("topleft_seat_frame")) {
                                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                        if (iInteractService != null && (audioTalkService = iInteractService.getAudioTalkService()) != null) {
                                            topLeftSeatFrameInfo = audioTalkService.getTopLeftSeatFrameInfo();
                                        }
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("get topleft_seat_frame frameInfo=");
                                        sb6.append(GsonProtectorUtils.toJson(GsonHelper.get(), topLeftSeatFrameInfo));
                                        ALogger.w("HamletAvatar", StringBuilderCache.release(sb6));
                                        jsonObject9.add("avatar", topLeftSeatFrameInfo);
                                        break;
                                    }
                                    break;
                                case -934592106:
                                    if (asString.equals("render")) {
                                        C0PN5.G.getClass();
                                        C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
                                        if (c0pn5LIZ2 != null && (interfaceC1702406epEl1 = c0pn5LIZ2.el1()) != null && (value3 = interfaceC1702406epEl1.getValue()) != null) {
                                            zO5 = value3.o5();
                                        } else {
                                            zO5 = false;
                                        }
                                        C0PN5 c0pn5LIZ3 = C645310PCs.LIZ();
                                        if (c0pn5LIZ3 != null && (interfaceC1162204ZtLl1 = c0pn5LIZ3.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
                                            i = 1;
                                        }
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("get Avatar isRender=");
                                        sb7.append(zO5);
                                        sb7.append("， hamletContext=");
                                        sb7.append(C645310PCs.LIZ());
                                        ALogger.w("HamletAvatar", StringBuilderCache.release(sb7));
                                        JsonObject jsonObject11 = new JsonObject();
                                        jsonObject11.addProperty("is_render", Boolean.valueOf(zO5));
                                        C0PN5 c0pn5LIZ4 = C645310PCs.LIZ();
                                        if (c0pn5LIZ4 == null || (interfaceC1162704ZyBl1 = c0pn5LIZ4.bl1()) == null || (value2 = interfaceC1162704ZyBl1.getValue()) == null || (string = value2.toString()) == null) {
                                            string = "0";
                                        }
                                        jsonObject11.addProperty("avatar_id", string);
                                        jsonObject11.addProperty("is_xplay_running", Integer.valueOf(i));
                                        jsonObject9.add("avatar", jsonObject11);
                                        break;
                                    }
                                    break;
                                case 245675462:
                                    if (asString.equals("multi_camera_status")) {
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("multi_camera_status, hasMultiCamera, ");
                                        C0PN5.G.getClass();
                                        C0PN5 c0pn5LIZ5 = C645310PCs.LIZ();
                                        if (c0pn5LIZ5 != null && (interfaceC1702406epEl13 = c0pn5LIZ5.el1()) != null && (value5 = interfaceC1702406epEl13.getValue()) != null) {
                                            boolValueOf = Boolean.valueOf(value5.T9());
                                        }
                                        sb8.append(boolValueOf);
                                        ALogger.w("HamletAvatar", StringBuilderCache.release(sb8));
                                        JsonObject jsonObject12 = new JsonObject();
                                        C0PN5 c0pn5LIZ6 = C645310PCs.LIZ();
                                        if (c0pn5LIZ6 != null && (interfaceC1702406epEl12 = c0pn5LIZ6.el1()) != null && (value4 = interfaceC1702406epEl12.getValue()) != null && value4.T9()) {
                                            i2 = 1;
                                        }
                                        jsonObject12.addProperty("multi_camera_status", Integer.valueOf(i2));
                                        jsonObject9.add("avatar", jsonObject12);
                                        break;
                                    }
                                    break;
                                case 396970964:
                                    if (asString.equals("avatar_info")) {
                                        JsonArray jsonArray = new JsonArray();
                                        C0PN5.G.getClass();
                                        C0PN5 c0pn5LIZ7 = C645310PCs.LIZ();
                                        if (c0pn5LIZ7 != null && (map = c0pn5LIZ7.i) != null) {
                                            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                                long jLongValue2 = ((Number) entry.getKey()).longValue();
                                                float fFloatValue = ((Number) entry.getValue()).floatValue();
                                                JsonObject jsonObject13 = new JsonObject();
                                                jsonObject13.addProperty("avatar_id", Long.valueOf(jLongValue2));
                                                jsonObject13.addProperty("progress", Float.valueOf(fFloatValue));
                                                jsonArray.add(jsonObject13);
                                            }
                                        }
                                        JsonObject jsonObject14 = new JsonObject();
                                        C0PN5.G.getClass();
                                        C0PN5 c0pn5LIZ8 = C645310PCs.LIZ();
                                        if (c0pn5LIZ8 != null && (interfaceC1702406epEl14 = c0pn5LIZ8.el1()) != null && (value6 = interfaceC1702406epEl14.getValue()) != null) {
                                            numberK3 = value6.k3();
                                        }
                                        jsonObject14.addProperty("avatar_id", numberK3);
                                        jsonObject14.add("avatar_progress", jsonArray);
                                        jsonObject9.add("avatar", jsonObject14);
                                        break;
                                    }
                                    break;
                                case 735062463:
                                    if (asString.equals("big_head")) {
                                        C0PN5.G.getClass();
                                        C0PN5 c0pn5LIZ9 = C645310PCs.LIZ();
                                        if (c0pn5LIZ9 != null && (interfaceC1702406epEl16 = c0pn5LIZ9.el1()) != null && (value8 = interfaceC1702406epEl16.getValue()) != null) {
                                            zO52 = value8.o5();
                                        } else {
                                            zO52 = true;
                                        }
                                        C0PN5 c0pn5LIZ10 = C645310PCs.LIZ();
                                        if (c0pn5LIZ10 != null && (interfaceC1702406epEl15 = c0pn5LIZ10.el1()) != null && (value7 = interfaceC1702406epEl15.getValue()) != null) {
                                            zSc = value7.Sc();
                                        }
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("get bighead status,  isAvatarRender=");
                                        sb9.append(zO52);
                                        sb9.append(", isFirstEnlargeUserTalking=");
                                        sb9.append(zSc);
                                        ALogger.w("HamletAvatar", StringBuilderCache.release(sb9));
                                        JsonObject jsonObject15 = new JsonObject();
                                        jsonObject15.addProperty("display", Boolean.valueOf(!zO52));
                                        jsonObject15.addProperty("talking", Boolean.valueOf(zSc));
                                        jsonObject9.add("avatar", jsonObject15);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }
                }
                break;
            case 7:
                C668010Q2a c668010Q2a = this.f5938t;
                if (c668010Q2a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ktvHandler");
                    c668010Q2a = null;
                }
                c668010Q2a.getClass();
                JsonObject jsonObject16 = getStatusData.LIZJ;
                if (jsonObject16 != null) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("get status getExtraInfo=");
                    sb10.append(jsonObject16);
                    sb10.append(", type = ");
                    sb10.append(getStatusData.LIZ);
                    ALogger.i("KtvFeedDynamicHandler", StringBuilderCache.release(sb10));
                    if (C0Q2E.LIZIZ[getStatusData.LIZ.ordinal()] == 1) {
                        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                        if (iKtvService == null || (r0 = iKtvService.handleKtvCommonJsbGetAction(getStatusData.LIZJ)) == null) {
                            break;
                        }
                    }
                }
                break;
        }
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final void Z0(String bizId, InterfaceC668180Q2r callback) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.l.put(bizId, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
    public final JsonElement LIZ(String str, JsonElement element) {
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
        JsonObject jsonObjectHandleKtvCommonJsbUpdateAction;
        int iOrdinal;
        JsonElement jsonElement;
        String asString;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl12;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        String asString2;
        Context context;
        String asString3;
        C667980Q1x c667980Q1x;
        IRoom iRoomLJIILL;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject == null) {
            ALogger.e("MultiLinkFeedDynamicWidget", "update status but updateExtraInfo is empty");
            updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
            return;
        }
        String str = updateStatus.LIZJ;
        IRoom iRoom = this.f5937m;
        if (iRoom != null) {
            iRoom.isLiveTypeAudio();
        }
        boolean asBoolean = false;
        if (str.length() == 0) {
            ALogger.e("MultiLinkFeedDynamicWidget", "update status but fromBizId is empty");
            updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update status type=");
        sb.append(updateStatus.LIZIZ);
        sb.append(" updateExtraInfo=");
        sb.append(jsonObject);
        ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb));
        switch (C0Q2I.LIZ[updateStatus.LIZIZ.ordinal()]) {
            case 1:
            case 2:
            case 3:
                C0Q20 c0q20 = this.o;
                if (c0q20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
                    c0q20 = null;
                }
                c0q20.getClass();
                JsonObject jsonObject2 = updateStatus.LIZLLL;
                if (jsonObject2 != null) {
                    String str2 = updateStatus.LIZJ;
                    C0Q2G c0q2g = c0q20.LIZJ;
                    if (c0q2g != null && (iRoomLJIILL = c0q2g.LJIILL()) != null) {
                        iRoomLJIILL.isLiveTypeAudio();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update status type=");
                    sb2.append(updateStatus.LIZIZ);
                    sb2.append(" updateExtraInfo=");
                    sb2.append(jsonObject2);
                    ALogger.i("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb2));
                    int i = C0Q27.LIZ[updateStatus.LIZIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3 && (c667980Q1x = c0q20.LJI.get(str2)) != null) {
                                c667980Q1x.LIZJ(updateStatus);
                            }
                        } else {
                            JsonElement jsonElement5 = jsonObject2.get("biz_id");
                            if (jsonElement5 != null && (asString3 = jsonElement5.getAsString()) != null && asString3.length() != 0) {
                                boolean z2 = C668340Q3h.LIZ;
                                if (!C668340Q3h.LJII(asString3, updateStatus.LIZIZ)) {
                                    c0q20.LJI(updateCallback, "");
                                    break;
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("removeBizController, bidId: ");
                                    sb3.append(asString3);
                                    ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb3));
                                    C667980Q1x c667980Q1xRemove = c0q20.LJI.remove(asString3);
                                    if (c667980Q1xRemove != null) {
                                        c667980Q1xRemove.LIZ("jsb");
                                    }
                                }
                            } else {
                                ALogger.e("MultiLinkFeedDynamicWidget", "Unload Biz but bizId is empty");
                                c0q20.LJI(updateCallback, "");
                                break;
                            }
                        }
                        c0q20.LJFF(updateCallback, null);
                        break;
                    } else {
                        JsonElement jsonElement6 = jsonObject2.get("biz_id");
                        if (jsonElement6 != null && (asString2 = jsonElement6.getAsString()) != null && asString2.length() != 0) {
                            boolean z3 = C668340Q3h.LIZ;
                            if (!C668340Q3h.LJII(asString2, updateStatus.LIZIZ)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("updateStatus type=");
                                sb4.append(updateStatus.LIZIZ);
                                sb4.append(" fromBizId=");
                                sb4.append(asString2);
                                sb4.append(" not support dynamic return");
                                ALogger.e("MultiLinkFeedDynamicWidget", StringBuilderCache.release(sb4));
                                c0q20.LJI(updateCallback, "");
                                break;
                            } else if (c0q20.LJI.get(asString2) == null && (context = c0q20.LIZ) != null) {
                                C667980Q1x c667980Q1x2 = new C667980Q1x(c0q20.LJFF, context, c0q20.LJ, asString2);
                                c0q20.LJI.put(asString2, c667980Q1x2);
                                C0Q37.LIZIZ(c667980Q1x2.LIZLLL);
                                c0q20.LJFF(updateCallback, null);
                            } else {
                                c0q20.LJFF(updateCallback, null);
                                break;
                            }
                        } else {
                            ALogger.e("MultiLinkFeedDynamicWidget", "Load Biz but bizId is empty");
                            c0q20.LJI(updateCallback, "");
                            break;
                        }
                    }
                }
                break;
            case 4:
                C0Q2Y c0q2y = this.q;
                if (c0q2y == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioLayoutHandler");
                    c0q2y = null;
                }
                c0q2y.getClass();
                if (updateStatus.LIZLLL != null) {
                    if (C0Q2M.LIZ[updateStatus.LIZIZ.ordinal()] == 1) {
                        String str3 = c0q2y.LJ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("SEAT_ANIMATE ");
                        sb5.append(updateStatus.LIZLLL);
                        ALogger.i(str3, StringBuilderCache.release(sb5));
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Object.class, new PointOrNumberDeserializer());
                        Object objFromJson = GsonProtectorUtils.fromJson(gsonBuilder.create(), (JsonElement) updateStatus.LIZLLL, (Class<Object>) C0Q5V.class);
                        String str4 = c0q2y.LJ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("post DATA_DYNAMIC_ISLAND_LAYOUT_ANIMTE, feedDataCenter=");
                        sb6.append(c0q2y.LIZIZ);
                        ALogger.i(str4, StringBuilderCache.release(sb6));
                        c0q2y.LIZIZ.lambda$put$1("data_dynamic_island_layout_animte", objFromJson);
                    }
                    c0q2y.LJFF(updateCallback, null);
                    break;
                }
                break;
            case 5:
                C0Q2U c0q2u = this.s;
                if (c0q2u == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioChatStageHandler");
                    c0q2u = null;
                }
                c0q2u.getClass();
                if (updateStatus.LIZLLL != null) {
                    int i2 = C0Q2A.LIZ[updateStatus.LIZIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            JsonObject jsonObject3 = updateStatus.LIZLLL;
                            if (jsonObject3 != null && (jsonElement4 = jsonObject3.get("type")) != null) {
                                jsonElement4.getAsInt();
                            } else {
                                SubtitleUpdateType.UNKNOWN.ordinal();
                            }
                        }
                    } else {
                        InterfaceC668160Q2p interfaceC668160Q2p = c0q2u.LJ;
                        JsonObject jsonObject4 = updateStatus.LIZLLL;
                        if (jsonObject4 != null && (jsonElement3 = jsonObject4.get("type")) != null) {
                            iOrdinal = jsonElement3.getAsInt();
                        } else {
                            iOrdinal = AudioChatStageUpdateType.UNKNOWN.ordinal();
                        }
                        if (iOrdinal == AudioChatStageUpdateType.AUDIO_STAGE_UPDATE_SEAT_LOCATION.ordinal()) {
                            List<C0Q36> listLIZJ = C667940Q1t.LIZJ(updateStatus.LIZLLL);
                            boolean zLIZ = C667940Q1t.LIZ(updateStatus.LIZLLL);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("seatLocationList.size=");
                            sb7.append(listLIZJ.size());
                            C0Q35.LJI("audio_stage_update_seat_location_event", StringBuilderCache.release(sb7));
                            JsonObject jsonObject5 = updateStatus.LIZLLL;
                            if (jsonObject5 != null && (jsonElement2 = jsonObject5.get("item_id")) != null) {
                                asString = jsonElement2.getAsString();
                            } else {
                                asString = null;
                            }
                            if (Intrinsics.areEqual(asString, StageItemId.ORDER_SING_STAGE.getValue())) {
                                InteractiveSongContext.x.getClass();
                                InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
                                if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtFl12 = interactiveSongContextLIZIZ.fl1()) == null || interfaceC1162204ZtFl12.getValue().booleanValue() != zLIZ) {
                                    InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
                                    if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ2.fl1()) != null) {
                                        interfaceC1162204ZtFl1.setValue(Boolean.valueOf(zLIZ));
                                    }
                                    if (interfaceC668160Q2p != null) {
                                        interfaceC668160Q2p.audioStageUpdateSeatLocation(listLIZJ);
                                    }
                                }
                            }
                        } else if (iOrdinal == AudioChatStageUpdateType.STAGE_IS_INSERT.ordinal()) {
                            JsonObject jsonObject6 = updateStatus.LIZLLL;
                            if (jsonObject6 != null && (jsonElement = jsonObject6.get("stage_is_insert")) != null) {
                                asBoolean = jsonElement.getAsBoolean();
                            }
                            if (interfaceC668160Q2p != null) {
                                interfaceC668160Q2p.LIZLLL(asBoolean);
                            }
                        }
                    }
                    c0q2u.LJFF(updateCallback, null);
                    break;
                }
                break;
            case 6:
            case 7:
            case 8:
                MicSeatFeedDynamicHandler micSeatFeedDynamicHandler = this.p;
                if (micSeatFeedDynamicHandler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
                    micSeatFeedDynamicHandler = null;
                }
                micSeatFeedDynamicHandler.getClass();
                JsonObject jsonObject7 = updateStatus.LIZLLL;
                if (jsonObject7 != null) {
                    int i3 = C0Q2L.LIZ[updateStatus.LIZIZ.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3 && C0C5I.LIZ.getValue().booleanValue()) {
                                Map<Integer, List<Integer>> mapLJIIIIZZ = C667940Q1t.LJIIIIZZ(jsonObject7);
                                String str5 = micSeatFeedDynamicHandler.LJI;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("dynamicUpdateUIFeature, current ui_layout: ");
                                sb8.append(micSeatFeedDynamicHandler.LIZJ.LJ());
                                sb8.append(" offset_config: ");
                                sb8.append(mapLJIIIIZZ.get(micSeatFeedDynamicHandler.LIZJ.LJ()));
                                ALogger.d(str5, StringBuilderCache.release(sb8));
                                ((LinkedHashMap) micSeatFeedDynamicHandler.LJIIIIZZ).clear();
                                micSeatFeedDynamicHandler.LJIIIIZZ.putAll(mapLJIIIIZZ);
                                micSeatFeedDynamicHandler.LIZJ.LJII();
                                RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
                                break;
                            }
                        } else {
                            try {
                                ALogger.i(micSeatFeedDynamicHandler.LJI, "ITEM_LOAD_DURATION " + updateStatus.LIZLLL);
                                C0Q4C c0q4c = (C0Q4C) new GsonBuilder().create().fromJson((JsonElement) updateStatus.LIZLLL, C0Q4C.class);
                                IMultiScenePreviewStatistics iMultiScenePreviewStatistics = micSeatFeedDynamicHandler.LJIJJ;
                                if (iMultiScenePreviewStatistics != null) {
                                    Intrinsics.checkNotNull(c0q4c);
                                    iMultiScenePreviewStatistics.handleDynamicViewLoadDuration(c0q4c);
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ha.f.MicSeatFeedDynamicHandler", "dyhlodu", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e(micSeatFeedDynamicHandler.LJI, "dynamicHandleLoadDuration gson failed!", e);
                                C312020C4v.LIZIZ(updateCallback, "dynamicHandleLoadDuration gson failed!");
                                break;
                            }
                        }
                    } else if (!C0C5I.LIZ.getValue().booleanValue()) {
                        Map<String, LayoutConfigModel> mapLJI = C667940Q1t.LJI(jsonObject7);
                        ((LinkedHashMap) micSeatFeedDynamicHandler.LJII).clear();
                        micSeatFeedDynamicHandler.LJII.putAll(mapLJI);
                        micSeatFeedDynamicHandler.LIZJ.LJII();
                        RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
                        break;
                    }
                }
                break;
            case 9:
                if (z) {
                    C668010Q2a c668010Q2a = this.f5938t;
                    if (c668010Q2a == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ktvHandler");
                        c668010Q2a = null;
                    }
                    c668010Q2a.getClass();
                    JsonObject jsonObject8 = updateStatus.LIZLLL;
                    if (jsonObject8 != null) {
                        if (C0Q2E.LIZ[updateStatus.LIZIZ.ordinal()] == 1) {
                            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                            if (iKtvService != null && (jsonObjectHandleKtvCommonJsbUpdateAction = iKtvService.handleKtvCommonJsbUpdateAction(jsonObject8)) != null) {
                                C312020C4v.LIZ(updateCallback, jsonObjectHandleKtvCommonJsbUpdateAction);
                                break;
                            } else {
                                c668010Q2a.LJI(updateCallback, "");
                                break;
                            }
                        }
                    }
                }
                break;
        }
        updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", null);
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

    public /* synthetic */ MultiLinkFeedDynamicWidgetNew(ViewGroup viewGroup, Context context, DataCenter dataCenter, C0Q2G c0q2g, InterfaceC668160Q2p interfaceC668160Q2p, int i) {
        this(viewGroup, context, dataCenter, c0q2g, interfaceC668160Q2p, i, null, "");
    }

    public MultiLinkFeedDynamicWidgetNew(ViewGroup mLinkRootView, Context context, DataCenter dataCenter, C0Q2G feedInfoProvider, InterfaceC668160Q2p interfaceC668160Q2p, int i, C669330Q7c c669330Q7c, String str) {
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(context, "context");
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
        this.j = new LinkedHashMap<>();
        this.k = new CompositeDisposable();
        this.l = new LinkedHashMap<>();
        this.n = new ArrayList();
        new LinkedHashMap();
    }
}
