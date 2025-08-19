package X;

import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.InteractGameService;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.common.ui.GameExitConformDialog;
import com.bytedance.android.live.broadcastgame.opengame.test.OpenGameTestHelper;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget.GameHonorEffectWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0o6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464660o6n implements InterfaceC1464850o76 {
    public WeakReference<AbstractC1464670o6o> LIZ;
    public final TransmitHandler LIZIZ;
    public final RunnableC1464680o6p LIZJ;

    @Override // X.InterfaceC1464850o76
    public final void LIZ() {
        AbstractC1464670o6o abstractC1464670o6o;
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
            abstractC1464670o6o.Jg();
        }
    }

    @Override // X.InterfaceC1464850o76
    public final void LIZIZ() {
        AbstractC1464670o6o abstractC1464670o6o;
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
            abstractC1464670o6o.vh();
        }
    }

    @Override // X.InterfaceC1464850o76
    public final void stopGameCastToAudience() {
        AbstractC1464670o6o abstractC1464670o6o;
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
            abstractC1464670o6o.xh();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0o6p] */
    public C1464660o6n() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameAnchorService_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new Runnable() { // from class: X.0o6p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1464670o6o abstractC1464670o6o;
                this.a.LIZJ(1, "key_game_in_cast", null, true);
                WeakReference<AbstractC1464670o6o> weakReference = this.a.LIZ;
                if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
                    abstractC1464670o6o.th();
                }
            }
        };
    }

    @Override // X.InterfaceC1464850o76
    public final String getGameCategory() {
        AbstractC1464670o6o abstractC1464670o6o;
        String strIg;
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference == null || (abstractC1464670o6o = weakReference.get()) == null || (strIg = abstractC1464670o6o.Ig()) == null) {
            return "";
        }
        return strIg;
    }

    @Override // X.InterfaceC1464850o76
    public final boolean isPlayingGame() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162204ZtGl1 = c1462970o44LIZ.gl1()) != null) {
            return interfaceC1162204ZtGl1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1464850o76
    public final C1463530o4y getCurrentPlayingGame() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ.q.LIZ(c1462970o44LIZ, C1462970o44.Q[0])) != null) {
            return (C1463530o4y) interfaceC1162304Zu.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1464850o76
    public final C1860307Ag getLiveOpenFeatureSceneFilter(DataCenter dataCenter) {
        C1860307Ag c1860307Ag = new C1860307Ag();
        c1860307Ag.LIZ = dataCenter;
        return c1860307Ag;
    }

    @Override // X.InterfaceC1464850o76
    public final void notifyStopLinkCastResult(boolean z) {
        AbstractC1464670o6o abstractC1464670o6o;
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
            abstractC1464670o6o.Lg(z);
        }
    }

    @Override // X.InterfaceC1464850o76
    public final void stopRunningPlugin(String reason) {
        AbstractC1464670o6o abstractC1464670o6o;
        Intrinsics.checkNotNullParameter(reason, "reason");
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
            abstractC1464670o6o.wh(reason);
        }
    }

    @Override // X.InterfaceC1464850o76
    public final boolean isPlayingGame(InteractID gameType) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1463530o4y c1463530o4y;
        Intrinsics.checkNotNullParameter(gameType, "gameType");
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ.q.LIZ(c1462970o44LIZ, C1462970o44.Q[0])) == null || (c1463530o4y = (C1463530o4y) interfaceC1162304Zu.getValue()) == null || c1463530o4y.a != gameType.getValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1464850o76
    public final GameExitConformDialog getGameExitConformDialog(Context context, String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        return new GameExitConformDialog(context, from);
    }

    @Override // X.InterfaceC1464850o76
    public final void sendGameSeiData(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ(-1, key, str, true);
    }

    @Override // X.InterfaceC1464850o76
    public final void sendGameCastStatusSEI(boolean z, JSONObject jSONObject) {
        Object objCreateFailure;
        Iterator<String> itKeys;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key_game_in_cast", z);
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.int4.GameSeiUtil", "createGameCastStatusSeiData", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGameCastStatusSEI, inCast: ");
        sb.append(z);
        sb.append(", data: ");
        sb.append(str);
        ALogger.i("GameAnchorService", StringBuilderCache.release(sb));
        if (z) {
            QmiHandler.removeCallbacks2(this.LIZIZ, this.LIZJ);
            LIZJ(-1, "key_game_in_cast", str, true);
        } else {
            LIZJ(1, "key_game_in_cast", null, false);
            LIZJ(-1, "key_game_in_cast", str, true);
            this.LIZIZ.postDelayed(this.LIZJ, 5000L);
        }
    }

    @Override // X.InterfaceC1464850o76
    public final void sendServerMergeCastStatusSEI(boolean z, JSONObject jSONObject) {
        Object objCreateFailure;
        Iterator<String> itKeys;
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("key_game_in_cast", z);
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject3.put(next, jSONObject.get(next));
                }
            }
            jSONObject2.put("key_game_in_cast", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            jSONObject2.put("source", "TTLiveSDK_Android");
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.int4.GameSeiUtil", "createGameCastStatusSeiJsonObject", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendServerMergeCastStatusSEI, inCast: ");
        sb.append(z);
        sb.append(", data: ");
        sb.append(str);
        ALogger.i("GameAnchorService", StringBuilderCache.release(sb));
        if (z) {
            QmiHandler.removeCallbacks2(this.LIZIZ, this.LIZJ);
            LIZJ(-1, "key_game_in_cast", str, true);
        } else {
            LIZJ(1, "key_game_in_cast", null, false);
            LIZJ(-1, "key_game_in_cast", str, true);
            this.LIZIZ.postDelayed(this.LIZJ, 5000L);
        }
    }

    @Override // X.InterfaceC1464850o76
    public final void notifyStartLinkCastResult(boolean z, Surface surface, int i) {
        AbstractC1464670o6o abstractC1464670o6o;
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
            abstractC1464670o6o.Kg(z, surface, i);
        }
    }

    public final void LIZJ(int i, String str, String str2, boolean z) {
        AbstractC1464670o6o abstractC1464670o6o;
        WeakReference<AbstractC1464670o6o> weakReference = this.LIZ;
        if (weakReference != null && (abstractC1464670o6o = weakReference.get()) != null) {
            abstractC1464670o6o.uh(i, str, str2, z);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0o6w, java.lang.Object] */
    @Override // X.InterfaceC1464850o76
    public final C1464750o6w getAnchorGameWidget(InterfaceC639450Ovs interfaceC639450Ovs, Room room, Fragment fragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        ?? r1 = new AbstractC1464670o6o(interfaceC639450Ovs, room, fragment, fragmentManager) { // from class: X.0o6w
            public InterfaceC639450Ovs a;
            public final Room b;
            public final FragmentManager c;
            public InterfaceC1464850o76 d;
            public InterfaceC1464820o73 e;
            public InterfaceC1464800o71 f;
            public InterfaceC1464810o72 g;
            public C1464780o6z h;
            public InterfaceC1464760o6x i;
            public final CompositeDisposable j;

            @Override // com.bytedance.ies.sdk.widgets.Widget
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d37aa;
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onInit(Object[] objArr) {
            }

            @Override // X.AbstractC1464670o6o, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.AbstractC1464670o6o
            public final void Jg() {
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x != null) {
                    interfaceC1464760o6x.LJIIL();
                }
            }

            @Override // X.AbstractC1464670o6o
            public final void xh() {
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x != null) {
                    interfaceC1464760o6x.stopGameCastToAudience();
                }
            }

            @Override // X.AbstractC1464670o6o
            public final String Ig() {
                String gameCategory;
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x == null || (gameCategory = interfaceC1464760o6x.getGameCategory()) == null) {
                    return "";
                }
                return gameCategory;
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onPause() {
                super.onPause();
                C1465660o8P.LIZIZ.LIZ(true);
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onResume() {
                super.onResume();
                C1465660o8P.LIZIZ.LIZ(false);
            }

            @Override // X.AbstractC1464670o6o
            public final void vh() {
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x != null) {
                    interfaceC1464760o6x.LIZLLL(null, null);
                }
            }

            @Override // X.AbstractC1464670o6o
            public final void th() {
                InterfaceC639450Ovs interfaceC639450Ovs2;
                C1464780o6z c1464780o6z = this.h;
                if (c1464780o6z != null && (interfaceC639450Ovs2 = c1464780o6z.a) != null) {
                    interfaceC639450Ovs2.addSeiField("key_game_in_cast", null, 1, true, true);
                }
            }

            public final InterfaceC639450Ovs Ah() {
                InterfaceC639450Ovs value;
                InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                if (this.a == null) {
                    if (DataCenterExtensionsKt.isBroadcastScreenRecord(this.dataCenter)) {
                        value = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getRecordLiveStream(this.context);
                    } else {
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
                        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null) {
                            value = liveStream.getValue();
                        } else {
                            value = null;
                        }
                    }
                    this.a = value;
                }
                return this.a;
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onUnload() {
                List<Widget> list;
                WidgetManager widgetManager = this.subWidgetManager;
                if (widgetManager != null && (list = widgetManager.widgets) != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        widgetManager.unload((Widget) it.next());
                    }
                }
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x != null) {
                    interfaceC1464760o6x.onDestroy();
                }
                InterfaceC1464800o71 interfaceC1464800o71 = this.f;
                if (interfaceC1464800o71 != null) {
                    interfaceC1464800o71.release();
                }
                InterfaceC1464810o72 interfaceC1464810o72 = this.g;
                if (interfaceC1464810o72 != null) {
                    interfaceC1464810o72.release();
                }
                this.j.dispose();
            }

            public final void zh() {
                enableSubWidgetManager();
                if (Ah() != null && isScreenPortrait()) {
                    this.subWidgetManager.load(new C1464250o68(this.i));
                    if (LiveFlavorUtils.isDouyin) {
                        this.h = new C1464780o6z(Ah());
                        this.subWidgetManager.load(this.h);
                        InterfaceC639450Ovs interfaceC639450OvsAh = Ah();
                        if (interfaceC639450OvsAh != null) {
                            WidgetManager widgetManager = this.subWidgetManager;
                            this.b.getId();
                            widgetManager.load(R.id.hjq, new C1438930nRI(interfaceC639450OvsAh, this.c));
                        }
                    }
                }
            }

            @Override // X.AbstractC1464670o6o
            public final void Lg(boolean z) {
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x != null) {
                    interfaceC1464760o6x.LIZJ(z);
                }
            }

            @Override // X.AbstractC1464670o6o
            public final void wh(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x != null) {
                    interfaceC1464760o6x.LIZIZ(reason);
                }
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onLoad(Object[] objArr) {
                C1465000o7L c1465000o7LLIZJ;
                OpenGameTestHelper openGameTestHelperLJFF;
                InterfaceC639450Ovs interfaceC639450OvsAh = Ah();
                if (interfaceC639450OvsAh != null) {
                    InterfaceC1464820o73 interfaceC1464820o73 = this.e;
                    C1465820o8f c1465820o8fLJ = null;
                    if (interfaceC1464820o73 != null) {
                        Context context = this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        DataCenter dataCenter = this.dataCenter;
                        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                        long id = this.b.getId();
                        ViewGroup containerView = this.containerView;
                        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
                        c1465000o7LLIZJ = interfaceC1464820o73.LIZJ(interfaceC639450OvsAh, context, dataCenter, id, containerView);
                    } else {
                        c1465000o7LLIZJ = null;
                    }
                    this.i = c1465000o7LLIZJ;
                    String channel = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("当前channel = [");
                    sb.append(channel);
                    sb.append(']');
                    ALogger.d("AnchorGameWidget", StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(channel);
                    if (StringsKt__StringsKt.contains$default((CharSequence) channel, (CharSequence) "lark_inhouse", false, 2, (Object) null)) {
                        InterfaceC1464820o73 interfaceC1464820o732 = this.e;
                        if (interfaceC1464820o732 != null) {
                            openGameTestHelperLJFF = interfaceC1464820o732.LJFF();
                        } else {
                            openGameTestHelperLJFF = null;
                        }
                        this.f = openGameTestHelperLJFF;
                        if (openGameTestHelperLJFF != null) {
                            openGameTestHelperLJFF.LIZ(this.context, this.containerView);
                        }
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) channel, (CharSequence) "live_open_platform", false, 2, (Object) null)) {
                        InterfaceC1464820o73 interfaceC1464820o733 = this.e;
                        if (interfaceC1464820o733 != null) {
                            c1465820o8fLJ = interfaceC1464820o733.LJ();
                        }
                        this.g = c1465820o8fLJ;
                        if (c1465820o8fLJ != null) {
                            c1465820o8fLJ.LIZ(this.context, this.containerView);
                        }
                    }
                }
                enableSubWidgetManager();
                this.subWidgetManager.load(R.id.sk6, new GameHonorEffectWidget());
                if (DataCenterExtensionsKt.isBroadcastAudio(this.dataCenter) || DataCenterExtensionsKt.isBroadcastVideo(this.dataCenter)) {
                    zh();
                } else if (DataCenterExtensionsKt.isBroadcastScreenRecord(this.dataCenter)) {
                    enableSubWidgetManager();
                    this.subWidgetManager.load(new C1464250o68(this.i));
                    this.h = new C1464780o6z(Ah());
                    this.subWidgetManager.load(this.h);
                }
                C1465660o8P c1465660o8P = C1465660o8P.LIZIZ;
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                c1465660o8P.LJIIJJI(context2);
            }

            @Override // X.AbstractC1464670o6o
            public final void Kg(boolean z, Surface surface, int i) {
                InterfaceC1464760o6x interfaceC1464760o6x = this.i;
                if (interfaceC1464760o6x != null) {
                    interfaceC1464760o6x.notifyStartLinkCastResult(z, surface, i);
                }
            }

            @Override // X.AbstractC1464670o6o
            public final void uh(int i, String key, String str, boolean z) {
                InterfaceC639450Ovs interfaceC639450Ovs2;
                Intrinsics.checkNotNullParameter(key, "key");
                C1464780o6z c1464780o6z = this.h;
                if (c1464780o6z != null && (interfaceC639450Ovs2 = c1464780o6z.a) != null) {
                    interfaceC639450Ovs2.addSeiField(key, str, i, z, true);
                }
            }

            {
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
                this.a = interfaceC639450Ovs;
                this.b = room;
                this.c = fragmentManager;
                this.j = new CompositeDisposable();
                InteractGameService.Companion.getClass();
                C1464710o6s c1464710o6s = (C1464710o6s) InteractGameService.diComponent;
                c1464710o6s.getClass();
                C1464710o6s c1464710o6s2 = c1464710o6s.LIZ;
                this.d = c1464710o6s2.LIZIZ.get();
                this.e = c1464710o6s2.LIZLLL.get();
            }
        };
        this.LIZ = new WeakReference<>(r1);
        return r1;
    }

    @Override // X.InterfaceC1464850o76
    public final void tryGetSwitchGameConfirmDialog(C1463530o4y gameItem, Context context, DataCenter dataCenter, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        C1460330nzo.LIZ(gameItem, context, dataCenter, onSuccess, onFail);
    }
}
