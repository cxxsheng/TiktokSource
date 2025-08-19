package com.bytedance.android.livesdk.chatroom.room;

import X.AbstractC1816306xC;
import X.C04MP;
import X.C04R9;
import X.C04YG;
import X.C076D;
import X.C07NN;
import X.C07PH;
import X.C0B0B;
import X.C0UQW;
import X.C0UQY;
import X.C0ZL1;
import X.C0ZUV;
import X.C1163804a9;
import X.C1486070ofK;
import X.C1620940sAr;
import X.C18489075w;
import X.C18490075x;
import X.C18491075y;
import X.C2359291HGy;
import X.C265110AKk;
import X.C271630Ady;
import X.C273120AgN;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C277990AoE;
import X.C278020AoH;
import X.C283170Awa;
import X.C789810Uro;
import X.C902260ZKz;
import X.C902970ZNs;
import X.C907040ZbP;
import X.C908210ZdI;
import X.C919420ZvN;
import X.C919930ZwC;
import X.C919940ZwD;
import X.C920930Zxo;
import X.C921690Zz2;
import X.C936910aNa;
import X.C936980aNh;
import X.InterfaceC1162204Zt;
import X.InterfaceC18559078o;
import X.InterfaceC919900Zw9;
import X.InterfaceC919910ZwA;
import Y.AConsumerS106S0100000_19;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS142S0100000_2;
import Y.AObjectS143S0100000_3;
import Y.AObjectS160S0100000_22;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveColdStartMonitor;
import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.live.room.IRoomUtils;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.AppLifecycleEvent;
import com.bytedance.android.livesdk.chatroom.helper.EnterRoomTimeTracer;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.ICameraSwitchTimeExternalService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.room.SchemaStreamRequestManager;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.chatroom.room.log.IAppBehaviorLogManager;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.live.provider.EntryInfoContainer;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.player.LivePlayerMonitor;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveRoomMetrics implements C0ZL1, IRoomLifecycleObserver {
    public final Bundle args;
    public final ICameraSwitchTimeExternalService cameraSwitchTimeTracer;
    public Disposable disposable;
    public EnterRoomErrorResult enterApiInfo;
    public final String enterFromRecommend;
    public C919420ZvN enterRoomMonitor;
    public EnterRoomTimeTracer enterRoomTimeTracer;
    public C273120AgN entryInfo;
    public Disposable followDisposable;
    public boolean hasInitEnterRoomMonitor;
    public final LiveZygoteEventHub hub;
    public boolean isEnterRoom;
    public boolean isFirstFrame;
    public boolean isLogDegrade;
    public boolean isRoomExitReported;
    public PaidSceneState lastPaidState;
    public boolean logAudienceEnterForPaid;
    public String logPb;
    public CompositeDisposable mCompositDispose;
    public Disposable paidStateDisposable;
    public LivePlayerMonitor playerMonitor;
    public final String privateInfo;
    public final String requestId;
    public final String roomLabels;
    public final C04MP roomLogger;
    public final RoomSession session;
    public final String sourceType;
    public C902260ZKz streamColorTracer;
    public boolean tryToStopTrace;
    public long userFrom;
    public final C919940ZwD vsLogger;
    public InterfaceC919910ZwA vsStyleMonitor;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public String businessTypeV2() {
        return "LiveRoomMetrics";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public void onRoomPrepareV2() {
        this.isRoomExitReported = false;
    }

    public final ICameraSwitchTimeExternalService getCameraSwitchTimeTracer() {
        return this.cameraSwitchTimeTracer;
    }

    public final C919420ZvN getEnterRoomMonitor() {
        return this.enterRoomMonitor;
    }

    public final EnterRoomTimeTracer getEnterRoomTimeTracer() {
        return this.enterRoomTimeTracer;
    }

    public final Disposable getFollowDisposable() {
        return this.followDisposable;
    }

    @Override // X.C0ZL1
    public C04R9 getLiveRoomLogger() {
        return this.roomLogger;
    }

    public final LivePlayerMonitor getPlayerMonitor() {
        return this.playerMonitor;
    }

    public final C04MP getRoomLogger() {
        return this.roomLogger;
    }

    @Override // X.C0ZL1
    public C902260ZKz getStreamColorTracer() {
        return this.streamColorTracer;
    }

    private final void reportDouPlusEffectLog() throws JSONException {
        if (!this.roomLogger.LJIJJLI()) {
            return;
        }
        adReportForDouyin();
    }

    public final long getEnterRoomTime() {
        return this.enterRoomTimeTracer.LJIJJLI(EnterRoomTimeTracer.EventName.start_enter_room);
    }

    public final IRoomEventHub getPlayerHub() {
        ILivePlayerClient iLivePlayerClientLJJIJ = this.session.LJJIJ();
        if (iLivePlayerClientLJJIJ != null) {
            return iLivePlayerClientLJJIJ.getEventHub();
        }
        return null;
    }

    public final void onCameraChange() {
        ICameraSwitchTimeExternalService iCameraSwitchTimeExternalService = this.cameraSwitchTimeTracer;
        if (iCameraSwitchTimeExternalService != null) {
            iCameraSwitchTimeExternalService.startTrace();
        }
        InterfaceC919910ZwA interfaceC919910ZwA = this.vsStyleMonitor;
        if (interfaceC919910ZwA != null) {
            interfaceC919910ZwA.LL();
        }
    }

    private final void resetLoggers() throws JSONException {
        reportDouPlusEffectLog();
        this.roomLogger.reset();
        C076D.LIZIZ = 0L;
        C919420ZvN c919420ZvN = this.enterRoomMonitor;
        c919420ZvN.LJIJI = false;
        c919420ZvN.LJIJJ = false;
        c919420ZvN.LJJ = false;
    }

    public final void updateEnterRoomMonitor() {
        initEnterRoomMonitor(this.session, true);
        C919420ZvN c919420ZvN = this.enterRoomMonitor;
        c919420ZvN.getClass();
        c919420ZvN.LJIILJJIL = System.currentTimeMillis();
        c919420ZvN.LJIILL = System.currentTimeMillis();
        c919420ZvN.LJIJJLI = false;
        this.enterRoomMonitor.LJIIJJI();
    }

    private final void updateVSLogParams() {
        AbstractC1816306xC abstractC1816306xC;
        AbstractC1816306xC abstractC1816306xC2;
        DataCenter dataCenter = this.session.LJI;
        if (dataCenter != null) {
            C18490075x c18490075xLIZ = C18490075x.LIZ(dataCenter);
            Intrinsics.checkNotNullExpressionValue(c18490075xLIZ, "get(...)");
            HashMap map = new HashMap();
            ILiveLogFilter iLiveLogFilterLIZIZ = c18490075xLIZ.LIZIZ(VSRoomLog.class);
            if ((iLiveLogFilterLIZIZ instanceof C18489075w) && (abstractC1816306xC2 = (AbstractC1816306xC) iLiveLogFilterLIZIZ) != null) {
                abstractC1816306xC2.filter(map);
            }
            ILiveLogFilter iLiveLogFilterLIZIZ2 = c18490075xLIZ.LIZIZ(C271630Ady.class);
            if ((iLiveLogFilterLIZIZ2 instanceof C18491075y) && (abstractC1816306xC = (AbstractC1816306xC) iLiveLogFilterLIZIZ2) != null) {
                abstractC1816306xC.filter(map);
            }
            this.enterRoomTimeTracer.LJIILL = map;
        }
    }

    private final void monitorEnterRoomCancelIfNeed() {
        String enterMerge;
        RoomEnterInfo roomEnterInfo;
        IRoomEnterExtensionMonitor iRoomEnterExtensionMonitor;
        LivePlayerMonitor livePlayerMonitor = this.playerMonitor;
        if (livePlayerMonitor.LJFF == 0 || !this.enterRoomMonitor.LJIJJ) {
            RoomSession roomSession = this.session;
            long j = roomSession.LJIIL;
            RoomEnterInfo roomEnterInfo2 = roomSession.LJFF;
            String enterMethod = null;
            if (roomEnterInfo2 != null) {
                enterMerge = roomEnterInfo2.getEnterMerge();
            } else {
                enterMerge = null;
            }
            RoomSession roomSession2 = this.session;
            if (roomSession2 != null && (roomEnterInfo = roomSession2.LJFF) != null) {
                enterMethod = roomEnterInfo.getEnterMethod();
            }
            livePlayerMonitor.LJIJI(this.session.LJFF.LJJI, j, enterMerge, enterMethod);
        }
        RoomSession roomSession3 = this.session;
        if (roomSession3 != null && (iRoomEnterExtensionMonitor = roomSession3.LJJIZ) != null) {
            iRoomEnterExtensionMonitor.addInfo(-10002, "cancel enter", "");
        }
    }

    public final void addResolutionParams() {
        LiveCoreSDKData.Quality quality;
        String str;
        String str2;
        String str3;
        int i;
        List<LiveCoreSDKData.Quality> qualityList;
        Object next;
        String str4;
        ILivePlayerClient iLivePlayerClientLJJIJ = this.session.LJJIJ();
        if (iLivePlayerClientLJJIJ != null) {
            C0ZUV c0zuv = iLivePlayerClientLJJIJ.context().LJIILIIL;
            int autoResolutionState = iLivePlayerClientLJJIJ.getAutoResolutionState();
            StreamUrl streamUrl = this.session.LJJJJZ;
            String str5 = null;
            if (streamUrl != null && (qualityList = streamUrl.getQualityList()) != null) {
                Iterator<T> it = qualityList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        String str6 = ((LiveCoreSDKData.Quality) next).sdkKey;
                        if (c0zuv != null) {
                            str4 = c0zuv.LIZ;
                        } else {
                            str4 = null;
                        }
                        if (Intrinsics.areEqual(str6, str4)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                quality = (LiveCoreSDKData.Quality) next;
            } else {
                quality = null;
            }
            EnterRoomTimeTracer enterRoomTimeTracer = this.enterRoomTimeTracer;
            if (c0zuv != null) {
                str = c0zuv.LIZ;
                str2 = c0zuv.LIZJ;
                str3 = c0zuv.LIZIZ;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            if (quality != null) {
                str5 = quality.name;
                i = quality.fps;
            } else {
                i = -1;
            }
            enterRoomTimeTracer.LJJI = str;
            enterRoomTimeTracer.LJJ = str2;
            enterRoomTimeTracer.LJIL = str3;
            enterRoomTimeTracer.LJJIFFI = autoResolutionState;
            enterRoomTimeTracer.LJJII = str5;
            enterRoomTimeTracer.LJJIII = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setP2PStatus() {
        /*
            r10 = this;
            java.lang.Class<com.bytedance.android.live.strategy.api.IStrategyService> r0 = com.bytedance.android.live.strategy.api.IStrategyService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.strategy.api.IStrategyService r3 = (com.bytedance.android.live.strategy.api.IStrategyService) r3
            r2 = -1
            if (r3 == 0) goto L3a
            java.lang.String r4 = "p2p_strategy_enable"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r6 = 0
            r8 = 12
            r9 = 0
            r7 = r6
            androidx.lifecycle.LiveData r0 = com.bytedance.android.live.strategy.api.IStrategyService.DefaultImpls.getFactor$default(r3, r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L3a
            int r1 = r0.intValue()
            if (r1 == r2) goto L3a
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L42
            r2.<init>()     // Catch: org.json.JSONException -> L42
            java.lang.String r0 = "p2p_strategy_enable"
            r2.put(r0, r1)     // Catch: org.json.JSONException -> L42
            X.0ZZu r1 = new X.0ZZu     // Catch: org.json.JSONException -> L42
            r1.<init>(r2)     // Catch: org.json.JSONException -> L42
            goto L4f
        L3a:
            java.lang.String r1 = "P2P_STATUS"
            java.lang.String r0 = "No need to execute command"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)     // Catch: org.json.JSONException -> L42
            goto L4e
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.r.liv43"
            java.lang.String r2 = "sep2psta"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L4e:
            r1 = 0
        L4f:
            com.bytedance.android.livesdk.chatroom.room.RoomSession r0 = r10.session
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r0.LJJIJ()
            if (r0 == 0) goto L5a
            r0.executeCommand(r1)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics.setP2PStatus():void");
    }

    private final void sendOrUpdateVrBgEvent() {
        boolean z;
        boolean z2;
        String strValueOf;
        String strValueOf2;
        MutableLiveData<C902970ZNs> vrBgLogUpdateOrSend;
        Bundle enterArgs = this.session.LJFF.getEnterArgs();
        boolean z3 = enterArgs.getBoolean("enter_preview_smooth", false);
        String str = "";
        boolean zEquals = enterArgs.getString("live.intent.extra.ENTER_TYPE", "").equals("draw");
        if (enterArgs.getInt("is_auto_enter", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((z3 || z) && !zEquals) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.enterRoomTimeTracer.LJFF.size() == 0) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(this.enterRoomTimeTracer.LJIJJ(EnterRoomTimeTracer.EventName.play_container_build, EnterRoomTimeTracer.EventName.first_frame));
        }
        if (this.enterRoomTimeTracer.LJFF.size() == 0) {
            strValueOf2 = "9223372036854775807";
        } else {
            strValueOf2 = String.valueOf(this.enterRoomTimeTracer.LJIJJLI(EnterRoomTimeTracer.EventName.play_container_build));
        }
        IRoomEventHub playerHub = getPlayerHub();
        if (playerHub != null && (vrBgLogUpdateOrSend = playerHub.getVrBgLogUpdateOrSend()) != null) {
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("is_preview", "0");
            pairArr[1] = TuplesKt.to("enter_duration", strValueOf);
            pairArr[2] = TuplesKt.to("preview_render_start_time", strValueOf2);
            String enterMethod = this.session.LJFF.getEnterMethod();
            if (enterMethod == null) {
                enterMethod = "";
            }
            pairArr[3] = TuplesKt.to("enter_method", enterMethod);
            String enterMerge = this.session.LJFF.getEnterMerge();
            if (enterMerge != null) {
                str = enterMerge;
            }
            pairArr[4] = TuplesKt.to("enter_from_merge", str);
            pairArr[5] = TuplesKt.to("enter_from_preview", String.valueOf(z2));
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            mapHashMapOf.putAll(C265110AKk.LIZ(this.session.LJLLLLLL));
            vrBgLogUpdateOrSend.setValue(new C902970ZNs(true, false, false, mapHashMapOf, 6));
        }
    }

    public final void initLoggers() throws JSONException {
        this.enterRoomTimeTracer.LJJ(this.args);
        this.enterRoomTimeTracer.LJIILLIIL = this.session.LJJIIZI();
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveUxTracer.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) iServiceLJIIJ;
        if (iLiveUxTracer.getTimeStamp("enter_room", "start") > 0) {
            iLiveUxTracer.report();
        }
        iLiveUxTracer.recordTimeStamp("enter_room", "start");
        C273120AgN entryInfo = EntryInfoContainer.getEntryInfo(true);
        this.entryInfo = entryInfo;
        LivePlayerMonitor livePlayerMonitor = this.playerMonitor;
        if (entryInfo != null) {
            livePlayerMonitor.LIZ = entryInfo;
        } else {
            livePlayerMonitor.getClass();
            livePlayerMonitor.LIZIZ = SystemClock.uptimeMillis();
        }
        LiveColdStartMonitor.monitorEndTime();
        initEnterRoomMonitor(this.session, false);
        this.args.getLong("live.intent.extra.EXTRA_PREVIEW_ENTER_ROOM_STAR_TIME", 0L);
        String string = this.args.getString("previous_page", null);
        this.args.remove("previous_page");
        this.args.getString("live.intent.extra.PAGE_DELAY_TYPE");
        this.args.remove("live.intent.extra.PAGE_DELAY_TYPE");
        String string2 = this.args.getString("live.intent.extra.EXTRA_ENTER_FEED_STYLE");
        this.args.getBoolean("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM", false);
        C04MP c04mp = this.roomLogger;
        this.session.LJFF.getEnterType();
        c04mp.LIZIZ(string2);
        c04mp.setPreviousPage(string);
        this.session.getClass();
        c04mp.LJIL();
        getStreamColorTracer().LIZIZ(false, true);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            filter.remove("live_reason");
        }
        if (filter != null) {
            filter.remove("live_recommend_info");
        }
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(this.args);
        if (enterLiveExtra != null) {
            String string3 = enterLiveExtra.getString("live_reason");
            if (!TextUtils.isEmpty(string3) && filter != null) {
                filter.put("live_reason", string3);
            }
            String string4 = enterLiveExtra.getString("live_recommend_info");
            if (string4 != null && string4.length() > 0 && filter != null) {
                filter.put("live_recommend_info", string4);
            }
            if (filter instanceof C274770Aj2) {
                ((C274770Aj2) filter).LIZIZ = enterLiveExtra.getString("previous_page", null);
            }
        }
    }

    public final void logLiveDegradeInfo() {
        boolean z;
        Object obj;
        Object obj2;
        if (this.isLogDegrade) {
            return;
        }
        try {
            if (this.playerMonitor.LJFF != 0) {
                z = true;
            } else {
                z = false;
            }
            String str = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            if (!this.enterRoomMonitor.LJIJJ) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            String strValueOf = String.valueOf(this.roomLogger.getDuration());
            if (this.session.LLIIJI) {
                str = ProfileManager.VERSION;
            }
            if (this.roomLogger.LIZ() > 0) {
                C1620940sAr.LIZIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_enter_return", obj), TuplesKt.to("has_first_frame", obj2), TuplesKt.to("total_duration", strValueOf), TuplesKt.to("is_back_room", str)));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.liv43", "llivdegi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.isLogDegrade = true;
    }

    public final void observePlayerHub() {
        MutableLiveData<Boolean> playing;
        C907040ZbP c907040ZbP;
        MutableLiveData<Boolean> surfaceControlChange;
        MutableLiveData<Boolean> surfaceReady;
        MutableLiveData<IRenderView> bindRenderView;
        MutableLiveData<Boolean> stallEnd;
        MutableLiveData<Boolean> stallStart;
        MutableLiveData<String> playerMediaError;
        MutableLiveData<JSONObject> playMonitorLog;
        C907040ZbP c907040ZbP2;
        LifecycleOwner lifecycleOwner = this.session.LJLLILLLL;
        if (lifecycleOwner == null) {
            return;
        }
        IRoomEventHub playerHub = getPlayerHub();
        MutableLiveData<Boolean> firstFrame = null;
        if (playerHub != null) {
            playing = playerHub.getPlaying();
        } else {
            playing = null;
        }
        if (playing instanceof C907040ZbP) {
            c907040ZbP = (C907040ZbP) playing;
        } else {
            c907040ZbP = null;
        }
        if (c907040ZbP != null) {
            c907040ZbP.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 45), true);
        }
        IRoomEventHub playerHub2 = getPlayerHub();
        if (playerHub2 != null) {
            firstFrame = playerHub2.getFirstFrame();
        }
        if ((firstFrame instanceof C907040ZbP) && (c907040ZbP2 = (C907040ZbP) firstFrame) != null) {
            c907040ZbP2.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 47), true);
        }
        IRoomEventHub playerHub3 = getPlayerHub();
        if (playerHub3 != null && (playMonitorLog = playerHub3.getPlayMonitorLog()) != null) {
            playMonitorLog.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 49));
        }
        this.hub.LJJIII.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 50));
        IRoomEventHub playerHub4 = getPlayerHub();
        if (playerHub4 != null && (playerMediaError = playerHub4.getPlayerMediaError()) != null) {
            playerMediaError.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 51));
        }
        IRoomEventHub playerHub5 = getPlayerHub();
        if (playerHub5 != null && (stallStart = playerHub5.getStallStart()) != null) {
            stallStart.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 26));
        }
        IRoomEventHub playerHub6 = getPlayerHub();
        if (playerHub6 != null && (stallEnd = playerHub6.getStallEnd()) != null) {
            stallEnd.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 27));
        }
        IRoomEventHub playerHub7 = getPlayerHub();
        if (playerHub7 != null && (bindRenderView = playerHub7.getBindRenderView()) != null) {
            bindRenderView.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 52));
        }
        IRoomEventHub playerHub8 = getPlayerHub();
        if (playerHub8 != null && (surfaceReady = playerHub8.getSurfaceReady()) != null) {
            surfaceReady.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 53));
        }
        IRoomEventHub playerHub9 = getPlayerHub();
        if (playerHub9 != null && (surfaceControlChange = playerHub9.getSurfaceControlChange()) != null) {
            surfaceControlChange.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 43));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void adReportForDouyin() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics.adReportForDouyin():void");
    }

    private final void adReportForSaaS() throws JSONException {
        String ownerUserIdString;
        HashMap map;
        if (this.args.getBoolean("enter_from_dou_plus", false)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", String.valueOf(this.roomLogger.getDuration()));
                jSONObject.put("room_id", String.valueOf(this.session.LJIIL));
                String str = this.session.LJIILJJIL;
                str.toString();
                jSONObject.put("anchor_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.liv43", "adReportForSaaS", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            Serializable serializable = this.args.getSerializable("live_douplus_log_extra");
            if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                Mob.Extra extraObtain = Mob.Extra.obtain();
                extraObtain.putAdExtra(jSONObject);
                extraObtain.putAll(map);
                iLiveDouPlusService.logEvent(true, "live_ad", "exit", extraObtain.map());
            }
        }
        HashMap map2 = new HashMap();
        map2.put("duration", String.valueOf(this.roomLogger.getDuration()));
        map2.put("room_id", String.valueOf(this.session.LJIIL));
        Room room = this.session.LJLLLLLL;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        map2.put("anchor_id", ownerUserIdString);
        Bundle bundle = this.args;
        if (bundle != null) {
            if (bundle.getBoolean("enter_from_effect_ad")) {
                JSONObject jSONObject2 = new JSONObject();
                if (!map2.isEmpty()) {
                    try {
                        for (String str2 : map2.keySet()) {
                            jSONObject2.put(str2, map2.get(str2));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.log.EComLogger", "le", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                Serializable serializable2 = bundle.getSerializable("live_effect_ad_log_extra_map");
                if (serializable2 instanceof HashMap) {
                    ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                    Mob.Extra extraObtain2 = Mob.Extra.obtain();
                    extraObtain2.putAdExtra(jSONObject2);
                    extraObtain2.putAll((HashMap) serializable2);
                    iLiveDouPlusService2.logEvent(true, "live_ad", "exit", extraObtain2.map());
                }
            }
            if (bundle.getBoolean("enter_from_hybrid_ad")) {
                JSONObject jSONObject3 = new JSONObject();
                if (!map2.isEmpty()) {
                    try {
                        for (String str3 : map2.keySet()) {
                            jSONObject3.put(str3, map2.get(str3));
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.li.log.EComLogger", "logHybridAdEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                Serializable serializable3 = bundle.getSerializable("live_hybrid_ad_log_extra_map");
                if (serializable3 instanceof HashMap) {
                    ILiveDouPlusService iLiveDouPlusService3 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                    Mob.Extra extraObtain3 = Mob.Extra.obtain();
                    extraObtain3.putAdExtra(jSONObject3);
                    extraObtain3.putAll((HashMap) serializable3);
                    iLiveDouPlusService3.logEvent(true, "live_ad", "exit", extraObtain3.map());
                }
            }
        }
        C919930ZwC c919930ZwCLIZ = C919930ZwC.LIZ.LIZ();
        Long lValueOf = Long.valueOf(this.session.LJIIL);
        c919930ZwCLIZ.getClass();
        if (lValueOf != null) {
            lValueOf.longValue();
        }
        DouPlusUtil.LIZ(this.args, this.session.LJI);
    }

    private final void observeWithinFragment() {
        MutableLiveData<Boolean> stopped;
        MutableLiveData<Boolean> reset;
        LifecycleOwner lifecycleOwner = this.session.LJLLILLLL;
        if (lifecycleOwner == null) {
            return;
        }
        this.hub.LIZ.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 31));
        this.hub.LJIILLIIL.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 57));
        this.hub.LJJIII.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 58));
        this.hub.getEnterFailed().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 59));
        this.hub.LJI.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 42));
        IRoomEventHub playerHub = getPlayerHub();
        if (playerHub != null && (reset = playerHub.getReset()) != null) {
            reset.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 44));
        }
        this.hub.LJIJJ.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 46));
        this.hub.LIZIZ.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 48));
        this.hub.LJIJI.observe(lifecycleOwner, new Observer() { // from class: X.03Bq
            @Override // androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
            }
        });
        this.hub.LJJIJIIJI.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 28));
        this.hub.LJ.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 79));
        IRoomEventHub playerHub2 = getPlayerHub();
        if (playerHub2 != null && (stopped = playerHub2.getStopped()) != null) {
            stopped.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 29));
        }
        this.hub.LJIIIIZZ.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 80));
        this.hub.LJIIIZ.observeForever(new C1163804a9(new ALambdaS886S0100000_2(this, 79)));
        this.hub.LJJIIJ.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 54));
        this.hub.LJJIIZ.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 55));
        this.hub.LJII.observe(lifecycleOwner, new Observer() { // from class: X.04Qh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (obj != null) {
                    LiveStartRoomOptUtils.traceTime("pre show interact loaded ");
                }
            }
        });
        this.hub.LJIIJJI.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 56));
        this.hub.LJIIL.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 30));
        this.hub.LJIILIIL.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 32));
        this.hub.LJIILL.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 33));
        this.hub.LJIILJJIL.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 34));
    }

    public final void setFollowDisposable(Disposable disposable) {
        this.followDisposable = disposable;
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics$onRoomEnterV2$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public final void setEnterRoomTimeTracer(EnterRoomTimeTracer enterRoomTimeTracer) {
        Intrinsics.checkNotNullParameter(enterRoomTimeTracer, "<set-?>");
        this.enterRoomTimeTracer = enterRoomTimeTracer;
    }

    public void setStreamColorTracer(C902260ZKz c902260ZKz) {
        Intrinsics.checkNotNullParameter(c902260ZKz, "<set-?>");
        this.streamColorTracer = c902260ZKz;
    }

    public final void updateStartTime(long j) {
        EnterRoomTimeTracer enterRoomTimeTracer = this.enterRoomTimeTracer;
        if (enterRoomTimeTracer.LIZJ) {
            enterRoomTimeTracer.LIZIZ = j;
            enterRoomTimeTracer.LJIJ(EnterRoomTimeTracer.EventName.start_enter_room, j);
        }
    }

    public final void notifyMkInitRoom(long j) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onInitRoomStart(j, String.valueOf(System.currentTimeMillis()));
        }
    }

    private final void handleEcomMessage(IRoom iRoom) {
        Bundle bundleBinderData = LiveBundleOptUtils.getBundleBinderData(this.args, "live.intent.extra.ENTER_LIVE_EXTRA");
        IRoomCart roomCart = iRoom.getRoomCart();
        if (roomCart != null && roomCart.getShowCartExt() > 0 && iRoom.getId() == C278020AoH.LJIILL().LJFF && bundleBinderData != null) {
            bundleBinderData.putBoolean("recent_room_ecom", true);
        }
    }

    private final void registerPaidState(IRoom iRoom) {
        Disposable disposableSubscribe;
        Observable<Pair<PaidSceneEnum, PaidSceneState>> observablePc;
        Observable<Pair<PaidSceneEnum, PaidSceneState>> observableObserveOn;
        Disposable disposable = this.paidStateDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        C07PH c07phRg = C07NN.LIZLLL(this.session.LJI).Rg();
        if (c07phRg != null && (observablePc = c07phRg.Pc()) != null && (observableObserveOn = observablePc.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS476S0200000_3(this, iRoom, 55), 60));
        } else {
            disposableSubscribe = null;
        }
        this.paidStateDisposable = disposableSubscribe;
    }

    public final void assignLogInfoForRoom(Room room) {
        if (room == null) {
            return;
        }
        room.setUserFrom(this.userFrom);
        room.setRequestId(this.requestId);
        room.setLog_pb(this.logPb);
        room.setLabels(this.roomLabels);
        room.setSourceType(this.sourceType);
        if (!TextUtils.isEmpty(this.privateInfo)) {
            room.setPrivateInfo(this.privateInfo);
        }
    }

    private final Map<String, String> getPlayerEventMap(boolean z) {
        String rtmpPullUrl;
        String multiStreamData;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("event_page", "live_detail");
        pairArr[1] = TuplesKt.to("time", String.valueOf(System.currentTimeMillis()));
        StreamUrl streamUrl = this.session.LJJJJZ;
        String defaultQuality = null;
        if (streamUrl != null) {
            rtmpPullUrl = streamUrl.getRtmpPullUrl();
        } else {
            rtmpPullUrl = null;
        }
        pairArr[2] = TuplesKt.to("url", rtmpPullUrl);
        StreamUrl streamUrl2 = this.session.LJJJJZ;
        if (streamUrl2 != null) {
            multiStreamData = streamUrl2.getMultiStreamData();
        } else {
            multiStreamData = null;
        }
        pairArr[3] = TuplesKt.to("pull_stream_data", multiStreamData);
        StreamUrl streamUrl3 = this.session.LJJJJZ;
        if (streamUrl3 != null) {
            defaultQuality = streamUrl3.getDefaultQuality();
        }
        pairArr[4] = TuplesKt.to("default_resolution", defaultQuality);
        pairArr[5] = TuplesKt.to("is_success", String.valueOf(z));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    private final void updateStreamType(IRoom iRoom) {
        int i;
        RoomSession roomSession = this.session;
        if (roomSession.LJIJJLI) {
            this.enterRoomTimeTracer.LJIIJ = "vs_first_show";
        } else {
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, roomSession.LJI, 0L, 2);
            if (roomContextLIZLLL != null && roomContextLIZLLL.x2()) {
                this.enterRoomTimeTracer.LJIIJ = "vs_live_merge";
                i = 14;
                ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setStreamType(i);
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.session.LJI, 0L, 2);
            if (roomContextLIZLLL2 != null && roomContextLIZLLL2.x0()) {
                this.enterRoomTimeTracer.LJIIJ = "vs_first_show_merge";
            } else {
                EnterRoomTimeTracer enterRoomTimeTracer = this.enterRoomTimeTracer;
                LiveMode streamType = iRoom.getStreamType();
                enterRoomTimeTracer.getClass();
                if (streamType == null) {
                    streamType = LiveMode.VIDEO;
                }
                enterRoomTimeTracer.LJIIJ = String.valueOf(streamType.ordinal());
                ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setStreamType(iRoom.getStreamType());
                return;
            }
        }
        i = 15;
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).setStreamType(i);
    }

    public final void initRoomFilter(Bundle bundle) {
        ILiveLogFilter filter;
        String str;
        if (bundle == null || (filter = C2359291HGy.LIZLLL().getFilter(Room.class)) == null) {
            return;
        }
        String roomLogPb = this.logPb;
        String roomRequestId = this.requestId;
        filter.remove("request_id");
        if (!C277990AoE.LIZJ(bundle)) {
            filter.remove("live_window_mode");
        }
        filter.remove("log_pb");
        filter.remove("starlight_rank");
        if (TextUtils.isEmpty(roomLogPb)) {
            roomLogPb = bundle.getString("log_pb");
        }
        filter.put("log_pb", roomLogPb);
        if (TextUtils.isEmpty(roomRequestId)) {
            roomRequestId = bundle.getString("request_id");
        }
        filter.put("request_id", roomRequestId);
        if (TextUtils.isEmpty(roomRequestId)) {
            roomRequestId = ((C921690Zz2) filter).getRoomRequestId(String.valueOf(this.session.LJIIL));
        }
        if (TextUtils.isEmpty(roomLogPb)) {
            roomLogPb = ((C921690Zz2) filter).getRoomLogPb(String.valueOf(this.session.LJIIL));
        }
        if (filter instanceof C921690Zz2) {
            ((C921690Zz2) filter).addRoomLogPbMap(String.valueOf(this.session.LJIIL), roomLogPb, roomRequestId);
        }
        int i = KevaSpAopHook.getSharedPreferences(this.session.LIZ, "feed_live_span", 0).getInt("span_count", 0);
        if (i > 0) {
            if (i > 1) {
                str = "live_small_picture";
            } else {
                str = "live_big_picture";
            }
            filter.put("live_window_mode", str);
        }
        filter.put("gd_label", bundle.getString("gd_label", ""));
        filter.remove("card_id");
        filter.remove("card_position");
        String string = bundle.getString("card_id");
        if (string != null && (!StringsKt__StringsKt.isBlank(string))) {
            filter.put("card_id", string);
        }
        String string2 = bundle.getString("card_position");
        if (string2 != null && (true ^ StringsKt__StringsKt.isBlank(string2))) {
            filter.put("card_position", string2);
        }
        filter.remove("is_refresh");
        filter.put("is_refresh", this.args.getString("is_refresh", "0"));
        String string3 = bundle.getString("widget_enter_type", "");
        String string4 = bundle.getString("enter_component", "");
        filter.put("widget_enter_type", string3);
        filter.put("enter_component", string4);
    }

    public final void logDsrOnce(JSONObject jSONObject) {
        Map<String, String> mapEmptyMap;
        IAiService iAiService;
        if (C908210ZdI.LIZ.getValue().LIZJ() && jSONObject.has("sr_used")) {
            ILivePlayerClient iLivePlayerClientLJJIJ = this.session.LJJIJ();
            Long lValueOf = null;
            if (iLivePlayerClientLJJIJ != null && (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) != null) {
                mapEmptyMap = iAiService.findDynamicSRRecord(iLivePlayerClientLJJIJ);
            } else {
                mapEmptyMap = null;
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            map.put("sr_use_code", String.valueOf(jSONObject.optInt("sr_used")));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jSONObject.optInt("width"));
            sb.append('x');
            sb.append(jSONObject.optInt("height"));
            map.put("origin_resolution_ratio", StringBuilderCache.release(sb));
            StreamUrl streamUrl = this.session.LJJJJZ;
            if (streamUrl != null) {
                lValueOf = Long.valueOf(streamUrl.getId());
            }
            map.put("stream_id", String.valueOf(lValueOf));
            map.put("sr_use_fail_reason", String.valueOf(jSONObject.opt("sr_not_use_reason")));
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            map.putAll(mapEmptyMap);
            iLiveLoggerLIZLLL.sendLog("livesdk_dsr_resolution_change", map, Room.class);
        }
    }

    public final void logPushCheckLiveState(String str) {
        String str2;
        Map<String, String> map;
        Fragment parentFragment;
        Bundle arguments;
        String string;
        Fragment fragmentInvoke = this.session.LJJIJL.invoke();
        String str3 = "";
        if (fragmentInvoke != null && (parentFragment = fragmentInvoke.getParentFragment()) != null && (arguments = parentFragment.getArguments()) != null && (string = arguments.getString("livesdk_live_push_status", "")) != null) {
            str3 = string;
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String ownerUserIdString = null;
        if (filter != null && (map = filter.getMap()) != null) {
            str2 = map.get("enter_method");
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "push")) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Mob.Extra extraObtain = Mob.Extra.obtain();
            Room room = this.session.LJLLLLLL;
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            }
            extraObtain.put("anchor_id", ownerUserIdString);
            extraObtain.put("anchor_status", str);
            extraObtain.put("room_id", String.valueOf(this.session.LJIIL));
            extraObtain.put("push_lookup_status", str3);
            iLiveLoggerLIZLLL.sendLog("livesdk_push_error", extraObtain.map(), new Object[0]);
        }
    }

    public final void logSrOnce(JSONObject jSONObject) {
        IPlayerLogger iPlayerLoggerLogger;
        IPlayerLogger iPlayerLoggerLogger2;
        if (jSONObject.optInt("sr_used") == 1) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jSONObject.optInt("width"));
            sb.append('x');
            sb.append(jSONObject.optInt("height"));
            iLiveLoggerLIZLLL.sendLog("livesdk_resolution_change", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("origin_resolution_ratio", StringBuilderCache.release(sb))), Room.class);
            ILivePlayerClient iLivePlayerClientLJJIJ = this.session.LJJIJ();
            if (iLivePlayerClientLJJIJ != null && (iPlayerLoggerLogger2 = iLivePlayerClientLJJIJ.logger()) != null) {
                iPlayerLoggerLogger2.logPlayerClient("play stop! enable sr!", null, true, "");
            }
        }
        if (jSONObject.optInt("sharpen_used") == 1) {
            ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(jSONObject.optInt("width"));
            sb2.append('x');
            sb2.append(jSONObject.optInt("height"));
            map.put("origin_resolution_ratio", StringBuilderCache.release(sb2));
            iLiveLoggerLIZLLL2.sendLog("livesdk_sharp_change", map, Room.class);
            ILivePlayerClient iLivePlayerClientLJJIJ2 = this.session.LJJIJ();
            if (iLivePlayerClientLJJIJ2 != null && (iPlayerLoggerLogger = iLivePlayerClientLJJIJ2.logger()) != null) {
                iPlayerLoggerLogger.logPlayerClient("play stop! enable sharpen!", null, true, "");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x03c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateRoomFilter(com.bytedance.android.livesdkapi.depend.model.live.IRoom r14) {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics.updateRoomFilter(com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    public final void logSlideSource(String str, long j) {
        if (this.args.getInt("slide_to_room_source") == 1) {
            C2359291HGy.LIZLLL().sendLog("livesdk_show_next_room", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", "live_merge"), TuplesKt.to("enter_method", "common_area"), TuplesKt.to("action_type", "draw"), TuplesKt.to("anchor_id", str), TuplesKt.to("room_id", String.valueOf(j))), new C274770Aj2());
        }
    }

    public final void logRoomExit(long j, RoomError roomError) {
        boolean z;
        Object obj;
        Object obj2;
        String str;
        Intrinsics.checkNotNullParameter(roomError, "roomError");
        if (!this.isRoomExitReported) {
            Boolean enable = C283170Awa.LIZJ;
            Intrinsics.checkNotNullExpressionValue(enable, "enable");
            if (enable.booleanValue()) {
                try {
                    if (this.playerMonitor.LJFF != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str2 = "0";
                    if (!z) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    if (!this.enterRoomMonitor.LJIJJ) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    String strValueOf = String.valueOf(this.roomLogger.getDuration());
                    RoomSession roomSession = this.session;
                    if (roomSession.LLIIJI) {
                        str2 = ProfileManager.VERSION;
                    }
                    DataCenter dataCenter = roomSession.LJI;
                    String str3 = "unknown";
                    if (dataCenter != null && (str = (String) dataCenter.get("data_live_enter_type_correct", "unknown")) != null) {
                        str3 = str;
                    }
                    C283170Awa.LJ(j, roomError, this.session, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_enter_return", obj), TuplesKt.to("has_first_frame", obj2), TuplesKt.to("total_duration", strValueOf), TuplesKt.to("is_back_room", str2), TuplesKt.to("action_type", str3)));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.liv43", "lroexi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.isRoomExitReported = true;
            }
        }
    }

    public final void tryStopTrace(boolean z, boolean z2) {
        if (z) {
            this.isFirstFrame = z;
        }
        if (z2) {
            this.isEnterRoom = z2;
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Oqo
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            if (Intrinsics.areEqual(this.session.LJ.LJIILLIIL.getValue(), Boolean.FALSE) && this.tryToStopTrace && this.isFirstFrame) {
                sendOrUpdateVrBgEvent();
                this.enterRoomTimeTracer.LJIIIZ = this.args.getBoolean("live.intent.extra.EXTRA_LIVE_SCHEMA_ENTER_REQUEST_PULL", false);
                this.enterRoomTimeTracer.LJIJI(this.session.LJJIJ(), null);
                this.tryToStopTrace = false;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(this.session.LJ.LJIILLIIL.getValue(), Boolean.FALSE) || !this.tryToStopTrace || !this.isFirstFrame || !this.isEnterRoom) {
            return;
        }
        sendOrUpdateVrBgEvent();
        this.enterRoomTimeTracer.LJIIIZ = this.args.getBoolean("live.intent.extra.EXTRA_LIVE_SCHEMA_ENTER_REQUEST_PULL", false);
        this.enterRoomTimeTracer.LJIJI(this.session.LJJIJ(), null);
        this.tryToStopTrace = false;
    }

    public LiveRoomMetrics(RoomSession session, LiveZygoteEventHub hub) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.session = session;
        this.hub = hub;
        Bundle bundle = session.LIZIZ;
        this.args = bundle;
        this.playerMonitor = new LivePlayerMonitor();
        this.enterRoomMonitor = new C919420ZvN();
        this.mCompositDispose = new CompositeDisposable();
        EnterRoomTimeTracer enterRoomTimeTracer = new EnterRoomTimeTracer();
        boolean z = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_IS_SCREEN_SHOT");
        boolean z2 = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_IS_THIRD_PARTY");
        enterRoomTimeTracer.LJIIL = z;
        enterRoomTimeTracer.LJIILIIL = z2;
        this.enterRoomTimeTracer = enterRoomTimeTracer;
        this.streamColorTracer = new C902260ZKz();
        this.cameraSwitchTimeTracer = (ICameraSwitchTimeExternalService) VSScopeUtil.INSTANCE.provideService(ICameraSwitchTimeExternalService.class);
        this.requestId = session.LJFF.getRequestId();
        this.logPb = session.LJFF.getLogPb();
        this.userFrom = session.LJFF.getUserFrom();
        this.sourceType = session.LJFF.getSourceType();
        this.roomLabels = bundle.getString("live.intent.extra.ROOM_LABELS", null);
        this.privateInfo = bundle.getString("live.intent.extra.PRIVATE_INFO");
        this.enterFromRecommend = session.LJFF.getEnterFromRecommend();
        session.LJFF.getEnterMerge();
        session.LJFF.getEnterMethod();
        session.LJFF.getEnterLiveSource();
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        enterLiveExtra = enterLiveExtra == null ? new Bundle() : enterLiveExtra;
        String string = bundle.getString("widget_enter_type");
        String string2 = bundle.getString("enter_component");
        bundle.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        bundle.getString("scene_id");
        bundle.getBoolean("live.intent.extra.IS_THIRD_PARTY", false);
        bundle.getLong("preview_coupon_id");
        String string3 = bundle.getString("preview_extra_info_amt", "");
        if (!TextUtils.isEmpty(string3)) {
            enterLiveExtra.putString("preview_extra_info_amt", string3);
        }
        if (!TextUtils.isEmpty(string)) {
            enterLiveExtra.putString("widget_enter_type", string);
        }
        if (!TextUtils.isEmpty(string2)) {
            enterLiveExtra.putString("enter_component", string2);
        }
        bundle.getString("click_moment", "");
        this.roomLogger = new C920930Zxo(this.args, this.session);
        if (session.LJI != null) {
            session.getClass();
        }
        this.vsLogger = null;
        VrUtils vrUtils = VrUtils.LIZ;
        if (enterLiveExtra.containsKey("vr_type")) {
            VrUtils.LIZIZ = enterLiveExtra.getInt("vr_type");
        }
        initRoomFilter(enterLiveExtra);
        observeWithinFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initEnterRoomMonitor(com.bytedance.android.livesdk.chatroom.room.RoomSession r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics.initEnterRoomMonitor(com.bytedance.android.livesdk.chatroom.room.RoomSession, boolean):void");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public void onRoomEnterV2(Room room, EnterExtra enterExtra) throws JSONException {
        String enterMerge;
        String enterMethod;
        String strBuildPullUrl;
        String enterMerge2;
        String enterMethod2;
        InterfaceC919910ZwA interfaceC919910ZwACreateStyleMonitor;
        MutableLiveData<Boolean> firstFrame;
        Boolean value;
        IAppBehaviorLogManager appBehaviorLogManager;
        String enterMerge3;
        String enterMethod3;
        DataCenter dataCenter;
        String str;
        RoomEnterInfo roomEnterInfo;
        RoomEnterInfo roomEnterInfo2;
        C789810Uro c789810UroLJJIIJ;
        IRoomUtils roomUtils;
        String enterMerge4;
        String enterMethod4;
        String str2;
        DataCenter dataCenter2;
        RoomEnterInfo roomEnterInfo3;
        RoomEnterInfo roomEnterInfo4;
        InterfaceC1162204Zt<Map<String, String>> interfaceC1162204ZtGl1;
        Map<String, String> value2;
        String str3;
        Long longOrNull;
        AbstractC1816306xC abstractC1816306xC;
        String str4;
        String str5;
        RoomEnterInfo roomEnterInfo5;
        RoomEnterInfo roomEnterInfo6;
        RoomEnterInfo roomEnterInfo7;
        RoomEnterInfo roomEnterInfo8;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        String anchorId = room.getAnchorId();
        Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
        logSlideSource(anchorId, room.getId());
        LivePlayerMonitor livePlayerMonitor = this.playerMonitor;
        RoomSession roomSession = this.session;
        if (roomSession != null && (roomEnterInfo8 = roomSession.LJFF) != null) {
            enterMerge = roomEnterInfo8.getEnterMerge();
        } else {
            enterMerge = null;
        }
        RoomSession roomSession2 = this.session;
        if (roomSession2 != null && (roomEnterInfo7 = roomSession2.LJFF) != null) {
            enterMethod = roomEnterInfo7.getEnterMethod();
        } else {
            enterMethod = null;
        }
        livePlayerMonitor.LJJIFFI(this.session.LJFF.LJJI, enterMerge, enterMethod);
        this.enterRoomMonitor.LIZLLL("apiDuration");
        LivePlayerMonitor livePlayerMonitor2 = this.playerMonitor;
        long id = room.getId();
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        if (room2 != null) {
            strBuildPullUrl = room2.buildPullUrl();
        } else {
            strBuildPullUrl = null;
        }
        RoomSession roomSession3 = this.session;
        if (roomSession3 != null && (roomEnterInfo6 = roomSession3.LJFF) != null) {
            enterMerge2 = roomEnterInfo6.getEnterMerge();
        } else {
            enterMerge2 = null;
        }
        RoomSession roomSession4 = this.session;
        if (roomSession4 != null && (roomEnterInfo5 = roomSession4.LJFF) != null) {
            enterMethod2 = roomEnterInfo5.getEnterMethod();
        } else {
            enterMethod2 = null;
        }
        int i = this.session.LJFF.LJJI;
        if (!livePlayerMonitor2.LIZJ) {
            livePlayerMonitor2.LIZJ = true;
            C273120AgN c273120AgN = livePlayerMonitor2.LIZ;
            if (c273120AgN != null) {
                str4 = c273120AgN.LIZ;
            } else {
                str4 = "other";
            }
            long jLJIJ = livePlayerMonitor2.LJIJ();
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "enter_room_type", str4);
            BaseMonitor.LJIILIIL(jSONObject, "room_id", id);
            BaseMonitor.LJIILJJIL(jSONObject, "pull_url", strBuildPullUrl);
            if (!NetworkSettingKeys.ENABLE_PB_REQUESTS.getValue().booleanValue()) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            BaseMonitor.LJIILJJIL(jSONObject, "enable_pb", str5);
            BaseMonitor.LJIIL(jSONObject, "is_auto_enter", i);
            livePlayerMonitor2.LJIIZILJ(enterMerge2, enterMethod2, jSONObject);
            InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
            if (interfaceC919900Zw9LJII != null) {
                interfaceC919900Zw9LJII.xi(0, jLJIJ, jSONObject);
            } else {
                C936910aNa.LJIIJ("ttlive_audience_enter_room_all", 0, jLJIJ, jSONObject);
            }
        }
        assignLogInfoForRoom((Room) ModelXCastToKt.toModel(room));
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(RecommendSourceLog.class);
        if ((filter instanceof C0B0B) && (abstractC1816306xC = (AbstractC1816306xC) filter) != null) {
            RecommendSourceLog recommendSourceLog = new RecommendSourceLog(this.roomLogger.LJIIL());
            Map<String, String> map = abstractC1816306xC.LIZ;
            if (StringUtils.equal(recommendSourceLog.source, "pop_card")) {
                map.put("is_popcard", ProfileManager.VERSION);
            } else {
                map.remove("is_popcard");
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_room_enter_success", new C274780Aj3(), Room.class);
        updateRoomFilter(room);
        SchemaStreamRequestManager value3 = SchemaStreamRequestManager.LJIIJ.getValue();
        if (room.getRoomId() == value3.LIZIZ && value3.LJ != SchemaStreamRequestManager.State.InActive) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (value3.LJ == SchemaStreamRequestManager.State.Done) {
                linkedHashMap.put("done", ProfileManager.VERSION);
                linkedHashMap.put("duration", String.valueOf(value3.LJII));
                interfaceC919910ZwACreateStyleMonitor = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtGl1 = roomContextLIZLLL.Gl1()) != null && (value2 = interfaceC1162204ZtGl1.getValue()) != null && (str3 = value2.get("enter_api_time_cost")) != null && str3.length() != 0 && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                    linkedHashMap.put("diff", String.valueOf(longOrNull.longValue() - value3.LJII));
                }
            } else {
                interfaceC919910ZwACreateStyleMonitor = null;
                linkedHashMap.put("done", "0");
            }
            SchemaStreamRequestManager.LIZ(linkedHashMap.toString());
            C2359291HGy.LIZLLL().sendLog("livesdk_schema_request_stream", linkedHashMap, Room.class, C274780Aj3.class);
        } else {
            interfaceC919910ZwACreateStyleMonitor = null;
        }
        value3.LIZLLL();
        this.followDisposable = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LJIIIZ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS355S0000000_3.get$arr$(220), 60), new AConsumerS109S0100000_22((Function1) AnonymousClass2.INSTANCE, 60));
        updateStreamType(room);
        this.enterRoomTimeTracer.LJIIJJI = String.valueOf(room.getLiveRoomMode());
        EnterRoomTimeTracer enterRoomTimeTracer = this.enterRoomTimeTracer;
        enterRoomTimeTracer.LJIJJLI = this.session.LLIIIZ;
        enterRoomTimeTracer.LJJIIJ = Boolean.valueOf(room.isCompoundScene());
        boolean z = this.args.getBoolean("mic_room_block", false);
        this.session.getClass();
        this.roomLogger.LJJII((Room) ModelXCastToKt.toModel(room), false, true, z);
        registerPaidState(room);
        tryStopTrace(false, true);
        handleEcomMessage(room);
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        String str6 = "click";
        if (iRoomModuleService != null && (roomUtils = iRoomModuleService.getRoomUtils()) != null) {
            long id2 = room.getId();
            RoomSession roomSession5 = this.session;
            if (roomSession5 == null || (roomEnterInfo4 = roomSession5.LJFF) == null || (enterMerge4 = roomEnterInfo4.getEnterMerge()) == null) {
                enterMerge4 = "";
            }
            RoomSession roomSession6 = this.session;
            if (roomSession6 == null || (roomEnterInfo3 = roomSession6.LJFF) == null || (enterMethod4 = roomEnterInfo3.getEnterMethod()) == null) {
                enterMethod4 = "";
            }
            RoomSession roomSession7 = this.session;
            if (roomSession7 == null || (dataCenter2 = roomSession7.LJI) == null || (str2 = (String) dataCenter2.get("data_live_enter_type_correct", "")) == null) {
                str2 = "click";
            }
            roomUtils.onEnterRoom(id2, enterMerge4, enterMethod4, str2);
        }
        C04MP c04mp = this.roomLogger;
        if (c04mp != null && (c789810UroLJJIIJ = c04mp.LJJIIJ()) != null) {
            c789810UroLJJIIJ.LIZ(C0UQW.class, new AConsumerS106S0100000_19(c789810UroLJJIIJ, 7));
            c789810UroLJJIIJ.LIZ(C0UQY.class, new AConsumerS106S0100000_19(c789810UroLJJIIJ, 8));
            c789810UroLJJIIJ.LIZ(AppLifecycleEvent.class, new AConsumerS106S0100000_19(c789810UroLJJIIJ, 9));
        }
        IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService2 != null && (appBehaviorLogManager = iRoomModuleService2.getAppBehaviorLogManager()) != null) {
            long id3 = room.getId();
            RoomSession roomSession8 = this.session;
            if (roomSession8 == null || (roomEnterInfo2 = roomSession8.LJFF) == null || (enterMerge3 = roomEnterInfo2.getEnterMerge()) == null) {
                enterMerge3 = "";
            }
            RoomSession roomSession9 = this.session;
            if (roomSession9 == null || (roomEnterInfo = roomSession9.LJFF) == null || (enterMethod3 = roomEnterInfo.getEnterMethod()) == null) {
                enterMethod3 = "";
            }
            RoomSession roomSession10 = this.session;
            if (roomSession10 != null && (dataCenter = roomSession10.LJI) != null && (str = (String) dataCenter.get("data_live_enter_type_correct", "")) != null) {
                str6 = str;
            }
            appBehaviorLogManager.onEnterRoom(id3, enterMerge3, enterMethod3, str6);
        }
        if (VSMediaUIConfigHelper.LIZJ(this.session.LJI)) {
            InterfaceC18559078o interfaceC18559078o = (InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class);
            if (interfaceC18559078o != null) {
                interfaceC919910ZwACreateStyleMonitor = interfaceC18559078o.createStyleMonitor(this.session.LJI);
            }
            this.vsStyleMonitor = interfaceC919910ZwACreateStyleMonitor;
            if (interfaceC919910ZwACreateStyleMonitor != null) {
                interfaceC919910ZwACreateStyleMonitor.LJL(room);
            }
            IRoomEventHub playerHub = getPlayerHub();
            if (playerHub != null && (firstFrame = playerHub.getFirstFrame()) != null && (value = firstFrame.getValue()) != null) {
                boolean zBooleanValue = value.booleanValue();
                InterfaceC919910ZwA interfaceC919910ZwA = this.vsStyleMonitor;
                if (interfaceC919910ZwA != null) {
                    interfaceC919910ZwA.onFirstFrame(zBooleanValue);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPaidStateChange(com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState r7, com.bytedance.android.livesdkapi.depend.model.live.IRoom r8, com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r9) {
        /*
            r6 = this;
            r2 = 0
            if (r7 == 0) goto L16
            java.lang.String r1 = r7.getName()
        L7:
            com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState r0 = r6.lastPaidState
            if (r0 == 0) goto Lf
            java.lang.String r2 = r0.getName()
        Lf:
            boolean r0 = android.text.TextUtils.equals(r1, r2)
            if (r0 == 0) goto L18
            return
        L16:
            r1 = r2
            goto L7
        L18:
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r0 = com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum.PAID_ROOM
            r5 = 1
            r4 = 0
            if (r9 != r0) goto L46
            if (r7 == 0) goto L56
            boolean r0 = r7.hasFullRight()
            if (r0 != r5) goto L48
            boolean r0 = r6.logAudienceEnterForPaid
            if (r0 != 0) goto L46
            r6.logAudienceEnterForPaid = r5
            X.04MP r3 = r6.roomLogger
            java.lang.Object r2 = com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.toModel(r8)
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r2
            android.os.Bundle r1 = r6.args
            java.lang.String r0 = "mic_room_block"
            boolean r0 = r1.getBoolean(r0, r4)
            r3.LJJII(r2, r4, r4, r0)
            io.reactivex.disposables.Disposable r0 = r6.paidStateDisposable
            if (r0 == 0) goto L46
            r0.dispose()
        L46:
            if (r7 == 0) goto L56
        L48:
            boolean r0 = r7.isTempWatchEnd()
            if (r0 != r5) goto L56
            X.04MP r0 = r6.roomLogger
            r0.LJIJJ()
        L53:
            r6.lastPaidState = r7
            return
        L56:
            X.04MP r0 = r6.roomLogger
            r0.LJIJ()
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics.onPaidStateChange(com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState, com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum):void");
    }

    public static /* synthetic */ Map getPlayerEventMap$default(LiveRoomMetrics liveRoomMetrics, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return liveRoomMetrics.getPlayerEventMap(z);
    }

    private final void monitorEnterFailedForSafetyReason(RoomError roomError, String str, long j, IRoom iRoom) {
        String str2;
        String ownerUserIdString;
        int i = roomError.LIZIZ;
        if (i != 127) {
            if (i == 128) {
                str2 = "ttlive_teen_enter_live_room_success";
            } else {
                return;
            }
        } else {
            str2 = "ttlive_enter_privateAccount_live_room_success";
        }
        HashMap map = new HashMap();
        map.put("user_id", str);
        map.put("room_id", Long.valueOf(j));
        if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        map.put("anchor_id", ownerUserIdString);
        C936910aNa.LJII(str2, 0, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0209  */
    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRoomExitV2(final long r32, java.lang.String r34, boolean r35, com.bytedance.android.livesdkapi.depend.model.live.Room r36, final com.bytedance.android.livesdk.room.data.RoomError r37, com.bytedance.android.livesdk.room.data.EndReason r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics.onRoomExitV2(long, java.lang.String, boolean, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.room.data.RoomError, com.bytedance.android.livesdk.room.data.EndReason):void");
    }
}
