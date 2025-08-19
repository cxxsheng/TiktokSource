package X;

import Y.AConsumerS102S0100000_15;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidgetNew$initDataContext$pair$1;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.AudioLayoutDynamicHandler;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.BasicDynamicHandler;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.PerfStrategyDynamicHandler;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.utils.MessageProcessor;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Q1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667960Q1v extends C0C8D implements InterfaceC314510CEk, Observer<KVData> {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1988t = 0;
    public final ViewGroup a;
    public final Long b;
    public BasicDynamicHandler c;
    public MicSeatDynamicHandler d;
    public C311990C4s e;
    public C668080Q2h f;
    public AudioLayoutDynamicHandler g;
    public C668020Q2b h;
    public C668060Q2f i;
    public C668050Q2e j;
    public C668040Q2d k;
    public PerfStrategyDynamicHandler l;

    /* renamed from: m, reason: collision with root package name */
    public C667870Q1m f1989m;
    public C668070Q2g n;
    public List<? extends AbstractC312010C4u> o;
    public C668330Q3g p;
    public final CompositeDisposable q;
    public MessageProcessor r;
    public final List<InterfaceC668390Q3m> s;

    public /* synthetic */ C667960Q1v() {
        throw null;
    }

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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0599  */
    @Override // X.InterfaceC314510CEk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject LJLZ(X.C668090Q2i r14) {
        /*
            Method dump skipped, instructions count: 2368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C667960Q1v.LJLZ(X.0Q2i):com.google.gson.JsonObject");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0595  */
    @Override // X.InterfaceC314510CEk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIIL(X.C668030Q2c r16, X.C0C3W r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 2604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C667960Q1v.LLIIIL(X.0Q2c, X.0C3W, boolean):void");
    }

    @Override // X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    @Override // X.InterfaceC314510CEk
    public final Object Hc() {
        MicSeatDynamicHandler micSeatDynamicHandler = this.d;
        if (micSeatDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatDynamicHandler = null;
        }
        return micSeatDynamicHandler.LJI;
    }

    @Override // X.InterfaceC314510CEk
    public final Map<Integer, List<Integer>> Re() {
        MicSeatDynamicHandler micSeatDynamicHandler = this.d;
        if (micSeatDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatDynamicHandler = null;
        }
        return micSeatDynamicHandler.LJIIIIZZ;
    }

    @Override // X.InterfaceC314510CEk
    public final InterfaceC668390Q3m i9() {
        C668330Q3g c668330Q3g = this.p;
        if (c668330Q3g != null) {
            return c668330Q3g.LJ;
        }
        return null;
    }

    @Override // X.InterfaceC314510CEk
    public final boolean isDynamicAnimating() {
        AudioLayoutDynamicHandler audioLayoutDynamicHandler = this.g;
        if (audioLayoutDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioLayoutHandler");
            audioLayoutDynamicHandler = null;
        }
        return audioLayoutDynamicHandler.LIZLLL;
    }

    @Override // X.InterfaceC314510CEk
    public final Map<String, LayoutConfigModel> pf() {
        MicSeatDynamicHandler micSeatDynamicHandler = this.d;
        if (micSeatDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatDynamicHandler = null;
        }
        return micSeatDynamicHandler.LJII;
    }

    @Override // X.InterfaceC314510CEk
    public final int N0() {
        MicSeatDynamicHandler micSeatDynamicHandler = this.d;
        if (micSeatDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatDynamicHandler = null;
        }
        micSeatDynamicHandler.getClass();
        C667990Q1y.h.getClass();
        C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
        if (c667990Q1yLIZ != null) {
            return c667990Q1yLIZ.f;
        }
        return 0;
    }

    @Override // X.InterfaceC314510CEk
    public final JsonObject X5() {
        BasicDynamicHandler basicDynamicHandler = this.c;
        if (basicDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
            basicDynamicHandler = null;
        }
        basicDynamicHandler.getClass();
        C667970Q1w c667970Q1w = basicDynamicHandler.LJFF.get("adventure");
        if (c667970Q1w == null) {
            return null;
        }
        return c667970Q1w.LIZLLL();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        List<? extends AbstractC312010C4u> list = this.o;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        List<? extends AbstractC312010C4u> list = this.o;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() throws JSONException {
        ALogger.i("MultiLinkDynamicWidget", "onDestroy");
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        X3("root", new JsonObject(), "stop", false);
        MessageProcessor messageProcessor = this.r;
        if (messageProcessor != null) {
            messageProcessor.LIZJ();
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
        ((ArrayList) this.s).clear();
        C668330Q3g c668330Q3g = this.p;
        if (c668330Q3g != null) {
            c668330Q3g.LJII();
        }
        this.q.dispose();
        List<? extends AbstractC312010C4u> list = this.o;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC312010C4u) it.next()).LIZLLL();
        }
        C307000Btv.LIZIZ();
        MiddlewareLiveLogger.inst().removeSendLogFilter(C308860Bwv.class);
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [X.0Q2d] */
    /* JADX WARN: Type inference failed for: r2v13, types: [X.0Q2g] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0Q2h] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0Q2f] */
    /* JADX WARN: Type inference failed for: r2v9, types: [X.0Q2e] */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws JSONException {
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
        }
        super.onCreate();
        C1633706Lc.LIZJ(this);
        C0Q38.LIZ();
        Pair pairLIZ = C183P.LIZ(MultiLinkDynamicWidgetNew$initDataContext$pair$1.INSTANCE);
        C667990Q1y c667990Q1y = (C667990Q1y) pairLIZ.getFirst();
        if (C668120Q2l.LIZ.getValue().booleanValue()) {
            c667990Q1y.al1().setValue(this);
        }
        c667990Q1y.bl1().LIZLLL(Boolean.FALSE);
        c667990Q1y.Zk1().LIZLLL(this);
        if (C668130Q2m.LIZ.getValue().booleanValue()) {
            C183Q.LIZ("MultiLinkDynamicContext", c667990Q1y);
        } else {
            C183Q.LIZ(C0Q32.class, c667990Q1y);
        }
        this.q.add((Disposable) pairLIZ.getSecond());
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.c = new BasicDynamicHandler(context, dataCenter, this.a, this);
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        this.d = new MicSeatDynamicHandler(context2, dataCenter2, this);
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        this.e = new C311990C4s(context3, dataCenter3, this, this);
        final Context context4 = this.context;
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        final DataCenter dataCenter4 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
        this.f = new AbstractC312010C4u(context4, dataCenter4) { // from class: X.0Q2h
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context4, dataCenter4);
                Intrinsics.checkNotNullParameter(context4, "context");
                Intrinsics.checkNotNullParameter(dataCenter4, "dataCenter");
            }
        };
        Context context5 = this.context;
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        DataCenter dataCenter5 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter5, "dataCenter");
        this.g = new AudioLayoutDynamicHandler(context5, dataCenter5);
        Context context6 = this.context;
        Intrinsics.checkNotNullExpressionValue(context6, "context");
        DataCenter dataCenter6 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter6, "dataCenter");
        this.h = new C668020Q2b(context6, dataCenter6);
        final Context context7 = this.context;
        Intrinsics.checkNotNullExpressionValue(context7, "context");
        final DataCenter dataCenter7 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter7, "dataCenter");
        this.i = new AbstractC312010C4u(context7, dataCenter7) { // from class: X.0Q2f
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context7, dataCenter7);
                Intrinsics.checkNotNullParameter(context7, "context");
                Intrinsics.checkNotNullParameter(dataCenter7, "dataCenter");
            }
        };
        final Context context8 = this.context;
        Intrinsics.checkNotNullExpressionValue(context8, "context");
        final DataCenter dataCenter8 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter8, "dataCenter");
        this.j = new AbstractC312010C4u(context8, dataCenter8) { // from class: X.0Q2e
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context8, dataCenter8);
                Intrinsics.checkNotNullParameter(context8, "context");
                Intrinsics.checkNotNullParameter(dataCenter8, "dataCenter");
            }
        };
        final Context context9 = this.context;
        Intrinsics.checkNotNullExpressionValue(context9, "context");
        final DataCenter dataCenter9 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter9, "dataCenter");
        this.k = new AbstractC312010C4u(context9, dataCenter9) { // from class: X.0Q2d
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context9, dataCenter9);
                Intrinsics.checkNotNullParameter(context9, "context");
                Intrinsics.checkNotNullParameter(dataCenter9, "dataCenter");
            }
        };
        Context context10 = this.context;
        Intrinsics.checkNotNullExpressionValue(context10, "context");
        DataCenter dataCenter10 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter10, "dataCenter");
        this.l = new PerfStrategyDynamicHandler(context10, dataCenter10, this);
        Context context11 = this.context;
        Intrinsics.checkNotNullExpressionValue(context11, "context");
        DataCenter dataCenter11 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter11, "dataCenter");
        this.f1989m = new C667870Q1m(context11, dataCenter11, this);
        final Context context12 = this.context;
        Intrinsics.checkNotNullExpressionValue(context12, "context");
        final DataCenter dataCenter12 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter12, "dataCenter");
        this.n = new AbstractC312010C4u(context12, dataCenter12) { // from class: X.0Q2g
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context12, dataCenter12);
                Intrinsics.checkNotNullParameter(context12, "context");
                Intrinsics.checkNotNullParameter(dataCenter12, "dataCenter");
            }
        };
        AbstractC312010C4u[] abstractC312010C4uArr = new AbstractC312010C4u[10];
        BasicDynamicHandler basicDynamicHandler = this.c;
        List<? extends AbstractC312010C4u> list = null;
        if (basicDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
            basicDynamicHandler = null;
        }
        abstractC312010C4uArr[0] = basicDynamicHandler;
        MicSeatDynamicHandler micSeatDynamicHandler = this.d;
        if (micSeatDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatDynamicHandler = null;
        }
        abstractC312010C4uArr[1] = micSeatDynamicHandler;
        C311990C4s c311990C4s = this.e;
        if (c311990C4s == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkmicHanlder");
            c311990C4s = null;
        }
        abstractC312010C4uArr[2] = c311990C4s;
        C668080Q2h c668080Q2h = this.f;
        if (c668080Q2h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("teamFightHandler");
            c668080Q2h = null;
        }
        abstractC312010C4uArr[3] = c668080Q2h;
        AudioLayoutDynamicHandler audioLayoutDynamicHandler = this.g;
        if (audioLayoutDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioLayoutHandler");
            audioLayoutDynamicHandler = null;
        }
        abstractC312010C4uArr[4] = audioLayoutDynamicHandler;
        C668020Q2b c668020Q2b = this.h;
        if (c668020Q2b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarHandler");
            c668020Q2b = null;
        }
        abstractC312010C4uArr[5] = c668020Q2b;
        C668060Q2f c668060Q2f = this.i;
        if (c668060Q2f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestLinkHandler");
            c668060Q2f = null;
        }
        abstractC312010C4uArr[6] = c668060Q2f;
        C668050Q2e c668050Q2e = this.j;
        if (c668050Q2e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barrageGameHandler");
            c668050Q2e = null;
        }
        abstractC312010C4uArr[7] = c668050Q2e;
        C668040Q2d c668040Q2d = this.k;
        if (c668040Q2d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioChatStageHandler");
            c668040Q2d = null;
        }
        abstractC312010C4uArr[8] = c668040Q2d;
        PerfStrategyDynamicHandler perfStrategyDynamicHandler = this.l;
        if (perfStrategyDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("perfStrategyHandler");
            perfStrategyDynamicHandler = null;
        }
        abstractC312010C4uArr[9] = perfStrategyDynamicHandler;
        List<? extends AbstractC312010C4u> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) abstractC312010C4uArr);
        this.o = listListOf;
        if (listListOf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerList");
        } else {
            list = listListOf;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC312010C4u) it.next()).LIZJ();
        }
        Context context13 = this.context;
        if (context13 != null) {
            DataCenter dataCenter13 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter13, "dataCenter");
            this.p = new C668330Q3g(context13, this.a, dataCenter13);
            C668330Q3g c668330Q3g = this.p;
            if (c668330Q3g != null) {
                c668330Q3g.LJI(this.b);
            }
        }
        ALogger.e("MultiLinkDynamicWidget", "MultiLinkDynamicWidget， call onCreate");
        DataCenter dataCenter14 = this.dataCenter;
        if (dataCenter14 != null) {
            dataCenter14.observe("data_multi_link_dynamic_frame_info_change", this, true);
        }
        DataCenter dataCenter15 = this.dataCenter;
        if (dataCenter15 != null) {
            dataCenter15.observe("data_multi_link_dynamic_layout_info_change", this, true);
        }
        DataCenter dataCenter16 = this.dataCenter;
        if (dataCenter16 != null) {
            dataCenter16.observeForever("data_multi_lick_dynamic_event_change", this, true);
        }
        DataCenter dataCenter17 = this.dataCenter;
        if (dataCenter17 != null) {
            dataCenter17.observeForever("data_multi_lick_dynamic_widget_start", this, true);
        }
        DataCenter dataCenter18 = this.dataCenter;
        if (dataCenter18 != null) {
            dataCenter18.observeForever("data_multi_link_dynamic_guest_list_change", this, true);
        }
        DataCenter dataCenter19 = this.dataCenter;
        if (dataCenter19 != null) {
            dataCenter19.observeForever("data_multi_link_data_merge_center_init", this, true);
        }
        DataCenter dataCenter20 = this.dataCenter;
        if (dataCenter20 != null) {
            dataCenter20.observeForever("data_multi_link_window_list_helper_init", this, true);
        }
        C307000Btv.LIZ();
        MessageProcessor messageProcessor = new MessageProcessor(this.dataCenter);
        this.r = messageProcessor;
        messageProcessor.LIZIZ();
        MiddlewareLiveLogger.inst().addSendLogFilter(C308860Bwv.class, C308860Bwv.a);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1483580obJ.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS102S0100000_15(this, 110));
        C0CAV c0cavLJ = C309840ByV.LJ();
        if (c0cavLJ != null || (c0cavLJ = C309840ByV.LJFF()) != null) {
            c0cavLJ.i();
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void setDynamicAnimatorListener(Function0<Unit> function0) {
        AudioLayoutDynamicHandler audioLayoutDynamicHandler = this.g;
        if (audioLayoutDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioLayoutHandler");
            audioLayoutDynamicHandler = null;
        }
        audioLayoutDynamicHandler.LJ = function0;
    }

    @Override // X.InterfaceC314510CEk
    public final Object Be(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        MicSeatDynamicHandler micSeatDynamicHandler = this.d;
        if (micSeatDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
            micSeatDynamicHandler = null;
        }
        micSeatDynamicHandler.getClass();
        HashMap<String, C665270PwQ> map = micSeatDynamicHandler.LJFF;
        if (map == null) {
            return null;
        }
        return map.get(userId);
    }

    @Override // X.InterfaceC314510CEk
    public final void Na(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null && ((ArrayList) this.s).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.s).remove(interfaceC668390Q3m);
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void h4(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (!((ArrayList) this.s).contains(interfaceC668390Q3m)) {
            ((ArrayList) this.s).add(interfaceC668390Q3m);
        }
    }

    @Override // X.InterfaceC314510CEk
    public final void i2(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        BasicDynamicHandler basicDynamicHandler = this.c;
        if (basicDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
            basicDynamicHandler = null;
        }
        basicDynamicHandler.getClass();
        basicDynamicHandler.LJI.remove(bizId);
    }

    @Override // X.InterfaceC314510CEk
    public final boolean n5(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        BasicDynamicHandler basicDynamicHandler = this.c;
        if (basicDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
            basicDynamicHandler = null;
        }
        basicDynamicHandler.getClass();
        C667970Q1w c667970Q1w = basicDynamicHandler.LJFF.get(bizId);
        if (c667970Q1w != null) {
            return c667970Q1w.LIZ();
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        MicSeatDynamicHandler micSeatDynamicHandler = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_multi_lick_dynamic_widget_start")) {
            Boolean bool = (Boolean) kVData.getData();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            C668330Q3g c668330Q3g = this.p;
            if (c668330Q3g != null) {
                c668330Q3g.LJIILJJIL(zBooleanValue);
            }
        }
        MicSeatDynamicHandler micSeatDynamicHandler2 = this.d;
        if (micSeatDynamicHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micSeatHandler");
        } else {
            micSeatDynamicHandler = micSeatDynamicHandler2;
        }
        micSeatDynamicHandler.LJIILIIL(kVData);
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
            C668330Q3g c668330Q3g = this.p;
            if (c668330Q3g != null) {
                c668330Q3g.LJIIL(c1483580obJ.LIZIZ);
            }
        }
    }

    public C667960Q1v(ViewGroup mLinkRootView, Long l) {
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        this.a = mLinkRootView;
        this.b = l;
        this.q = new CompositeDisposable();
        this.s = new ArrayList();
    }

    @Override // X.InterfaceC314510CEk
    public final void Z0(String bizId, InterfaceC668180Q2r callback) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BasicDynamicHandler basicDynamicHandler = this.c;
        if (basicDynamicHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicHandler");
            basicDynamicHandler = null;
        }
        basicDynamicHandler.getClass();
        basicDynamicHandler.LJI.put(bizId, callback);
    }

    public final void Ig(C664430Pv4 event, boolean z) {
        long jLJFF;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ;
        IRoom empty_iroom;
        Integer numLJI;
        C664030PuQ c664030PuQ;
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject jsonObjectLIZ = event.LIZ();
        if (jsonObjectLIZ == null) {
            return;
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("data", jsonObjectLIZ);
            jsonObject.addProperty("type", event.LIZ);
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
            String str = event.LIZ;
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
            C668330Q3g c668330Q3g = this.p;
            if (c668330Q3g != null) {
                c668330Q3g.LJIILIIL(jsonObject, z);
            }
            Iterator it = ((ArrayList) this.s).iterator();
            while (it.hasNext()) {
                ((InterfaceC668390Q3m) it.next()).sendJsEvent("onLinkmicStatusChange", jsonObject);
            }
            if (!C669130Q6i.LIZ()) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter == null || (empty_iroom = DataCenterMiddlewareExKt.safeRoom(dataCenter)) == null) {
                    empty_iroom = DataCenterMiddlewareExKt.getEMPTY_IROOM();
                }
                if (empty_iroom.isLiveTypeAudio()) {
                    if (C309430Bxq.LJI() != null && ((numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 0)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C0Q9K.c.getClass();
            C0C5R c0c5rLIZ = C0Q9O.LIZ();
            if (c0c5rLIZ != null) {
                c0c5rLIZ.ee(jsonObject, event.LIZ);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew", "udyecha", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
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
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        if (jsonObject != null) {
            jsonObject.addProperty("biz_id", bizId);
        }
        Ig(new C664430Pv4(eventType, null, null, null, jsonObject, null, 94), z);
    }

    @Override // X.InterfaceC314510CEk
    public final C1486630ogE v6(Context context, Uri uri, CommonLifecycle commonLifecycle, long j, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(commonLifecycle, "commonLifecycle");
        return C1486600ogB.LIZ(context, uri, commonLifecycle, j, dataCenter);
    }
}
