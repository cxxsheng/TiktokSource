package com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget;

import X.AbstractC20956016sl;
import X.AbstractC212611182c;
import X.C04YG;
import X.C0C07;
import X.C0PM5;
import X.C1456640ntr;
import X.C14P7;
import X.C1503405np;
import X.C1627510sLS;
import X.C17I5;
import X.C17I8;
import X.C17I9;
import X.C17IF;
import X.C17J1;
import X.C17J9;
import X.C17JH;
import X.C17JQ;
import X.C183P;
import X.C183Q;
import X.C20908016l1;
import X.C20933216p5;
import X.C20990616yL;
import X.C20991116yQ;
import X.C21048117Ie;
import X.C21048817Il;
import X.C21051717Jo;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C294540BZp;
import X.C640880OyB;
import X.C641020OyP;
import X.C671160QEd;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1456630ntq;
import X.InterfaceC1702506eq;
import X.InterfaceC21048517Ii;
import X.InterfaceC21050717Je;
import X.InterfaceC21054117Km;
import X.InterfaceC316240CLb;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveCancelLinkDialog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveWindow;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveWindowManger;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveLinkWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserContent;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.AnchorJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkLeaveResult;
import com.bytedance.android.livesdk.config.LIVESDK_BROADCAST_ANCHOR_LINK_ENABLE_MUTE_SWITCH;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScreenLiveLinkWidget extends C17I9<AnchorLinkUser> implements InterfaceC21054117Km, Observer<KVData> {
    public static final /* synthetic */ int z = 0;
    public final InterfaceC316240CLb h;
    public C0PM5 i;
    public AnchorLinkUserCenter j;
    public ScreenLiveWindowManger k;
    public C21048117Ie l;
    public long n;
    public long p;
    public ScreenLiveCancelLinkDialog q;
    public Runnable r;
    public long s;
    public long u;
    public boolean v;

    /* renamed from: m, reason: collision with root package name */
    public String f5586m = "";
    public final String o = "";

    /* renamed from: t, reason: collision with root package name */
    public int f5587t = 1;
    public final CompositeDisposable w = new CompositeDisposable();
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(4));
    public final C21048817Il y = new C21051717Jo() { // from class: X.17Il
        @Override // X.C21051717Jo, X.C17JX
        public final void LIZJ(int i, List<? extends AnchorLinkUser> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            if (!list.isEmpty()) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                int size = copyOnWriteArrayList.size();
                ScreenLiveLinkWidget screenLiveLinkWidget = this.a;
                if (size > screenLiveLinkWidget.f5587t) {
                    screenLiveLinkWidget.f5587t = copyOnWriteArrayList.size();
                }
            }
            ScreenLiveWindowManger screenLiveWindowManger = this.a.k;
            if (screenLiveWindowManger != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Iterator<ScreenLiveWindow> it = screenLiveWindowManger.LJIIJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (true) {
                        if (it.hasNext()) {
                            ScreenLiveWindow next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            ScreenLiveWindow screenLiveWindow = next;
                            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) list;
                            if (TextUtils.equals(((AnchorLinkUser) copyOnWriteArrayList2.get(i2)).getInteractId(), screenLiveWindow.LJ)) {
                                FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance((FlexModel) copyOnWriteArrayList2.get(i2));
                                Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser");
                                screenLiveWindow.LIZIZ((AnchorLinkUser) flexOriginInstance);
                                break;
                            }
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(this.a.f5586m)) {
                ScreenLiveLinkWidget screenLiveLinkWidget2 = this.a;
                String str = screenLiveLinkWidget2.f5586m;
                screenLiveLinkWidget2.f5586m = str;
                ScreenLiveWindowManger screenLiveWindowManger2 = screenLiveLinkWidget2.k;
                if (screenLiveWindowManger2 != null) {
                    screenLiveWindowManger2.LIZJ(str);
                }
            }
        }
    };

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJFF() {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LLLZL(int i, int i2, String str, Object obj) {
    }

    @Override // X.InterfaceC21054117Km
    public final void LLLZLL(String str, boolean z2) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d383d;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // X.AbstractC316530CMe
    public final int getScene() {
        return 14;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.C17I9, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C17I9
    public final C17J9 Ig() {
        return this.j;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        AnchorLinkUserCenter anchorLinkUserCenter;
        if (this.d && (anchorLinkUserCenter = this.j) != null) {
            anchorLinkUserCenter.onEnterBackground();
        }
        super.onPause();
    }

    public final String th() {
        List<AnchorLinkUser> listLLILZIL;
        String idString;
        ListUserLinkmicContent linkMicContent;
        if (this.v) {
            AnchorLinkUserCenter anchorLinkUserCenter = this.j;
            if (anchorLinkUserCenter == null || (listLLILZIL = anchorLinkUserCenter.LLILZIL()) == null) {
                return null;
            }
            for (AnchorLinkUser anchorLinkUser : listLLILZIL) {
                User user = anchorLinkUser.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (!Intrinsics.areEqual(idString, getRoom().getOwnerUserIdString())) {
                    ListUserContent content = anchorLinkUser.getContent();
                    if (content == null || (linkMicContent = content.getLinkMicContent()) == null) {
                        return null;
                    }
                    return linkMicContent.getGameName();
                }
            }
            return null;
        }
        return getRoom().gameCategoryInfo.LIZJ();
    }

    public final String uh() {
        List<AnchorLinkUser> listLLILZIL;
        String idString;
        ListUserLinkmicContent linkMicContent;
        if (this.v) {
            return getRoom().gameCategoryInfo.LIZJ();
        }
        AnchorLinkUserCenter anchorLinkUserCenter = this.j;
        if (anchorLinkUserCenter == null || (listLLILZIL = anchorLinkUserCenter.LLILZIL()) == null) {
            return null;
        }
        for (AnchorLinkUser anchorLinkUser : listLLILZIL) {
            User user = anchorLinkUser.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(idString, getRoom().getOwnerUserIdString())) {
                ListUserContent content = anchorLinkUser.getContent();
                if (content == null || (linkMicContent = content.getLinkMicContent()) == null) {
                    return null;
                }
                return linkMicContent.getGameName();
            }
        }
        return null;
    }

    @Override // X.C17I9, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        AnchorLinkUserCenter anchorLinkUserCenter;
        String value;
        String str;
        super.onDestroy();
        AnchorLinkUserCenter anchorLinkUserCenter2 = this.j;
        if (anchorLinkUserCenter2 != null) {
            anchorLinkUserCenter2.LLIZ();
        }
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null && interfaceC21048517Ii.isEngineOn()) {
            interfaceC21048517Ii.LJI("");
        }
        if (!this.e) {
            C17I9.Jg(this, "unusual_leave", false, 6);
        }
        if (C17J1.LIZ() > 0 && this.d) {
            HashMap map = new HashMap();
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.dataCenter;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
            if (roomContextLIZ != null) {
                value = roomContextLIZ.tm1().getValue();
            } else {
                value = "connection_panel";
            }
            map.put("enter_from", value);
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.p) / 1000;
            AnchorLinkUserCenter anchorLinkUserCenter3 = this.j;
            if (anchorLinkUserCenter3 != null) {
                Intrinsics.checkNotNull(anchorLinkUserCenter3);
                map.put("anchor_connect_status", String.valueOf(anchorLinkUserCenter3.LLILZ()));
            }
            map.put("diamond", String.valueOf(this.u));
            map.put("connection_time", String.valueOf(jCurrentTimeMillis));
            if (C0C07.LLIL.LIZ().booleanValue()) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("gift_guest_switch_type", str);
            map.put("end_type", "room_close");
            map.put("end_reason", "passive");
            map.put("connection_anchor_cnt", String.valueOf(this.f5587t));
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live";
            c274780Aj3.LJFF = "other";
            iLiveLoggerLIZLLL.sendLog("connection_over", map, c274780Aj3, Room.class);
        }
        C21048117Ie c21048117Ie = this.l;
        if (c21048117Ie == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c21048117Ie = null;
        }
        c21048117Ie.detachView();
        if (!this.d && this.s != 0) {
            HashMap map2 = new HashMap();
            map2.put("watch_connection_duration", String.valueOf((System.currentTimeMillis() - this.s) / 1000));
            map2.put("connection_type", "anchor");
            map2.put("anchor_cnt", String.valueOf(this.f5587t));
            map2.put("anchor_connect_status", String.valueOf(this.f5587t));
            C2359291HGy.LIZLLL().sendLog("livesdk_connection_watch_duration", map2, Room.class);
        }
        if (C17J1.LIZ() == 0 && (anchorLinkUserCenter = this.j) != null) {
            anchorLinkUserCenter.clear(false);
        }
        AnchorLinkUserCenter anchorLinkUserCenter4 = this.j;
        if (anchorLinkUserCenter4 != null) {
            anchorLinkUserCenter4.LIZLLL(this.y);
        }
        ScreenLiveWindowManger screenLiveWindowManger = this.k;
        if (screenLiveWindowManger != null) {
            screenLiveWindowManger.LIZIZ.lambda$put$1("data_first_frame_sei", "");
            screenLiveWindowManger.LJIIJ.clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(screenLiveWindowManger.LIZ);
            screenLiveWindowManger.LIZIZ.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(false, 0));
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("cmd_update_sticker_visible", Boolean.TRUE);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver(this);
        }
        this.w.dispose();
    }

    @Override // X.C17I9, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        AnchorLinkUserCenter linkUserCenter;
        String str;
        Object obj;
        String value;
        String str2;
        String inviteSource;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        C20991116yQ c20991116yQLIZ;
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        LiveData<AbstractC20956016sl> liveDataLIZIZ2;
        AbstractC20956016sl value3;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(4));
        C294540BZp c294540BZp = (C294540BZp) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c294540BZp.b.LIZ(c294540BZp, C294540BZp.c[0])).LIZLLL(this);
        C183Q.LIZ("IScreenLiveLinkService", (C1627510sLS) pairLIZ.getFirst());
        this.w.add((Disposable) pairLIZ.getSecond());
        C21048117Ie c21048117Ie = new C21048117Ie();
        this.l = c21048117Ie;
        c21048117Ie.attachView(this);
        InterfaceC1456630ntq.f2.getClass();
        InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
        String ownerUserIdString = null;
        if (interfaceC1456630ntqLIZ != null) {
            linkUserCenter = interfaceC1456630ntqLIZ.getLinkUserCenter();
        } else {
            linkUserCenter = null;
        }
        this.j = linkUserCenter;
        if (linkUserCenter != null) {
            linkUserCenter.LJ(this.y);
        }
        this.dataCenter.observe("data_pk_renderview_width", this);
        C17I8.LIZ.getClass();
        C20991116yQ c20991116yQLIZ2 = C17I5.LIZ();
        if (c20991116yQLIZ2 != null && (liveDataLIZIZ2 = c20991116yQLIZ2.LIZIZ()) != null && (value3 = liveDataLIZIZ2.getValue()) != null) {
            str = value3.LJ;
        } else {
            str = null;
        }
        this.i = new C0PM5(str);
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.RelativeLayout");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        ScreenLiveWindowManger screenLiveWindowManger = new ScreenLiveWindowManger((RelativeLayout) view, dataCenter, this.j, this.d, this);
        screenLiveWindowManger.LJIILIIL = new ALambdaS980S0100000_43(this, 5);
        this.k = screenLiveWindowManger;
        screenLiveWindowManger.LJIIJJI = (Room) screenLiveWindowManger.LIZIZ.get("data_room", (String) new Room());
        DataCenter dataCenter2 = screenLiveWindowManger.LIZIZ;
        String str3 = "";
        if (dataCenter2 != null) {
            obj = dataCenter2.get("data_first_frame_sei", "");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            C671160QEd c671160QEd = C671160QEd.LIZ;
            c671160QEd.getClass();
            if (((Boolean) C671160QEd.LJIIJ.getValue(c671160QEd, C671160QEd.LIZIZ[8])).booleanValue()) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    screenLiveWindowManger.LIZJ(str4);
                }
            }
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ && !screenLiveWindowManger.LIZLLL && C1503405np.LIZJ()) {
            RelativeLayout relativeLayout = screenLiveWindowManger.LIZ;
            UIUtils.updateLayoutMargin(relativeLayout, -3, -C1503405np.LIZ(relativeLayout.getContext()), -3, -3);
        }
        ScreenLiveWindowManger screenLiveWindowManger2 = this.k;
        if (screenLiveWindowManger2 != null && !TextUtils.isEmpty(this.f5586m)) {
            screenLiveWindowManger2.LIZJ(this.f5586m);
        }
        if (!this.d) {
            AnchorLinkUserCenter anchorLinkUserCenter = this.j;
            if (anchorLinkUserCenter != null) {
                anchorLinkUserCenter.LIZJ(2, "multi_anchor_link_widget_create");
            }
            AnchorLinkUserCenter anchorLinkUserCenter2 = this.j;
            if (anchorLinkUserCenter2 != null) {
                anchorLinkUserCenter2.LLILZ();
            }
            this.s = System.currentTimeMillis();
        } else {
            if (this.k != null && (c20991116yQLIZ = C17I5.LIZ()) != null && (liveDataLIZIZ = c20991116yQLIZ.LIZIZ()) != null) {
                liveDataLIZIZ.getValue();
            }
            this.p = System.currentTimeMillis();
            HashMap map = new HashMap();
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter3 = this.dataCenter;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter3);
            if (roomContextLIZ != null) {
                value = roomContextLIZ.tm1().getValue();
            } else {
                value = "connection_panel";
            }
            map.put("enter_from", value);
            AnchorLinkUserCenter anchorLinkUserCenter3 = this.j;
            if (anchorLinkUserCenter3 != null) {
                int iLLILZ = anchorLinkUserCenter3.LLILZ() + 1;
                map.put("anchor_connect_status", String.valueOf(iLLILZ));
                map.put("connection_anchor_cnt", String.valueOf(iLLILZ));
            }
            map.put("channel_id", String.valueOf(C17J1.LIZ()));
            map.put("anchor_connection_type", "invite");
            map.put("connection_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkConnectionType());
            map.put("is_game_room", "yes");
            String strUh = uh();
            if (strUh == null) {
                strUh = "";
            }
            map.put("inviter_game_name", strUh);
            String strTh = th();
            if (strTh == null) {
                strTh = "";
            }
            map.put("invitee_game_name", strTh);
            map.put("is_transform", "0");
            map.put("from_room_status", "live");
            if (roomContextLIZ != null && (room = roomContextLIZ.getRoom()) != null && (value2 = room.getValue()) != null) {
                map.put("audience_num", String.valueOf(value2.getUserCount()));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_connection_transform", map, Room.class);
            SharedPreferences sp = SPHelper.getSp();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live.key.KEY_LIVE_GAME_ANCHOR_LINK_MUTE");
            Room room2 = getRoom();
            if (room2 != null) {
                ownerUserIdString = room2.getOwnerUserIdString();
            }
            sb.append(ownerUserIdString);
            boolean z2 = sp.getBoolean(StringBuilderCache.release(sb), false);
            InterfaceC1456630ntq interfaceC1456630ntqLIZ2 = C1456640ntr.LIZ();
            if (interfaceC1456630ntqLIZ2 != null && (inviteSource = interfaceC1456630ntqLIZ2.getInviteSource()) != null) {
                str3 = inviteSource;
            }
            Pair[] pairArr = new Pair[2];
            if (z2) {
                str2 = "no_voice";
            } else {
                str2 = "have_voice";
            }
            pairArr[0] = TuplesKt.to("initial_voice_status", str2);
            pairArr[1] = TuplesKt.to("source", str3);
            vh("livesdk_anchor_connection_success", MapsKt__MapsKt.mapOf(pairArr));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.lambda$put$1("cmd_update_sticker_visible", Boolean.FALSE);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1797384049) {
                key.equals("data_pk_renderview_width");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.17Il] */
    public ScreenLiveLinkWidget(InterfaceC316240CLb interfaceC316240CLb) {
        this.h = interfaceC316240CLb;
    }

    @Override // X.InterfaceC20933516p8
    public final void LJL(C641020OyP c641020OyP) {
        LiveCore liveCore;
        String rtmpPushUrl;
        StreamUrl streamUrl;
        C0PM5 c0pm5 = this.i;
        if (c0pm5 != null) {
            c0pm5.LIZLLL = c641020OyP;
        }
        if (c641020OyP != null) {
            c641020OyP.LJJJLL = this.i;
            c641020OyP.LJJJLZIJ = "#322542";
        }
        LiveCore.Builder builder = null;
        if (c641020OyP != null) {
            Room room = getRoom();
            if (room != null && (streamUrl = room.getStreamUrl()) != null) {
                rtmpPushUrl = streamUrl.getRtmpPushUrl();
            } else {
                rtmpPushUrl = null;
            }
            c641020OyP.LJJJLIIL = rtmpPushUrl;
            c641020OyP.LJIIJ(new C640880OyB(272, 480, 15, LivePhotoEditExperiments.DEFAULT));
            c641020OyP.LJIIJJI = Config.Character.ANCHOR;
            c641020OyP.LJJJJZI = 14;
            c641020OyP.LJIIJ = Config.Type.VIDEO;
            c641020OyP.LJIILJJIL = Config.InteractMode.GAME_AUDIO;
            c641020OyP.LJJ = 300;
        }
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null && (liveCore = interfaceC21048517Ii.getLiveCore()) != null) {
            builder = liveCore.getBuilder();
        }
        if (builder != null) {
            C640880OyB c640880OyB = new C640880OyB(builder.getVideoWidth(), builder.getVideoHeight(), builder.getVideoFps(), builder.getVideoBitrate() / 1000);
            if (c641020OyP != null) {
                c641020OyP.LJIIJ(c640880OyB);
            }
        }
        C671160QEd c671160QEd = C671160QEd.LIZ;
        c671160QEd.getClass();
        if (((Boolean) C671160QEd.LJIIJJI.getValue(c671160QEd, C671160QEd.LIZIZ[9])).booleanValue() && c641020OyP != null) {
            c641020OyP.LJJIIZ = true;
            c641020OyP.LJJIIJZLJL = 1000;
        }
    }

    @Override // X.InterfaceC2400371IrA
    public final void onUserJoined(String interactId) {
        AnchorLinkUser anchorLinkUserLLILLL;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (!TextUtils.isEmpty(interactId)) {
            InterfaceC21048517Ii interfaceC21048517Ii = this.c;
            if (interfaceC21048517Ii != null) {
                interfaceC21048517Ii.LJIIJJI(interactId, "");
            }
            ScreenLiveWindowManger screenLiveWindowManger = this.k;
            if (screenLiveWindowManger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserJoin interactId=");
                sb.append(interactId);
                sb.append(", current windows size ");
                sb.append(screenLiveWindowManger.LJIIJ.size());
                ALogger.i("ttlive_anchor", StringBuilderCache.release(sb));
                Context context = screenLiveWindowManger.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ScreenLiveWindow screenLiveWindow = new ScreenLiveWindow(context, screenLiveWindowManger.LIZIZ);
                screenLiveWindow.LJ = interactId;
                AnchorLinkUserCenter anchorLinkUserCenter = screenLiveWindowManger.LIZJ;
                if (anchorLinkUserCenter != null) {
                    anchorLinkUserLLILLL = anchorLinkUserCenter.LLILLL(interactId, false);
                } else {
                    anchorLinkUserLLILLL = null;
                }
                screenLiveWindow.LIZIZ((AnchorLinkUser) ModelXCastToKt.getFlexOriginInstance(anchorLinkUserLLILLL));
                Function2<? super String, ? super Boolean, Unit> function2 = screenLiveWindowManger.LJIILIIL;
                Intrinsics.checkNotNullParameter(function2, "<set-?>");
                screenLiveWindow.LIZJ = function2;
                screenLiveWindow.LIZ(true);
                ScreenLiveWindow screenLiveWindowLIZIZ = screenLiveWindowManger.LIZIZ(interactId);
                if (screenLiveWindowLIZIZ != null) {
                    screenLiveWindowManger.LJIIJ.remove(screenLiveWindowLIZIZ);
                }
                screenLiveWindowManger.LJIIJ.add(screenLiveWindow);
                screenLiveWindowManger.LJ();
            }
            Integer value = LIVESDK_BROADCAST_ANCHOR_LINK_ENABLE_MUTE_SWITCH.INSTANCE.getValue();
            if (value != null && value.intValue() == 1) {
                SharedPreferences sp = SPHelper.getSp();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("live.key.KEY_LIVE_GAME_ANCHOR_LINK_MUTE");
                sb2.append(getRoom().getOwnerUserIdString());
                if (sp.getBoolean(StringBuilderCache.release(sb2), false)) {
                    InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
                    if (interfaceC21048517Ii2 != null) {
                        interfaceC21048517Ii2.setRemoteAudioPlaybackVolume(interactId, 0);
                        return;
                    }
                    return;
                }
            }
            InterfaceC21048517Ii interfaceC21048517Ii3 = this.c;
            if (interfaceC21048517Ii3 == null) {
                return;
            }
            interfaceC21048517Ii3.setRemoteAudioPlaybackVolume(interactId, ((Number) this.x.getValue()).intValue());
        }
    }

    @Override // X.C17I9, X.InterfaceC21047117Hu
    public final void E(C20908016l1 leaveParams, Throwable th) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        Of(leaveParams, null);
    }

    @Override // X.InterfaceC21054117Km
    public final void ES0(Runnable runnable, String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        if (this.d && C17J1.LIZ() > 0) {
            this.r = runnable;
            C17I9.Jg(this, reqSrc, false, 6);
            this.n = C17J1.LIZ();
        } else {
            C17JQ.e2.getClass();
            C17JQ c17jqLIZ = C17JH.LIZ();
            if (c17jqLIZ == null) {
                return;
            }
            c17jqLIZ.ge();
        }
    }

    @Override // X.C17I9
    public final void Lg(String reason, C17IF c17if) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        ScreenLiveCancelLinkDialog screenLiveCancelLinkDialog = this.q;
        if (screenLiveCancelLinkDialog != null && screenLiveCancelLinkDialog.isShowing()) {
            screenLiveCancelLinkDialog.dismiss();
        }
        C17JQ.e2.getClass();
        C17JQ c17jqLIZ = C17JH.LIZ();
        if (c17jqLIZ != null) {
            c17jqLIZ.ge();
        }
    }

    @Override // X.C17I9, X.InterfaceC21047117Hu
    public final void bg(C14P7 joinChannelParams, C941030aUE<AnchorJoinChannelResult> response) {
        String str;
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        AbstractC20956016sl value;
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        Intrinsics.checkNotNullParameter(response, "response");
        super.bg(joinChannelParams, response);
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            InterfaceC316240CLb interfaceC316240CLb = this.h;
            C17I8.LIZ.getClass();
            C20991116yQ c20991116yQLIZ = C17I5.LIZ();
            if (c20991116yQLIZ == null || (liveDataLIZIZ = c20991116yQLIZ.LIZIZ()) == null || (value = liveDataLIZIZ.getValue()) == null || (str = value.LJFF) == null) {
                str = "";
            }
            interfaceC21048517Ii.LJIILJJIL(interfaceC316240CLb, this, str, 14, new C20933216p5(null, 11));
        }
    }

    public final void vh(String str, Map<String, String> map) {
        String ownerUserIdString;
        String idStr;
        HashMap map2 = new HashMap();
        Room room = getRoom();
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map2.put("anchor_id", ownerUserIdString);
        Room room2 = getRoom();
        if (room2 != null) {
            idStr = room2.getIdStr();
        } else {
            idStr = null;
        }
        map2.put("room_id", String.valueOf(idStr));
        map2.put("game_name_lable", String.valueOf(getRoom().gameCategoryInfo.LIZJ()));
        map2.put("live_type", "game");
        if (map != null) {
            map2.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog(str, map2, new Object[0]);
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJJIL(String str, long j) {
        String str2;
        AnchorLinkUser guestInfo;
        InterfaceC21050717Je linkOutManager;
        String idString;
        String secUid;
        if (j != 0) {
            str2 = "rtc_offline_callback_1";
        } else {
            str2 = "rtc_offline_callback_0";
        }
        try {
            ScreenLiveWindowManger screenLiveWindowManger = this.k;
            if (screenLiveWindowManger != null) {
                screenLiveWindowManger.LIZLLL(str);
            }
            AnchorLinkUserCenter anchorLinkUserCenter = this.j;
            if (anchorLinkUserCenter != null && (guestInfo = anchorLinkUserCenter.getGuestInfo("", str)) != null) {
                InterfaceC1456630ntq.f2.getClass();
                InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
                if (interfaceC1456630ntqLIZ != null && (linkOutManager = interfaceC1456630ntqLIZ.getLinkOutManager()) != null) {
                    long jLIZ = C17J1.LIZ();
                    User user = guestInfo.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    User user2 = guestInfo.getUser();
                    if (user2 != null) {
                        secUid = user2.getSecUid();
                    } else {
                        secUid = null;
                    }
                    linkOutManager.LJ(new C20990616yL(14, jLIZ, idString, secUid, str2, (LinkerKickOutContent.KickOutSource) null, 96));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.w.scr35", "ouslea2", "java/lang/Exception", ProfileManager.VERSION);
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJFF("ttlive_anchor", e);
        }
        ScreenLiveCancelLinkDialog screenLiveCancelLinkDialog = this.q;
        if (screenLiveCancelLinkDialog != null && screenLiveCancelLinkDialog.isShowing()) {
            ScreenLiveCancelLinkDialog screenLiveCancelLinkDialog2 = this.q;
            if (screenLiveCancelLinkDialog2 != null) {
                screenLiveCancelLinkDialog2.dismiss();
            }
            this.q = null;
        }
    }

    @Override // X.C17I9, X.InterfaceC21047117Hu
    public final void Of(C20908016l1 leaveParams, C941030aUE<LinkLeaveResult> c941030aUE) {
        long diamondCount;
        String value;
        String str;
        Integer numValueOf;
        LinkLeaveResult linkLeaveResult;
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        if (c941030aUE != null && (linkLeaveResult = c941030aUE.data) != null) {
            diamondCount = linkLeaveResult.getDiamondCount();
        } else {
            diamondCount = 0;
        }
        this.u = diamondCount;
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.p) / 1000;
        HashMap map = new HashMap();
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
        if (roomContextLIZ != null) {
            value = roomContextLIZ.tm1().getValue();
        } else {
            value = "connection_panel";
        }
        map.put("enter_from", value);
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            AnchorLinkUserCenter anchorLinkUserCenter = this.j;
            if (anchorLinkUserCenter != null) {
                numValueOf = Integer.valueOf(anchorLinkUserCenter.LLILZ());
            } else {
                numValueOf = null;
            }
            map.put("anchor_connect_status", String.valueOf(numValueOf));
        }
        map.put("channel_id", String.valueOf(this.n));
        map.put("connection_time", String.valueOf(jCurrentTimeMillis));
        if (C0C07.LLIL.LIZ().booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("gift_guest_switch_type", str);
        map.put("diamond", String.valueOf(this.u));
        map.put("end_type", "disconnect");
        map.put("invitee_list", this.o);
        map.put("end_reason", "passive");
        map.put("connection_anchor_cnt", String.valueOf(this.f5587t));
        map.put("is_npk", "0");
        map.put("pk_cnt", "0");
        map.put("pk_n_cnt", "0");
        map.put("room_status", "connection");
        map.put("connection_type", "game_anchor_connection");
        map.put("is_game_room", "yes");
        String strUh = uh();
        String str2 = "";
        if (strUh == null) {
            strUh = "";
        }
        map.put("inviter_game_name", strUh);
        String strTh = th();
        if (strTh != null) {
            str2 = strTh;
        }
        map.put("invitee_game_name", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_over", map, Room.class);
        Runnable runnable = this.r;
        if (runnable != null) {
            runnable.run();
        }
        this.r = null;
        super.Of(leaveParams, c941030aUE);
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        int i;
        if (strArr == null || iArr == null || strArr.length != iArr.length) {
            return;
        }
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (zArr != null && zArr[i2]) {
                i = iArr[i2];
            } else {
                i = 0;
            }
            ScreenLiveWindowManger screenLiveWindowManger = this.k;
            if (screenLiveWindowManger != null) {
                String interactId = strArr[i2];
                int volumeState = VolumeAnimUtils.getVolumeState(i, true);
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                ScreenLiveWindow screenLiveWindowLIZIZ = screenLiveWindowManger.LIZIZ(interactId);
                if (screenLiveWindowLIZIZ != null) {
                    screenLiveWindowLIZIZ.LIZJ(volumeState);
                }
            }
            C0PM5 c0pm5 = this.i;
            if (c0pm5 != null) {
                String interactId2 = strArr[i2];
                int volumeState2 = VolumeAnimUtils.getVolumeState(i, true);
                Intrinsics.checkNotNullParameter(interactId2, "interactId");
                c0pm5.LIZJ.put(interactId2, Integer.valueOf(volumeState2));
            }
        }
    }
}
