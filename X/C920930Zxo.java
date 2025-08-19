package X;

import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.LiveRoomDurationRetrieveLogger;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.community.LivesdkLivePlayEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920930Zxo implements C04MP {
    public static final /* synthetic */ int LJIJ = 0;
    public final Bundle LIZ;
    public final RoomSession LIZIZ;
    public final WeakReference<Context> LIZJ;
    public final C920040ZwN LIZLLL;
    public Room LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public final C910520Zh1 LJIIJJI;
    public final LivesdkLivePlayEvent LJIIL;
    public final C920940Zxp LJIILIIL;
    public final C920920Zxn LJIILJJIL;
    public final C920970Zxs LJIILL;
    public final C920960Zxr LJIILLIIL;
    public final ArrayList<AbsLiveRoomLoggerEvent> LJIIZILJ;

    @Override // X.C04R9
    public final long LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.C04MP
    public final C920040ZwN LJ() {
        return this.LIZLLL;
    }

    @Override // X.C04MP
    public final boolean LJIJJLI() {
        return this.LJII;
    }

    @Override // X.C04MP
    public final String getPreviousPage() {
        return this.LJFF;
    }

    @Override // X.C04R9
    public final void LJIIIZ() {
        this.LJIILJJIL.LJIILJJIL();
    }

    @Override // X.C04MP
    public final C789810Uro LJJIIJ() {
        return this.LJIILJJIL.LJIILL;
    }

    @Override // X.C04MP
    public final void destory() {
        LJJIIZ(C921100Zy5.LIZ);
    }

    @Override // X.C04MP
    public final String LJII() {
        return this.LIZIZ.LJFF.getEnterMerge();
    }

    @Override // X.C04MP
    public final String LJIIL() {
        return this.LIZIZ.LJFF.getEnterFromRecommend();
    }

    @Override // X.C04MP
    public final String LJIIZILJ() {
        return this.LIZIZ.LJFF.getEnterLiveSource();
    }

    @Override // X.C04MP
    public final String LJJIFFI() {
        Bundle bundle = this.LIZ;
        if (bundle == null) {
            return null;
        }
        return bundle.getString("live.intent.extra.ROOM_LABELS", null);
    }

    @Override // X.C04MP
    public final String getEnterMethod() {
        return this.LIZIZ.LJFF.getEnterMethod();
    }

    @Override // X.C04MP
    public final String getEnterType() {
        return this.LIZIZ.LJFF.getEnterType();
    }

    @Override // X.C04MP
    public final void LJIJ() {
        C920920Zxn c920920Zxn = this.LJIILJJIL;
        c920920Zxn.LJ = false;
        if (c920920Zxn.LJFF > 0) {
            c920920Zxn.LJI += SystemClock.elapsedRealtime() - c920920Zxn.LJFF;
        }
        c920920Zxn.LJFF = -1L;
    }

    @Override // X.C04MP
    public final void LJIJJ() {
        C920920Zxn c920920Zxn = this.LJIILJJIL;
        c920920Zxn.LJ = true;
        if (c920920Zxn.LIZ.LJIIIIZZ) {
            c920920Zxn.LJFF = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.C04R9
    public final long getDuration() {
        C920920Zxn c920920Zxn = this.LJIILJJIL;
        c920920Zxn.getClass();
        return (SystemClock.elapsedRealtime() - c920920Zxn.LIZ.LJIIIZ) - c920920Zxn.LJIILLIIL;
    }

    @Override // X.C04MP
    public final void LJJIII() {
        C920960Zxr c920960Zxr = this.LJIILLIIL;
        if (c920960Zxr.LJ == -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c920960Zxr.LJ = jCurrentTimeMillis;
            C920930Zxo c920930Zxo = c920960Zxr.LIZ;
            if (c920930Zxo.LJII && c920930Zxo.LJI) {
                c920960Zxr.LJIILIIL(c920930Zxo.LJ, jCurrentTimeMillis, c920960Zxr.LIZLLL);
            }
        }
    }

    @Override // X.C04MP
    public final void LJIILIIL() {
        Bundle bundle;
        long jElapsedRealtime;
        Bundle bundle2 = this.LIZ;
        if (bundle2 == null || (bundle = RoomBundleUtilsKt.getEnterLiveExtra(bundle2)) == null) {
            bundle = new Bundle();
        }
        HashMap map = new HashMap();
        long j = bundle.getLong("live.intent.extra.LOADING_SHOW", 0L);
        bundle.remove("live.intent.extra.LOADING_SHOW");
        if (j <= 0) {
            jElapsedRealtime = -1;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        }
        map.put("duration", String.valueOf(jElapsedRealtime));
        C2359291HGy.LIZLLL().sendLog("livesdk_pre_loading_duration", map, new C274780Aj3(), Room.class);
    }

    @Override // X.C04R9
    public final void LJIILL() {
        Long lValueOf;
        User owner;
        StringBuilder sb = StringBuilderCache.get();
        RoomSession roomSession = this.LIZIZ;
        String nickName = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("  ");
        Room room = this.LJ;
        if (room != null && (owner = room.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        sb.append("  updateTimeRecord");
        ALogger.i("LiveRoomLoggerV2_", StringBuilderCache.release(sb));
        this.LJIIIZ = SystemClock.elapsedRealtime();
        LJJIIZ(C921170ZyC.LIZ);
    }

    @Override // X.C04MP
    public final void LJIL() {
        Long lValueOf;
        User owner;
        StringBuilder sb = StringBuilderCache.get();
        RoomSession roomSession = this.LIZIZ;
        String nickName = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("  ");
        Room room = this.LJ;
        if (room != null && (owner = room.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        sb.append("  logRoomStart");
        ALogger.i("LiveRoomLoggerV2_", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.LJIIIZ = jElapsedRealtime;
        if (this.LJIIIIZZ) {
            this.LJIIJ = jElapsedRealtime;
        }
        LJJIIZ(C921160ZyB.LIZ);
    }

    @Override // X.C04MP
    public final void LJJI() {
        Long lValueOf;
        User owner;
        this.LJIIIIZZ = false;
        StringBuilder sb = StringBuilderCache.get();
        RoomSession roomSession = this.LIZIZ;
        String nickName = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("  ");
        Room room = this.LJ;
        if (room != null && (owner = room.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        sb.append("  logRoomForeground  lastBackgroundTime = ");
        sb.append(this.LJIIJ);
        ALogger.i("LiveRoomLoggerV2_", StringBuilderCache.release(sb));
        if (this.LJIIJ == -1) {
            this.LJIILJJIL.LJFF = -1L;
        } else {
            LJJIIZ(C921150ZyA.LIZ);
        }
    }

    @Override // X.C04MP
    public final void LJJIIJZLJL() {
        Long lValueOf;
        User owner;
        this.LJIIIIZZ = true;
        StringBuilder sb = StringBuilderCache.get();
        RoomSession roomSession = this.LIZIZ;
        String nickName = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("  ");
        Room room = this.LJ;
        if (room != null && (owner = room.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        sb.append("  logRoomStart  mRoomStartTime = ");
        sb.append(this.LJIIIZ);
        ALogger.i("LiveRoomLoggerV2_", StringBuilderCache.release(sb));
        if (this.LJIIIZ == -1) {
            return;
        }
        this.LJIIJ = SystemClock.elapsedRealtime();
        LJJIIZ(C921140Zy9.LIZ);
    }

    @Override // X.C04MP
    public final void reset() {
        Long lValueOf;
        User owner;
        StringBuilder sb = StringBuilderCache.get();
        RoomSession roomSession = this.LIZIZ;
        String nickName = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("  ");
        Room room = this.LJ;
        if (room != null && (owner = room.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        sb.append(" reset");
        ALogger.i("LiveRoomLoggerV2_", StringBuilderCache.release(sb));
        this.LJIIIIZZ = false;
        this.LJIIJ = -1L;
        this.LJIIIZ = -1L;
        this.LJII = false;
        this.LJI = false;
        LJJIIZ(C921130Zy8.LIZ);
    }

    @Override // X.C04MP
    public final void LJIJI() {
        C920980Zxt c920980Zxt;
        Activity activity;
        C920920Zxn c920920Zxn = this.LJIILJJIL;
        c920920Zxn.getClass();
        C920930Zxo c920930Zxo = c920920Zxn.LIZ;
        if (c920930Zxo.LJIIIZ > -1 && c920930Zxo.LJI && c920930Zxo.LJII) {
            Long lValueOf = Long.valueOf(c920920Zxn.LIZIZ.LJIIL);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C920930Zxo c920930Zxo2 = c920920Zxn.LIZ;
            long j = (jElapsedRealtime - c920930Zxo2.LJIIIZ) - c920920Zxn.LJIILLIIL;
            Context context = c920930Zxo2.LIZJ.get();
            String strLIZLLL = c920920Zxn.LIZLLL();
            String str = c920920Zxn.LIZIZ.LJIILJJIL;
            Lazy lazy = LiveRoomDurationRetrieveLogger.LIZ;
            if (LiveRoomDurationRetrieveLogger.LIZLLL() && lValueOf != null) {
                lValueOf.longValue();
                if (strLIZLLL != null && (c920980Zxt = (C920980Zxt) LiveRoomDurationRetrieveLogger.LIZJ().get(lValueOf)) != null) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        activity = null;
                    }
                    if (activity != null && activity.isFinishing()) {
                        return;
                    }
                    c920980Zxt.LJ = j;
                    c920980Zxt.LJI = true;
                    c920980Zxt.LJFF = strLIZLLL;
                    if (str == null) {
                        str = "0";
                    }
                    c920980Zxt.LJIIIIZZ = str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recordRetrieveLogBackground roomId：");
                    sb.append(lValueOf);
                    sb.append(", duration：");
                    sb.append(j);
                    sb.append(", roomRetrieveMap.size:");
                    sb.append(LiveRoomDurationRetrieveLogger.LIZJ().size());
                    sb.append(", from: ");
                    sb.append("onPause");
                    LiveRoomDurationRetrieveLogger.LJI(StringBuilderCache.release(sb));
                    LiveRoomDurationRetrieveLogger.LJII(false);
                }
            }
        }
    }

    @Override // X.C04R9
    public final void LJJ() {
        boolean z;
        Object obj;
        Object obj2;
        String string;
        String strLJIILLIIL;
        String linkConnectionType;
        String linkAnchorCount;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
        C1464280o6B value;
        InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl12;
        C1464280o6B value2;
        String anchorId = this.LIZIZ.LJIILJJIL;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        map.put("growth_deepevent", ProfileManager.VERSION);
        IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iMiddlewareBroadcastService != null && iMiddlewareBroadcastService.isPlayingGame()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_gaming", obj);
        if (!LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_screen_clear", obj2);
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null && (interfaceC1162704ZyJl12 = c1929207aJLIZ.jl1()) != null && (value2 = interfaceC1162704ZyJl12.getValue()) != null) {
            string = Long.valueOf(value2.LJIILL()).toString();
        } else {
            string = null;
        }
        C921040Zxz.LIZ("game_id", string, map);
        if (c1929207aJLIZ != null && (interfaceC1162704ZyJl1 = c1929207aJLIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            strLJIILLIIL = value.LJIILLIIL();
        } else {
            strLJIILLIIL = null;
        }
        C921040Zxz.LIZ("game_name", strLJIILLIIL, map);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            linkConnectionType = iInteractService.getLinkConnectionType();
        } else {
            linkConnectionType = null;
        }
        C921040Zxz.LIZ("connection_type", linkConnectionType, map);
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            linkAnchorCount = iLinkServiceExternal.getLinkAnchorCount();
        } else {
            linkAnchorCount = null;
        }
        C921040Zxz.LIZ("anchor_cnt", linkAnchorCount, map);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
            str = "0";
        }
        map.put("if_clear_mode", str);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_interact";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("livesdk_follow", map, LiveShareLog.class, new FollowLog("live_exit_popup", anchorId, 1), c274780Aj3, Room.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
    }

    @Override // X.C04MP
    public final void setPreviousPage(String str) {
        this.LJFF = str;
    }

    @Override // X.C04MP
    public final void LIZIZ(String str) {
        this.LJIIL.LJIIIIZZ = str;
    }

    @Override // X.C04MP
    public final void LIZJ(int i) {
        this.LJIILJJIL.LJIIL = i;
    }

    @Override // X.C04R9
    public final void LJFF(EndReason endReason) {
        this.LJIILJJIL.LJIILJJIL = endReason;
    }

    @Override // X.C04R9
    public final void LJI(int i) {
        this.LJIIL.LJI = i;
    }

    @Override // X.C04R9
    public final void LJIIJ(String str) {
        this.LJIILJJIL.LJIIZILJ = str;
    }

    @Override // X.C04MP
    public final void LJIIJJI(long j) {
        this.LJIILJJIL.LIZLLL = j;
    }

    @Override // X.C04MP
    public final void LJIILJJIL(C281260AtV c281260AtV) {
        this.LJIIL.LJII = c281260AtV;
    }

    @Override // X.C04MP
    public final void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
        this.LJIILJJIL.LJIIIZ = iLivePlayerClient;
    }

    @Override // X.C04MP
    public final void LIZLLL(long j) {
        C920920Zxn c920920Zxn = this.LJIILJJIL;
        if (c920920Zxn.LIZLLL < 0) {
            long j2 = c920920Zxn.LJIIIIZZ;
            C920930Zxo c920930Zxo = c920920Zxn.LIZ;
            if (j2 > c920930Zxo.LJIIIZ) {
                c920920Zxn.LJIILLIIL += j;
                if (c920920Zxn.LJ) {
                    c920920Zxn.LJI += j;
                }
                c920930Zxo.LJIILL.LJI = true;
            }
        }
    }

    @Override // X.C04MP
    public final void LJIIIIZZ(String str) {
        LivesdkLivePlayEvent livesdkLivePlayEvent = this.LJIIL;
        livesdkLivePlayEvent.getClass();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Map<String, String> map = livesdkLivePlayEvent.LJIIIZ;
                    Intrinsics.checkNotNull(next);
                    String strOptString = jSONObject.optString(next);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    ((HashMap) map).put(next, strOptString);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com.log3.com21.liv172", "secom7i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJJIIZ(AbstractC921020Zxx abstractC921020Zxx) {
        if (abstractC921020Zxx instanceof C921030Zxy) {
            Iterator<AbsLiveRoomLoggerEvent> it = this.LJIIZILJ.iterator();
            while (it.hasNext()) {
                C921030Zxy c921030Zxy = (C921030Zxy) abstractC921020Zxx;
                it.next().LJFF(c921030Zxy.LIZ, c921030Zxy.LIZIZ, c921030Zxy.LIZJ);
            }
            return;
        }
        if (abstractC921020Zxx instanceof C921130Zy8) {
            Iterator<AbsLiveRoomLoggerEvent> it2 = this.LJIIZILJ.iterator();
            while (it2.hasNext()) {
                it2.next().LJIIJJI();
            }
            return;
        }
        if (abstractC921020Zxx instanceof C921160ZyB) {
            Iterator<AbsLiveRoomLoggerEvent> it3 = this.LJIIZILJ.iterator();
            while (it3.hasNext()) {
                it3.next().LJIIJ();
            }
            return;
        }
        if (abstractC921020Zxx instanceof C921140Zy9) {
            Iterator<AbsLiveRoomLoggerEvent> it4 = this.LJIIZILJ.iterator();
            while (it4.hasNext()) {
                it4.next().LJIIIIZZ();
            }
            return;
        }
        if (abstractC921020Zxx instanceof C921150ZyA) {
            Iterator<AbsLiveRoomLoggerEvent> it5 = this.LJIIZILJ.iterator();
            while (it5.hasNext()) {
                it5.next().LJIIIZ();
            }
        } else if (abstractC921020Zxx instanceof C921170ZyC) {
            Iterator<AbsLiveRoomLoggerEvent> it6 = this.LJIIZILJ.iterator();
            while (it6.hasNext()) {
                it6.next().LJIIL();
            }
        } else if (abstractC921020Zxx instanceof C921100Zy5) {
            Iterator<AbsLiveRoomLoggerEvent> it7 = this.LJIIZILJ.iterator();
            while (it7.hasNext()) {
                it7.next().LIZJ.dispose();
            }
        }
    }

    @Override // X.C04MP
    public final void LJIILLIIL(String str, String str2) {
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        if (this.LJIIIZ != -1) {
            if (StringUtils.isEmpty(str)) {
                str = "button";
            }
            HashMap map = new HashMap();
            map.put("pull_type", str);
            map.put("status", str2);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
                enterFromMerge = "";
            }
            map.put("drawer_page", enterFromMerge);
            C2359291HGy.LIZLLL().sendLog("livesdk_more_anchor_show", map, LiveDrawerLog.class, new C274780Aj3(), Room.class);
        }
    }

    public C920930Zxo(Bundle bundle, final RoomSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = bundle;
        this.LIZIZ = session;
        this.LIZJ = new WeakReference<>(session.LIZ);
        this.LIZLLL = new C920040ZwN();
        this.LJFF = "";
        this.LJIIIZ = -1L;
        this.LJIIJ = -1L;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "LiveRoomLoggerV2_<init>_mainHandler");
        this.LJIIJJI = new C910520Zh1();
        LivesdkLivePlayEvent livesdkLivePlayEvent = new LivesdkLivePlayEvent(this, session);
        this.LJIIL = livesdkLivePlayEvent;
        C920940Zxp c920940Zxp = new C920940Zxp(this, session);
        this.LJIILIIL = c920940Zxp;
        C920920Zxn c920920Zxn = new C920920Zxn(this, this.LIZIZ);
        this.LJIILJJIL = c920920Zxn;
        C920970Zxs c920970Zxs = new C920970Zxs(this, session);
        this.LJIILL = c920970Zxs;
        C920960Zxr c920960Zxr = new C920960Zxr(this, session);
        this.LJIILLIIL = c920960Zxr;
        C284280AyN c284280AyN = new C284280AyN(this, session);
        AbsLiveRoomLoggerEvent absLiveRoomLoggerEvent = new AbsLiveRoomLoggerEvent(this, session) { // from class: X.0Ay5
            public Disposable LIZLLL;
            public Disposable LJ;

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJFF(boolean z, boolean z2, boolean z3) {
            }

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIJ() {
            }

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIJJI() {
                Disposable disposable;
                Disposable disposable2;
                Disposable disposable3 = this.LIZLLL;
                if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.LIZLLL) != null) {
                    disposable2.dispose();
                }
                Disposable disposable4 = this.LJ;
                if (disposable4 != null && !disposable4.isDisposed() && (disposable = this.LJ) != null) {
                    disposable.dispose();
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJII() throws JSONException {
                ILiveReRankService reRankWebcastService;
                Map<String, String> mapLJ;
                String str;
                DataCenter dataCenter;
                Integer num;
                int iIntValue;
                C1484910odS c1484910odS;
                Long lSafeToLong;
                ALogger.i("LiveRoomLoggerV2_", "AdRoomMobEvent   mobAdEnterLogger   ");
                if (LiveFlavorUtils.isDouyin) {
                    if (DouPlusUtil.LIZJ(this.LIZIZ.LJI) || DouPlusUtil.LIZLLL(this.LIZIZ.LJI)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("room_id", String.valueOf(this.LIZIZ.LJIIL));
                            String str2 = this.LIZIZ.LJIILJJIL;
                            str2.toString();
                            jSONObject.put("anchor_id", str2);
                            jSONObject.put("is_dou_plus_ad", DouPlusUtil.LIZJ(this.LIZIZ.LJI));
                            if (C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().containsKey("action_type")) {
                                jSONObject.put("action_type", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type"));
                            }
                            jSONObject.put("enter_from_merge", C18452074l.LIZJ());
                            jSONObject.put("enter_method", C18452074l.LIZLLL());
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com.log3.adr1", "madenlog1", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                        if (iHostBusiness != null) {
                            reRankWebcastService = iHostBusiness.getReRankWebcastService();
                        } else {
                            reRankWebcastService = null;
                        }
                        if (DouPlusUtil.LIZLLL(this.LIZIZ.LJI)) {
                            mapLJ = DouPlusUtil.LJFF(this.LIZIZ.LJI);
                        } else {
                            mapLJ = DouPlusUtil.LJ(this.LIZIZ.LJI);
                        }
                        Intrinsics.checkNotNull(mapLJ);
                        if (!mapLJ.containsKey("track_url_list") || (str = mapLJ.get("track_url_list")) == null) {
                            str = "";
                        }
                        String str3 = mapLJ.get("value");
                        String str4 = mapLJ.get("log_extra");
                        mapLJ.put("refer", "live");
                        Mob.Extra extraObtain = Mob.Extra.obtain();
                        extraObtain.putAdExtra(jSONObject);
                        extraObtain.putAll(mapLJ);
                        Map<String, String> map = extraObtain.map();
                        if (iLiveDouPlusService != null) {
                            iLiveDouPlusService.logEvent(true, "live_ad", "enter", map);
                        }
                        if (C284110Ay6.LIZ == -1) {
                            C284110Ay6.LIZ = System.currentTimeMillis();
                        }
                        C278020AoH c278020AoHLJIILL = C278020AoH.LJIILL();
                        long j = this.LIZIZ.LJIIL;
                        List<Long> list = c278020AoHLJIILL.LJIILIIL;
                        if (list != null) {
                            if (((ArrayList) list).contains(Long.valueOf(j))) {
                                if (iLiveDouPlusService != null) {
                                    iLiveDouPlusService.logEvent(true, "live_ad", "show", map);
                                }
                                if (reRankWebcastService != null && reRankWebcastService.getDelegate() != null) {
                                    reRankWebcastService.getDelegate().onShouldLogAdGapInfo();
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    try {
                                        JSONArray jSONArray = new JSONArray(str);
                                        ArrayList arrayList = new ArrayList();
                                        int length = jSONArray.length();
                                        for (int i = 0; i < length; i++) {
                                            String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                            arrayList.add(string);
                                        }
                                        c1484910odS = new C1484910odS();
                                        c1484910odS.LIZLLL(arrayList);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.new2.bu.com.log3.adr1", "madenlog1", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                    if (iLiveDouPlusService != null) {
                                        if (str3 == null) {
                                            lSafeToLong = null;
                                        } else {
                                            lSafeToLong = ExtKt.safeToLong(str3);
                                        }
                                        iLiveDouPlusService.sendThirdTrack("show", c1484910odS, lSafeToLong, str4);
                                        iLiveDouPlusService.logEvent(true, "live_ad", "click", map);
                                    }
                                } else if (iLiveDouPlusService != null) {
                                    iLiveDouPlusService.logEvent(true, "live_ad", "click", map);
                                }
                            }
                        }
                        C278020AoH c278020AoHLJIILL2 = C278020AoH.LJIILL();
                        long j2 = this.LIZIZ.LJIIL;
                        List<Long> list2 = c278020AoHLJIILL2.LJIILIIL;
                        if (list2 != null) {
                            if (((ArrayList) list2).contains(Long.valueOf(j2))) {
                                Observable<Long> observableTimer = Observable.timer(C278020AoH.LJIILL().LJIIIZ, TimeUnit.SECONDS);
                                C1637570sbg c1637570sbg = RxUtil.LIZ;
                                this.LIZLLL = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS476S0200000_3(iLiveDouPlusService, (ILiveDouPlusService) map, (Map<String, String>) 30), 309));
                            }
                        }
                        DataCenter dataCenter2 = this.LIZIZ.LJI;
                        if (dataCenter2 != null && Intrinsics.areEqual(dataCenter2.get("param_send_ad_click_event", (String) Boolean.FALSE), Boolean.TRUE) && (dataCenter = this.LIZIZ.LJI) != null && (num = (Integer) dataCenter.get("param_live_stay_send_click_delay", (String) 60)) != null && (iIntValue = num.intValue()) != 60) {
                            Observable<Long> observableTimer2 = Observable.timer(iIntValue, TimeUnit.SECONDS);
                            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                            this.LJ = observableTimer2.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS476S0200000_3(iLiveDouPlusService, (ILiveDouPlusService) map, (Map<String, String>) 31), 309));
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, session);
                Intrinsics.checkNotNullParameter(this, "liveRoomLoggerV2");
                Intrinsics.checkNotNullParameter(session, "session");
            }
        };
        AbsLiveRoomLoggerEvent absLiveRoomLoggerEvent2 = new AbsLiveRoomLoggerEvent(this, session) { // from class: X.0B3V
            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIIIZZ() {
                ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(this.LIZIZ.LJIIL, false).player();
                if (iLivePlayerClientPlayer != null) {
                    iLivePlayerClientPlayer.setLiveRoomState(false);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIIZ() {
                ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(this.LIZIZ.LJIIL, false).player();
                if (iLivePlayerClientPlayer != null) {
                    iLivePlayerClientPlayer.setLiveRoomState(true);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIJ() {
                ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(this.LIZIZ.LJIIL, false).player();
                if (iLivePlayerClientPlayer != null) {
                    iLivePlayerClientPlayer.setLiveRoomState(true);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIL() {
                ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(this.LIZIZ.LJIIL, false).player();
                if (iLivePlayerClientPlayer != null) {
                    iLivePlayerClientPlayer.setLiveRoomState(true);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, session);
                Intrinsics.checkNotNullParameter(this, "liveRoomLoggerV2");
                Intrinsics.checkNotNullParameter(session, "session");
            }
        };
        AbsLiveRoomLoggerEvent absLiveRoomLoggerEvent3 = new AbsLiveRoomLoggerEvent(this, session) { // from class: X.04Qj
            public final C1137704Qi LIZLLL;

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIJJI() {
                C1137704Qi c1137704Qi = this.LIZLLL;
                if (c1137704Qi != null) {
                    QmiHandler.removeCallbacksAndMessages2(c1137704Qi.LIZIZ, null);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
            public final void LJIIJ() {
                List<Long> list;
                C1137704Qi c1137704Qi = this.LIZLLL;
                if (c1137704Qi != null && (list = c1137704Qi.LIZ) != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        if (jLongValue > 0) {
                            TransmitHandler transmitHandler = c1137704Qi.LIZIZ;
                            final Long lValueOf = Long.valueOf(jLongValue);
                            transmitHandler.postDelayed(new Runnable(lValueOf) { // from class: X.04RS
                                public CallbackRunnable _d_p;
                                public final Long a;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Long l = this.a;
                                    if (l != null && l.longValue() > 0) {
                                        C2359291HGy.LIZLLL().sendLog("watch_xseconds", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("watch_time", this.a.toString())), C274780Aj3.class, Room.class);
                                    }
                                }

                                {
                                    this.a = lValueOf;
                                }
                            }, jLongValue * 1000);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                C1137704Qi c1137704Qi;
                List<Long> list;
                super(this, session);
                Intrinsics.checkNotNullParameter(this, "roomLoggerV2");
                Intrinsics.checkNotNullParameter(session, "session");
                if (C04PQ.LIZ && (list = C04PQ.LIZIZ) != null && list.size() > 0) {
                    c1137704Qi = new C1137704Qi();
                } else {
                    c1137704Qi = null;
                }
                this.LIZLLL = c1137704Qi;
            }
        };
        ArrayList<AbsLiveRoomLoggerEvent> arrayList = new ArrayList<>();
        arrayList.add(c920940Zxp);
        arrayList.add(c920920Zxn);
        arrayList.add(livesdkLivePlayEvent);
        arrayList.add(c920970Zxs);
        arrayList.add(c920960Zxr);
        arrayList.add(c284280AyN);
        arrayList.add(absLiveRoomLoggerEvent);
        arrayList.add(absLiveRoomLoggerEvent2);
        arrayList.add(absLiveRoomLoggerEvent3);
        this.LJIIZILJ = arrayList;
    }

    @Override // X.C04MP
    public final void LJJII(Room room, boolean z, boolean z2, boolean z3) {
        Long lValueOf;
        User owner;
        if (room != null) {
            this.LJ = room;
        }
        StringBuilder sb = StringBuilderCache.get();
        RoomSession roomSession = this.LIZIZ;
        String nickName = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("  ");
        Room room2 = this.LJ;
        if (room2 != null && (owner = room2.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        sb.append("  logAudienceEnter  firstFrame = ");
        sb.append(z);
        sb.append("  enterRoom = ");
        sb.append(z2);
        sb.append("  blockLog = ");
        sb.append(z3);
        ALogger.i("LiveRoomLoggerV2_", StringBuilderCache.release(sb));
        if (z) {
            this.LJI = z;
        }
        if (z2) {
            this.LJII = z2;
        }
        LJJIIZ(new C921030Zxy(room, z, z2, z3));
    }
}
