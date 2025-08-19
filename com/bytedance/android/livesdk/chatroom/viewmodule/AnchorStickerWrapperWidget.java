package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.AbstractC1480480oWJ;
import X.AbstractC1480540oWP;
import X.C04YG;
import X.C06EV;
import X.C06RT;
import X.C0AGC;
import X.C0BK1;
import X.C0C7G;
import X.C0USF;
import X.C12M5;
import X.C1408430me6;
import X.C1478810oTc;
import X.C1480460oWH;
import X.C1480470oWI;
import X.C1480600oWV;
import X.C1528705ru;
import X.C1572805z1;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1633706Lc;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1713006gX;
import X.C1921407Xt;
import X.C1921907Xy;
import X.C2359291HGy;
import X.C2532809pT;
import X.C270180Abd;
import X.C274780Aj3;
import X.C289910BHu;
import X.C296800BdT;
import X.C296810BdU;
import X.C944660aa5;
import X.C945080aal;
import X.InterfaceC1480500oWL;
import X.InterfaceC1480710oWg;
import X.InterfaceC1487870oiE;
import X.InterfaceC1533705si;
import X.InterfaceC1543805uL;
import X.InterfaceC1606690rns;
import Y.AConsumerS106S0100000_19;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS28S2100000_30;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.StickerDecorationDialogFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.DecorationDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class AnchorStickerWrapperWidget extends AbstractC1480540oWP implements InterfaceC1480500oWL, InterfaceC1480710oWg, InterfaceC1543805uL {
    public static final String C = AnchorStickerWrapperWidget.class.getSimpleName();
    public static long D;
    public static long E;
    public RoomDecoration A;
    public boolean k;
    public boolean l;
    public int n;
    public C1480460oWH o;
    public Disposable p;
    public Disposable q;

    /* renamed from: t, reason: collision with root package name */
    public SimpleInputDialogFragment f6373t;
    public int u;
    public StickerDecorationDialogFragment w;
    public boolean x;
    public boolean y;
    public RoomDecoration z;

    /* renamed from: m, reason: collision with root package name */
    public String f6372m = "";
    public List<? extends RoomDecoration> r = CollectionsKt__CollectionsKt.emptyList();
    public final C1921407Xt s = new C1921407Xt(this);
    public final Map<Long, C0USF> v = new LinkedHashMap();
    public final C1480600oWV B = new InterfaceC1606690rns() { // from class: X.0oWV
        @Override // X.InterfaceC1606690rns
        public final void onConfirm(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            AnchorStickerWrapperWidget.wh(this.a, input);
        }

        @Override // X.InterfaceC1606690rns
        public final void onDismiss(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.a.f6373t = null;
        }
    };

    @Override // X.AbstractC1480540oWP, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4387;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a108";
    }

    @Override // X.AbstractC1480540oWP, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1480500oWL
    public final void yZ0() {
    }

    @Override // X.AbstractC1480540oWP, X.InterfaceC1420350mxK
    public final C1480460oWH t6() {
        return this.o;
    }

    @Override // X.InterfaceC1480500oWL
    public final void Cw0() {
        SimpleInputDialogFragment simpleInputDialogFragment = this.f6373t;
        if (simpleInputDialogFragment != null) {
            simpleInputDialogFragment.clearInput();
        }
    }

    public final C1480470oWI Ah() {
        AbstractC1480480oWJ abstractC1480480oWJKg = Kg();
        Intrinsics.checkNotNull(abstractC1480480oWJKg, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.presenter.AnchorStickerPresenter");
        return (C1480470oWI) abstractC1480480oWJKg;
    }

    @Override // X.AbstractC1480540oWP, X.InterfaceC1480710oWg
    public final void I2() {
        if (this.x) {
            this.y = true;
        } else {
            this.y = false;
            Dh();
        }
    }

    @Override // X.InterfaceC1480500oWL, X.InterfaceC1543805uL
    public final void hideKeyboard() {
        SimpleInputDialogFragment simpleInputDialogFragment;
        if (isViewValid() && (simpleInputDialogFragment = this.f6373t) != null) {
            simpleInputDialogFragment.hideSoftKeyBoard();
        }
    }

    @Override // X.AbstractC1480540oWP, X.InterfaceC1420350mxK
    public final void ib() {
        C1921407Xt c1921407Xt = this.s;
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        c1921407Xt.onClick(contentView);
    }

    public final void Dh() {
        List<RoomDecoration> listZh = zh();
        Ch();
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), listZh);
        PluginProperty<String> pluginProperty = LivePluginProperties.DECORATION_ANCHOR_ID;
        String str = this.h;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, str);
        PluginProperty<String> pluginProperty2 = LivePluginProperties.DECORATION_LIST;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, json);
    }

    @Override // X.InterfaceC1480500oWL
    public final void XI() {
        if (!isViewValid()) {
            return;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) it.next();
            if (decorationView.getType() == 1) {
                decorationView.LJII();
                return;
            }
        }
    }

    @Override // X.InterfaceC1480500oWL
    public final void rF0() {
        if (!isViewValid()) {
            return;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) it.next();
            if (decorationView.getType() == 1) {
                decorationView.LIZJ();
                return;
            }
        }
    }

    @Override // X.InterfaceC1480500oWL
    public final void zB0() {
        if (!isViewValid()) {
            return;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) it.next();
            if (decorationView.getType() == 1) {
                C1480470oWI c1480470oWIAh = Ah();
                String content = decorationView.getRoomDecoration().getContent();
                if (content == null) {
                    content = "";
                }
                c1480470oWIAh.LJJLI(decorationView.getRoomDecoration().getId(), content);
            }
        }
    }

    public final List<RoomDecoration> zh() {
        if (!isViewValid()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<DecorationView> list = this.e;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<DecorationView> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getRoomDecoration());
        }
        return arrayList;
    }

    @Override // X.InterfaceC1480500oWL
    public final void lc1() {
        if (!isViewValid()) {
            return;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) it.next();
            if (decorationView.getType() == 1) {
                String content = decorationView.getRoomDecoration().getContent();
                decorationView.A = content;
                decorationView.d.setText(content);
                if (decorationView.k.getVisibility() == 0) {
                    decorationView.LJI(decorationView.k, decorationView.A);
                }
            }
        }
    }

    public final void Ch() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((ArrayList) this.e).iterator();
        String stickerInfoMonitor = "";
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        String stickerInfoMonitor2 = "";
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) it.next();
            jSONArray.put(decorationView.getDecorationInfo());
            if (decorationView.getRoomDecoration().isTextSticker()) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(decorationView.getDecorationInfo());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                stickerInfoMonitor = decorationView.getStickerInfoMonitor();
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(decorationView.getDecorationInfo());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                stickerInfoMonitor2 = decorationView.getStickerInfoMonitor();
            }
        }
        C1480470oWI c1480470oWIAh = Ah();
        Disposable disposable = c1480470oWIAh.f3388m;
        if (disposable != null) {
            disposable.dispose();
        }
        C1713006gX.LIZLLL().getClass();
        Observable<C12M5<C2532809pT>> decorationV2 = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).setDecorationV2(c1480470oWIAh.f, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, SystemClock.uptimeMillis());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        c1480470oWIAh.f3388m = decorationV2.compose(new C945080aal()).delay(300L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS28S2100000_30(c1480470oWIAh, stickerInfoMonitor, stickerInfoMonitor2, 0), new AConsumerS117S0100000_30(c1480470oWIAh, 469));
    }

    @Override // X.AbstractC1480540oWP, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        DecorationDetail decoDetail = null;
        Object obj = this.dataCenter.get("data_room", (String) null);
        Intrinsics.checkNotNull(obj);
        Room room = (Room) obj;
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.i = room;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        DataCenterExtensionsKt.isPortrait(dataCenter, true);
        User owner = this.i.getOwner();
        if (owner != null) {
            String idStr = owner.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
            this.h = idStr;
        }
        long id = this.i.getId();
        User owner2 = this.i.getOwner();
        if (owner2 != null) {
            owner2.getIdStr();
        }
        RoomOthersData roomOthersData = this.i.others;
        if (roomOthersData != null) {
            decoDetail = roomOthersData.getDecoDetail();
        }
        this.g = new C1480470oWI(id, decoDetail, this.i.livePlatformSource);
        Kg().attachView(this);
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.DECORATION.extended();
        Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
        c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, this.s);
        registerRxBus(C0BK1.class, new AConsumerS117S0100000_30(this, 473));
        DataCenter dataCenter2 = this.dataCenter;
        dataCenter2.observe("cmd_update_sticker_position", this, true);
        dataCenter2.observe("cmd_update_sticker_visible", this);
        dataCenter2.observe("data_room_audio_chat_ui_layout", this);
        if (C1572805z1.LJIILIIL(getComponentContext())) {
            C1572805z1.LJIILJJIL(getComponentContext(), InterfaceC1543805uL.class, this);
        }
    }

    @Override // X.AbstractC1480540oWP, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Object obj;
        C1633706Lc.LIZLLL(this);
        SimpleInputDialogFragment simpleInputDialogFragment = this.f6373t;
        if (simpleInputDialogFragment != null) {
            simpleInputDialogFragment.hideSoftKeyBoard();
        }
        C296810BdU.LIZ(0L);
        C296810BdU.LIZIZ(0L);
        Disposable disposable = this.p;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.q;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        super.onDestroy();
        String str = "use";
        if (this.l) {
            obj = "use";
        } else {
            obj = "unused";
        }
        if (!this.k) {
            str = "unused";
        }
        long id = this.i.getId();
        HashMap map = new HashMap();
        User owner = this.i.getOwner();
        if (owner != null) {
            map.put("anchor_id", owner.getIdStr());
        }
        map.put("room_id", String.valueOf(id));
        map.put("use_status", str);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZ = "live_take";
        iLiveLoggerLIZLLL.sendLog("live_picture_prop_use", map, c274780Aj3, new RemoveStagingFlagLog());
        map.put("use_status", obj);
        ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj32 = new C274780Aj3();
        c274780Aj32.LIZIZ = "live_take_detail";
        c274780Aj32.LJFF = "other";
        c274780Aj32.LIZ = "live_take";
        iLiveLoggerLIZLLL2.sendLog("live_character_prop_use", map, c274780Aj32, new RemoveStagingFlagLog());
        Map<Long, C0USF> map2 = this.v;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map2).entrySet()) {
            if (((Number) entry.getKey()).longValue() != 0 && ((C0USF) entry.getValue()).LIZ != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Bh(((Number) ((Map.Entry) it.next()).getKey()).longValue());
        }
        ((LinkedHashMap) this.v).clear();
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1543805uL.class);
        }
    }

    @Override // X.InterfaceC1480500oWL
    public final void hI0(C1480460oWH c1480460oWH) {
        this.o = c1480460oWH;
        RxBus.LIZJ().LIZ(new C296800BdT(c1480460oWH));
    }

    @Override // X.AbstractC1480540oWP, X.InterfaceC1480510oWM
    public final void p51(final DecorationDetail decorationDetail) {
        View view = this.contentView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0oWR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DecorationDetail decorationDetail2 = decorationDetail;
                    if (decorationDetail2 != null) {
                        AnchorStickerWrapperWidget anchorStickerWrapperWidget = this;
                        RoomDecoration textDecoration = decorationDetail2.getTextDecoration();
                        if (textDecoration != null) {
                            anchorStickerWrapperWidget.Ig(textDecoration);
                            C1480470oWI c1480470oWIAh = anchorStickerWrapperWidget.Ah();
                            c1480470oWIAh.LJJLI(textDecoration.getId(), c1480470oWIAh.LJJJJZI(textDecoration));
                            anchorStickerWrapperWidget.vh(textDecoration);
                        }
                        RoomDecoration imageDecoration = decorationDetail2.getImageDecoration();
                        if (imageDecoration != null) {
                            anchorStickerWrapperWidget.Ig(imageDecoration);
                            anchorStickerWrapperWidget.vh(imageDecoration);
                        }
                    }
                }
            });
        }
    }

    public static FragmentActivity xh(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            return xh(baseContext);
        }
        return null;
    }

    @Override // X.AbstractC1480540oWP
    public final int Lg(int i) {
        int i2;
        if (C1408430me6.LIZ.getValue().booleanValue() && (i2 = this.c[1]) > 0) {
            return i2;
        }
        return i;
    }

    public final void onEventV2(C0BK1 c0bk1) {
        RoomDecoration roomDecoration;
        if (isViewValid() && c0bk1 != null && (roomDecoration = c0bk1.LIZ) != null) {
            Ig(roomDecoration);
            if (roomDecoration.isTextSticker()) {
                this.z = roomDecoration;
            } else {
                this.A = roomDecoration;
            }
            vh(roomDecoration);
        }
    }

    @Override // X.InterfaceC1480500oWL
    public final void WG0(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!isViewValid()) {
            return;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) it.next();
            if (decorationView.getType() == 1) {
                decorationView.setText(text);
            }
        }
    }

    @Override // X.InterfaceC1480710oWg
    public final void hideTitleLayout(boolean z) {
        InterfaceC1533705si interfaceC1533705si = this.a;
        if (interfaceC1533705si != null) {
            interfaceC1533705si.hideTitleLayout(z);
            return;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode()));
        if (c1631206KdLIZ == null) {
            return;
        }
        c1631206KdLIZ.LIZIZ(new C06EV(z, DataCenterExtensionsKt.isAnchor(this.dataCenter, false)));
    }

    @Override // X.InterfaceC1480500oWL
    public final void showToast(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            ALogger.e(C, "show toast in non ui thread");
        } else {
            if (!isViewValid()) {
                return;
            }
            C1478810oTc.LIZIZ(this.context, toast);
        }
    }

    public final void Bh(long j) {
        String str;
        C0USF c0usf = (C0USF) ((LinkedHashMap) this.v).get(Long.valueOf(j));
        if (c0usf != null && c0usf.LIZ != 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - c0usf.LIZ) / 1000;
            if (jCurrentTimeMillis > 0) {
                int i = c0usf.LIZIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("prop_id", String.valueOf(j));
                linkedHashMap.put("use_time", String.valueOf(jCurrentTimeMillis));
                if (i == 1) {
                    str = "character";
                } else {
                    str = "picture";
                }
                linkedHashMap.put("prop_type", str);
                linkedHashMap.put("event_page", "live_take_detail");
                C2359291HGy.LIZLLL().sendLog("livesdk_prop_use_time", linkedHashMap, Room.class);
            }
            this.v.remove(Long.valueOf(j));
        }
    }

    @Override // X.AbstractC1480540oWP, X.InterfaceC1420350mxK
    public final boolean e0(long j) {
        RoomDecoration roomDecorationLIZ;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        C1480460oWH c1480460oWH = this.o;
        if (c1480460oWH != null) {
            roomDecorationLIZ = c1480460oWH.LIZ(j);
        } else {
            roomDecorationLIZ = null;
        }
        if (roomDecorationLIZ == null || !isViewValid() || ((roomSpecificSceneTypeInfo = this.i.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isLandscapeVertical())) {
            return false;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
            Intrinsics.checkNotNull(num);
            if (C270180Abd.LIZ(num.intValue(), 64) || C270180Abd.LIZ(num.intValue(), 4)) {
                ToastUtil.centerToast(R.string.__res_0x7f11a06e);
                return false;
            }
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(this, roomDecorationLIZ, 96));
        return true;
    }

    @Override // X.AbstractC1480540oWP, X.InterfaceC1420350mxK
    public final boolean hd(long j) {
        Object next;
        RoomDecoration roomDecoration;
        if (!isViewValid()) {
            return false;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((DecorationView) next).getRoomDecoration().getId() != j);
        DecorationView decorationView = (DecorationView) next;
        if (decorationView == null || (roomDecoration = decorationView.getRoomDecoration()) == null) {
            return false;
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(this, roomDecoration, 97));
        return true;
    }

    @Deprecated(message = "贴纸技术优化")
    public final void onEvent(C0BK1 c0bk1) {
        final RoomDecoration roomDecoration;
        if (isViewValid() && c0bk1 != null && (roomDecoration = c0bk1.LIZ) != null) {
            C0AGC c0agc = roomDecoration.selectedComposeOption;
            if (c0agc != null && (c0agc.LIZJ() || c0agc.LIZLLL())) {
                this.n = C1480470oWI.LJJJLIIL(roomDecoration);
                wh(this, c0agc.LIZLLL);
            }
            final IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
            if (roomDecoration.getSubType() == 1 && iAnnouncementService != null && iAnnouncementService.enable()) {
                iAnnouncementService.operateAnnouncementFromStickPanel(this.context, new InterfaceC1487870oiE() { // from class: X.0oWS
                    @Override // X.InterfaceC1487870oiE
                    public final void LIZ(String content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        AbstractC1480480oWJ abstractC1480480oWJKg = this.LIZ.Kg();
                        if ((abstractC1480480oWJKg instanceof C1480470oWI) && abstractC1480480oWJKg != null) {
                            iAnnouncementService.getAnnouncementInfo(this.LIZ.context, null);
                        }
                        roomDecoration.setContent(content);
                        this.LIZ.Ig(roomDecoration);
                    }
                });
            } else {
                Ig(roomDecoration);
            }
            if (roomDecoration.isTextSticker()) {
                this.z = roomDecoration;
            } else {
                this.A = roomDecoration;
            }
            vh(roomDecoration);
        }
    }

    @Override // X.AbstractC1480540oWP
    public final void th(KVData kvData) throws JSONException {
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        String key = kvData.getKey();
        int iHashCode = key.hashCode();
        if (iHashCode != -929264481) {
            if (iHashCode != 421233308) {
                if (iHashCode == 2144644902 && key.equals("data_room_audio_chat_ui_layout")) {
                    this.c[1] = this.u;
                    Iterator it = ((ArrayList) this.e).iterator();
                    while (it.hasNext()) {
                        ((DecorationView) it.next()).LJIIJ(this.c);
                    }
                    return;
                }
                return;
            }
            if (key.equals("cmd_update_sticker_position")) {
                final C1528705ru c1528705ru = (C1528705ru) kvData.getData();
                if (isViewValid() && this.context != null && c1528705ru != null) {
                    TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.0oWQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnchorStickerWrapperWidget anchorStickerWrapperWidget = this.a;
                            anchorStickerWrapperWidget.c[1] = UIUtils.getScreenHeight(anchorStickerWrapperWidget.context) - c1528705ru.LIZ;
                            AnchorStickerWrapperWidget anchorStickerWrapperWidget2 = this.a;
                            anchorStickerWrapperWidget2.u = anchorStickerWrapperWidget2.c[1];
                            for (int size = ((ArrayList) anchorStickerWrapperWidget2.e).size() - 1; -1 < size; size--) {
                                ((DecorationView) ((ArrayList) this.a.e).get(size)).LJIIJ(this.a.c);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (key.equals("cmd_update_sticker_visible")) {
            Boolean bool = (Boolean) kvData.getData();
            String str = C;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDecorationVisibleChanged visible: ");
            sb.append(bool);
            sb.append(", mIsAnchor: true");
            ALogger.e(str, StringBuilderCache.release(sb));
            if (isViewValid() && bool != null) {
                if (bool.booleanValue()) {
                    Iterator<? extends RoomDecoration> it2 = this.r.iterator();
                    while (it2.hasNext()) {
                        Ig(it2.next());
                    }
                    I2();
                    this.r = CollectionsKt__CollectionsKt.emptyList();
                    return;
                }
                if (!((ArrayList) this.e).isEmpty()) {
                    this.r = zh();
                    Iterator it3 = ((ArrayList) this.e).iterator();
                    while (it3.hasNext()) {
                        View view = (View) it3.next();
                        View view2 = this.contentView;
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view2, view);
                        it3.remove();
                    }
                    Ch();
                }
            }
        }
    }

    @Override // X.InterfaceC1480710oWg
    public final void S0(RoomDecoration roomDecoration) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
        if (!isViewValid()) {
            return;
        }
        if (roomDecoration.isTextSticker()) {
            disposable = this.p;
        } else {
            disposable = this.q;
        }
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        uh(roomDecoration, true);
        if (roomDecoration.isTextSticker()) {
            String decorationText = Ah().LJJJJZI(roomDecoration);
            C1480470oWI c1480470oWIAh = Ah();
            c1480470oWIAh.g = "";
            c1480470oWIAh.p = false;
            Intrinsics.checkNotNull(decorationText);
            Intrinsics.checkNotNullParameter(decorationText, "decorationText");
            HashMap map = new HashMap();
            C1921907Xy.LIZ(map, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
            RoomContext.R9.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
            Intrinsics.checkNotNull(roomContextLIZ);
            Room value = roomContextLIZ.getRoom().getValue();
            if (value != null) {
                map.put("live_type", C0C7G.LIZ(value.getStreamType()));
            }
            map.put("words", decorationText);
            map.put("prop_id", String.valueOf(Long.valueOf(roomDecoration.getId())));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_prop_delete", map, Room.class);
            Ah().LJJJJZ("");
        }
        Room room = this.i;
        if (room != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", String.valueOf(room.getId()));
            jSONObject.put("live_type", C0C7G.LIZ(room.getStreamType()));
            jSONObject.put("source", "live_take_detail");
            jSONObject.put("sticker_id", String.valueOf(roomDecoration.getId()));
            if (roomDecoration.isTextSticker()) {
                jSONObject.put("sticker_type", "text");
                jSONObject.put("sticker_content", roomDecoration.getContent());
            } else {
                jSONObject.put("sticker_type", "image");
            }
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_DELETE_STICKER, null, null, null);
            c944660aa5LIZJ.LJ = jSONObject;
            c944660aa5LIZJ.LIZ().LIZ();
        }
        Bh(roomDecoration.getId());
    }

    @Override // X.AbstractC1480540oWP
    public final void vh(RoomDecoration decoration) {
        boolean z;
        LiveMode streamType;
        String str;
        Disposable disposable;
        String str2;
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        boolean z2 = false;
        if (decoration.getType() == 1) {
            z = true;
        } else {
            z = false;
        }
        HashMap map = new HashMap();
        map.put("room_id", String.valueOf(this.i.getId()));
        User owner = this.i.getOwner();
        if (owner != null) {
            map.put("anchor_id", owner.getIdStr());
        }
        map.put("prop_id", String.valueOf(decoration.getId()));
        Room room = this.i;
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        map.put("live_type", C0C7G.LIZ(streamType));
        if (z) {
            String strLJJJJZI = Ah().LJJJJZI(decoration);
            map.put("words", strLJJJJZI);
            C1921907Xy.LIZ(map, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
            if (((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                str2 = "anchor";
            } else {
                str2 = "user";
            }
            map.put("user_type", str2);
            Intrinsics.checkNotNull(strLJJJJZI);
            if (StringsKt__StringsKt.isBlank(strLJJJJZI)) {
                ALogger.w(C, "sticker show text sticker usage, empty content, aborting");
                return;
            }
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (z) {
            str = "live_character_prop_show";
        } else {
            str = "live_picture_prop_show";
        }
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZ = "live_take";
        iLiveLoggerLIZLLL.sendLog(str, map, c274780Aj3, new RemoveStagingFlagLog());
        if (decoration.getType() == 1) {
            z2 = true;
            disposable = this.p;
        } else {
            disposable = this.q;
        }
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = Observable.timer(30L, TimeUnit.SECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS503S0200000_30(this, decoration, 128), 10));
        if (z2) {
            this.p = disposableSubscribe;
        } else {
            this.q = disposableSubscribe;
        }
        this.v.put(Long.valueOf(decoration.getId()), new C0USF(System.currentTimeMillis(), decoration.getType()));
    }

    @Override // X.AbstractC1480540oWP
    public final void uh(RoomDecoration decoration, boolean z) {
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        super.uh(decoration, z);
        if (1 == decoration.getType()) {
            C296810BdU.LIZIZ(0L);
        } else {
            if (2 != decoration.getType()) {
                return;
            }
            C296810BdU.LIZ(0L);
        }
    }

    public static void wh(AnchorStickerWrapperWidget anchorStickerWrapperWidget, String str) {
        if (!anchorStickerWrapperWidget.Ah().i) {
            if (TextUtils.isEmpty(str)) {
                str = anchorStickerWrapperWidget.f6372m;
            }
            if (str != null && str.length() <= anchorStickerWrapperWidget.n) {
                anchorStickerWrapperWidget.Ah().LJJLI(D, str);
            } else {
                Context context = anchorStickerWrapperWidget.context;
                C1478810oTc.LIZIZ(context, context.getString(R.string.__res_0x7f119503, Integer.valueOf(anchorStickerWrapperWidget.n)));
            }
        }
    }

    @Override // X.AbstractC1480540oWP
    public final void Jg(RoomDecoration roomDecoration, boolean z) {
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
        if (this.containerView != null) {
            if (roomDecoration.getImage() == null && roomDecoration.getNinePatchImage() == null) {
                return;
            }
            ViewGroup viewGroup = this.containerView;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
            DecorationView decorationView = new DecorationView(viewGroup, roomDecoration, true, false, this.c, this);
            if (roomDecoration.getType() == 1) {
                decorationView.setText(Ah().LJJJJZI(roomDecoration));
                String content = roomDecoration.getContent();
                Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
                this.f6372m = content;
                Ah().LJJJJZ(Ah().LJJJJZI(roomDecoration));
            }
            ((ArrayList) this.e).add(decorationView);
            View view = this.contentView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).addView(decorationView);
            if (1 == roomDecoration.getType()) {
                C296810BdU.LIZIZ(roomDecoration.getId());
            } else if (2 == roomDecoration.getType()) {
                C296810BdU.LIZ(roomDecoration.getId());
            }
            if (1 != roomDecoration.getType()) {
                return;
            }
            if (Ah().p) {
                decorationView.LJII();
            } else {
                decorationView.LIZJ();
            }
        }
    }

    @Override // X.InterfaceC1480710oWg
    public final void Me(RoomDecoration roomDecoration, String text) {
        String strLJJJJLI;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
        if (isViewValid()) {
            C1480460oWH c1480460oWH = Ah().k;
            if (c1480460oWH != null && !c1480460oWH.LJIIIZ()) {
                Context context = this.context;
                C1480470oWI c1480470oWIAh = Ah();
                C1480460oWH c1480460oWH2 = c1480470oWIAh.k;
                if (c1480460oWH2 != null) {
                    strLJJJJLI = c1480460oWH2.LJII();
                } else {
                    strLJJJJLI = c1480470oWIAh.LJJJJLI(R.string.__res_0x7f119500);
                }
                C1478810oTc.LIZIZ(context, strLJJJJLI);
                return;
            }
            this.n = C1480470oWI.LJJJLIIL(roomDecoration);
            this.dataCenter.lambda$put$1("data_pre_show_keyboard", Boolean.TRUE);
            SimpleInputDialogFragment simpleInputDialogFragment = this.f6373t;
            if (simpleInputDialogFragment == null) {
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                FragmentActivity fragmentActivityXh = xh(context2);
                if (fragmentActivityXh == null) {
                    return;
                }
                SimpleInputDialogFragment simpleInputDialogFragmentNewInstance = SimpleInputDialogFragment.newInstance(text, this.context.getString(R.string.__res_0x7f119503, Integer.valueOf(this.n)), this.n, false, true);
                this.f6373t = simpleInputDialogFragmentNewInstance;
                if (simpleInputDialogFragmentNewInstance != null) {
                    simpleInputDialogFragmentNewInstance.setInputListener(this.B);
                }
                try {
                    SimpleInputDialogFragment simpleInputDialogFragment2 = this.f6373t;
                    if (simpleInputDialogFragment2 == null) {
                        return;
                    }
                    simpleInputDialogFragment2.show(fragmentActivityXh.getSupportFragmentManager(), C);
                    return;
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.anc93", "skeyv2", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    this.f6373t = null;
                    return;
                }
            }
            simpleInputDialogFragment.updateInput(text);
        }
    }
}
