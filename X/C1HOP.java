package X;

import Y.AObserverS277S0100000_51;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.gamesticker.layoutstrategy.LiveGameStickerLayoutStrategy;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.message.GameRoomStickerOprMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOrientation;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HOP extends LiveRecyclableWidget {
    public final Fragment a;
    public final View b;
    public final long c;
    public final Bundle d;
    public C1HOU e;
    public LiveGameStickerLayoutStrategy f;
    public IMessageManager g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public GameStickerOrientation l;

    /* renamed from: m, reason: collision with root package name */
    public Room f4982m;
    public boolean n;
    public Boolean o;
    public final AObserverS277S0100000_51 p;
    public final AObserverS277S0100000_51 q;
    public final C1HOQ r;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c15;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String Lg() {
        return String.valueOf(this.c);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        uh("onUnload");
        Ah();
        C2182191ALu.LIZ.LIZLLL(Lg());
    }

    public final void Jg() {
        Set<Integer> setEmptySet;
        uh("view proxy attach");
        C1HOV c1hov = C1HOV.LIZ;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C1HOU c1houLIZJ = c1hov.LIZJ(context, Lg(), GameStickerScene.ENTER);
        this.e = c1houLIZJ;
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        c1houLIZJ.LJIIL((ViewGroup) view);
        Room room = this.f4982m;
        if (room == null || (setEmptySet = room.getGameStickerTypes()) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        Set<Integer> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(setEmptySet);
        mutableSet.addAll(C529270KiY.LIZ.LIZIZ(Lg()));
        C1HOU c1hou = this.e;
        if (c1hou != null) {
            c1hou.LJIILIIL = !mutableSet.isEmpty();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append(" stickerTypes:");
        sb.append(mutableSet);
        ALogger.i("LiveGameStickerWidgetV2", StringBuilderCache.release(sb));
        Ig(mutableSet);
    }

    public final void Ah() {
        MutableLiveData<String> seiUpdate;
        uh("unLoadSticker");
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(this.c, false);
        if (iLivePlayerClientCurPlayer != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeSeiObserver ");
            sb.append(this.h);
            uh(StringBuilderCache.release(sb));
            this.h = false;
            IRoomEventHub eventHub = iLivePlayerClientCurPlayer.getEventHub();
            if (eventHub != null && (seiUpdate = eventHub.getSeiUpdate()) != null) {
                seiUpdate.removeObserver(this.q);
            }
            this.k = false;
            uh("removePlayerFirstFrameObserver");
            iLivePlayerClientCurPlayer.getEventHub().getFirstFrame().removeObserver(this.p);
        }
        uh("detachLayoutStrategy");
        LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = this.f;
        if (liveGameStickerLayoutStrategy != null) {
            liveGameStickerLayoutStrategy.LIZ("detach");
            ((C2361231HOk) liveGameStickerLayoutStrategy.LJ.getValue()).LIZIZ();
            ((C2361271HOo) liveGameStickerLayoutStrategy.LJFF.getValue()).LIZIZ();
        }
        this.f = null;
        C1HOU c1hou = this.e;
        if (c1hou != null) {
            c1hou.LJI();
        }
        C1HOU c1hou2 = this.e;
        if (c1hou2 != null) {
            c1hou2.detachView();
        }
        this.e = null;
        uh("view proxy detach");
    }

    public final void th() {
        C1HOU c1hou;
        Fragment fragment;
        if (this.e == null) {
            Jg();
        }
        if (!this.n && (fragment = this.a) != null) {
            C1HOV.LIZ.LJ(fragment, this, GameStickerScene.ENTER);
            this.n = true;
        }
        C1HOU c1hou2 = this.e;
        if (c1hou2 != null) {
            String strName = this.l.name();
            Room room = this.f4982m;
            GameStickerOrientation gameStickerOrientation = this.l;
            long jCurrentTimeMillis = this.d.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L);
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            c1hou2.LJII(strName, room, gameStickerOrientation, jCurrentTimeMillis);
        }
        uh("loadSticker");
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(this.c, false);
        if (iLivePlayerClientCurPlayer != null) {
            if (this.f == null && (c1hou = this.e) != null) {
                uh("attachLayoutStrategy");
                LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = new LiveGameStickerLayoutStrategy(this.c, this, iLivePlayerClientCurPlayer, this.dataCenter);
                this.f = liveGameStickerLayoutStrategy;
                liveGameStickerLayoutStrategy.LJIIIZ = c1hou;
                liveGameStickerLayoutStrategy.LIZ("attach");
            }
            if (!this.k) {
                uh("observePlayerFirstFrame");
                this.k = true;
                C1HOU c1hou3 = this.e;
                if (c1hou3 != null) {
                    c1hou3.LJFF(Intrinsics.areEqual(iLivePlayerClientCurPlayer.getEventHub().getFirstFrame().getValue(), Boolean.TRUE));
                }
                iLivePlayerClientCurPlayer.getEventHub().getFirstFrame().observe(this, this.p);
            }
            vh(iLivePlayerClientCurPlayer);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        uh("onLoad");
        this.j = false;
        this.i = false;
        this.k = false;
        Jg();
    }

    public final void uh(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append(" live ");
        sb.append(str);
        ALogger.d("LiveGameStickerWidgetV2", StringBuilderCache.release(sb));
    }

    public final void zh(long j) {
        if (j != this.c) {
            return;
        }
        uh("onExitRoom");
        this.j = false;
        this.n = false;
        this.o = null;
        Ah();
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this.r);
        }
    }

    public final void Ig(Set<Integer> set) {
        C1HOU c1hou;
        C529270KiY.LIZ.LIZ(Lg(), set);
        if (!set.isEmpty() && (c1hou = this.e) != null && !c1hou.LJIJJLI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("obtain task and bind task ");
            sb.append(set);
            uh(StringBuilderCache.release(sb));
            InterfaceC2182201ALv interfaceC2182201ALvLIZJ = C2182191ALu.LIZ.LIZJ(GameStickerScene.ENTER, Lg(), set);
            C1HOU c1hou2 = this.e;
            if (c1hou2 != null) {
                c1hou2.LIZ(interfaceC2182201ALvLIZJ);
            }
        }
    }

    public final void Kg(boolean z) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.y2__res_0x7f0aa367);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.tk6);
        if (Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent()) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() instanceof ViewGroup)) {
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (z) {
                i = iIndexOfChild + 1;
            } else {
                i = iIndexOfChild - 1;
            }
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeStickerViewIndex isPortrait:");
            sb.append(z);
            sb.append(", player Index:");
            sb.append(iIndexOfChild);
            sb.append(" sticker Index:");
            sb.append(i);
            uh(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        PadOrientation value;
        boolean z;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        super.onConfigurationChanged(configuration);
        if (this.o != null && this.f4982m != null) {
            if (PadConfigUtils.LIZJ()) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162704ZyMm1 = roomContextLIZLLL.mm1()) != null) {
                    value = interfaceC1162704ZyMm1.getValue();
                } else {
                    value = null;
                }
                if (value == PadOrientation.PORTRAIT) {
                    z = true;
                } else {
                    z = false;
                }
                Room room = this.f4982m;
                Intrinsics.checkNotNull(room);
                wh(room, "system", z);
                return;
            }
            if (FoldScreenUtils.LJFF()) {
                Boolean bool = this.o;
                Intrinsics.checkNotNull(bool);
                boolean zBooleanValue = bool.booleanValue();
                Room room2 = this.f4982m;
                Intrinsics.checkNotNull(room2);
                wh(room2, "system", zBooleanValue);
                return;
            }
            Boolean bool2 = this.o;
            Intrinsics.checkNotNull(bool2);
            boolean zBooleanValue2 = bool2.booleanValue();
            Room room3 = this.f4982m;
            Intrinsics.checkNotNull(room3);
            wh(room3, "system", zBooleanValue2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vh(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r5) {
        /*
            r4 = this;
            boolean r0 = r4.h
            if (r0 != 0) goto L60
            boolean r0 = r4.j
            if (r0 == 0) goto L60
            X.0KiY r1 = X.C529270KiY.LIZ
            java.lang.String r0 = r4.Lg()
            java.util.Set r0 = r1.LIZIZ(r0)
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != 0) goto L1f
            boolean r0 = r4.i
            if (r0 == 0) goto L60
        L1f:
            if (r5 == 0) goto L61
            com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub r0 = r5.getEventHub()
            if (r0 == 0) goto L61
            androidx.lifecycle.MutableLiveData r3 = r0.getSeiUpdate()
            if (r3 == 0) goto L62
        L2d:
            r4.h = r1
            X.1ALu r2 = X.C2182191ALu.LIZ
            java.lang.String r1 = r4.Lg()
            if (r3 == 0) goto L3f
            java.lang.Object r0 = r3.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L41
        L3f:
            java.lang.String r0 = ""
        L41:
            r2.LIZIZ(r1, r0)
            if (r3 == 0) goto L4b
            Y.AObserverS277S0100000_51 r0 = r4.q
            r3.observe(r4, r0)
        L4b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "observeSei "
            r1.append(r0)
            boolean r0 = r4.h
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.uh(r0)
        L60:
            return
        L61:
            r3 = 0
        L62:
            r1 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HOP.vh(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient):void");
    }

    public final void xh(Room room) {
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(room, "room");
        uh("onEnterRoom");
        this.j = true;
        this.f4982m = room;
        th();
        Set<Integer> gameStickerTypes = room.getGameStickerTypes();
        if (gameStickerTypes == null) {
            gameStickerTypes = SetsKt__SetsKt.emptySet();
        }
        Ig(gameStickerTypes);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        } else {
            value = null;
        }
        this.g = value;
        if (value != null) {
            value.addMessageListener(MessageType.GAME_ROOM_STICKER_OPR_MESSAGE.getIntType(), this.r);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_message_manager", new AObserverS277S0100000_51(this, 23));
        }
    }

    public final void wh(Room room, String source, boolean z) {
        GameStickerOrientation gameStickerOrientation;
        GameStickerOrientation gameStickerOrientation2;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            uh("on " + source + " ConfigurationChanged isPortrait:" + z);
            this.f4982m = room;
            if (Intrinsics.areEqual(source, "interact")) {
                this.o = Boolean.valueOf(z);
            }
            Kg(z);
            if (!z) {
                gameStickerOrientation = GameStickerOrientation.LANDSCAPE;
            } else {
                gameStickerOrientation = GameStickerOrientation.VERTICAL;
            }
            this.l = gameStickerOrientation;
            th();
            this.j = true;
            C1HOU c1hou = this.e;
            if (c1hou != null) {
                int i = !z ? 1 : 0;
                if (i != 0) {
                    gameStickerOrientation2 = GameStickerOrientation.LANDSCAPE;
                } else {
                    gameStickerOrientation2 = GameStickerOrientation.VERTICAL;
                }
                c1hou.LJIIJ = gameStickerOrientation2;
                C1HOW c1how = c1hou.LJFF;
                if (c1how != null) {
                    c1how.LIZ(i);
                }
            }
            LiveGameStickerLayoutStrategy liveGameStickerLayoutStrategy = this.f;
            if (liveGameStickerLayoutStrategy != null) {
                liveGameStickerLayoutStrategy.LIZIZ(z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.LiveGameStickerWidgetV2", "ocon22cha1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveGameStickerWidgetV2", "onConfigurationChanged", e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1HOQ] */
    public C1HOP(Fragment fragment, View rootView, long j, Bundle args) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(args, "args");
        this.a = fragment;
        this.b = rootView;
        this.c = j;
        this.d = args;
        this.l = GameStickerOrientation.VERTICAL;
        this.p = new AObserverS277S0100000_51(this, 24);
        this.q = new AObserverS277S0100000_51(this, 25);
        this.r = new OnMessageListener() { // from class: X.1HOQ
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                if (iMessage != null && (iMessage instanceof GameRoomStickerOprMessage)) {
                    GameRoomStickerOprMessage gameRoomStickerOprMessage = (GameRoomStickerOprMessage) iMessage;
                    long j2 = gameRoomStickerOprMessage.baseMessage.roomId;
                    C1HOP c1hop = this.a;
                    if (j2 == c1hop.c) {
                        c1hop.uh("onMessage");
                        C1HOP c1hop2 = this.a;
                        c1hop2.i = true;
                        c1hop2.vh(LivePlatformPlayerManager.curPlayer(c1hop2.c, false));
                        this.a.Ig(SetsKt__SetsJVMKt.setOf(Integer.valueOf(gameRoomStickerOprMessage.getStickerType())));
                        C2182191ALu.LIZ.LIZ(this.a.Lg(), gameRoomStickerOprMessage);
                    }
                }
            }
        };
    }
}
