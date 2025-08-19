package com.bytedance.android.livesdk.chatroom.resolution;

import X.AnonymousClass0760;
import X.C04YG;
import X.C06RT;
import X.C06Z7;
import X.C078W;
import X.C0C7G;
import X.C0ZLC;
import X.C0ZLD;
import X.C0ZNJ;
import X.C1163704a8;
import X.C1634230sWI;
import X.C1756906nc;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C277790Anu;
import X.C289860BHp;
import X.C442650HHg;
import X.C902140ZKn;
import X.C907770Zca;
import X.C907830Zcg;
import X.C940140aSn;
import X.InterfaceC1162204Zt;
import X.InterfaceC1876707Go;
import X.InterfaceC281700AuD;
import X.InterfaceC912590ZkM;
import X.InterfaceC918970Zue;
import X.InterfaceC948620agT;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.event.LiveBackgroundVideoQualityEvent;
import com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.ILoggerDepend;
import com.bytedance.android.livesdk.api.LoggerDependHolder;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.PullStreamUpdateMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.SwitchResolutionResult;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS53S1000000_2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class AudienceVideoResolutionManager {
    public static int LIZIZ;
    public static LiveCoreSDKData.Quality LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static volatile boolean LJII;
    public static volatile Disposable LJIIIZ;
    public static Disposable LJIIJ;
    public static volatile Disposable LJIIJJI;
    public static Disposable LJIIL;
    public static Disposable LJIILJJIL;
    public static WeakReference<Room> LJIILL;
    public static WeakReference<DataCenter> LJIILLIIL;
    public static Disposable LJIJI;
    public static final HashMap<String, String> LJIL;
    public static final HashMap<String, String> LJJ;
    public static final HashMap<String, String> LJJI;
    public static long LJJIFFI;
    public static Lambda LJJII;
    public static final Function0<Unit> LJJIII;
    public static final AudienceVideoResolutionManager LIZ = new AudienceVideoResolutionManager();
    public static final ArrayList<LiveCoreSDKData.Quality> LIZJ = new ArrayList<>();
    public static String LJIIIIZZ = "";
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(439));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(440));
    public static final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(438));
    public static int LJIJJ = 1;
    public static final AutoResolutionManager LJIJJLI = InnerResolutionProcessor.LJI;

    public static boolean LJIILIIL() {
        if (LJIJJLI == null || AutoResolutionManager.LIZJ() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        Integer value = new SSettingKey<Integer>() { // from class: X.0Zce
        }.getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final LiveCoreSDKData.Quality LIZLLL() {
        String currentResolution;
        LiveCoreSDKData.Quality next;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null || (currentResolution = currentClient.getCurrentResolution()) == null) {
            currentResolution = "origin";
        }
        Iterator<LiveCoreSDKData.Quality> it = LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.sdkKey, currentResolution)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LiveCoreSDKData.Quality quality = next;
        if (quality == null) {
            return LIZLLL;
        }
        return quality;
    }

    @JvmStatic
    public static final LiveCoreSDKData.Quality LIZIZ() {
        String currentResolution;
        DataCenter dataCenter;
        IPlayerProgressService iPlayerProgressServiceLLILL;
        IQuality iQualitySeekWithForceResolution;
        WeakReference<DataCenter> weakReference = LJIILLIIL;
        LiveCoreSDKData.Quality quality = null;
        if (weakReference != null && (dataCenter = weakReference.get()) != null && (iPlayerProgressServiceLLILL = ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLILL(dataCenter)) != null && (iQualitySeekWithForceResolution = iPlayerProgressServiceLLILL.seekWithForceResolution()) != null) {
            if (!(iQualitySeekWithForceResolution instanceof LiveCoreSDKData.Quality)) {
                return null;
            }
            return (LiveCoreSDKData.Quality) iQualitySeekWithForceResolution;
        }
        AutoResolutionManager autoResolutionManager = LJIJJLI;
        if (autoResolutionManager != null && AutoResolutionManager.LIZJ() > 0) {
            return autoResolutionManager.d;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null || (currentResolution = currentClient.getCurrentResolution()) == null) {
            currentResolution = "origin";
        }
        Iterator<LiveCoreSDKData.Quality> it = LIZJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            LiveCoreSDKData.Quality next = it.next();
            if (Intrinsics.areEqual(next.sdkKey, currentResolution)) {
                quality = next;
                break;
            }
        }
        LiveCoreSDKData.Quality quality2 = quality;
        if (quality2 == null) {
            return LIZLLL;
        }
        return quality2;
    }

    public static void LJIIL() {
        IRoomEventHub eventHub;
        ILivePlayerClient currentClient;
        LifecycleOwner lifecycleOwner;
        Boolean value = C0ZLC.LIZ.getValue();
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (eventHub = currentClient2.getEventHub()) != null && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (lifecycleOwner = currentClient.getLifecycleOwner()) != null) {
            eventHub.getPlayResume().observe(lifecycleOwner, new AObjectS142S0100000_2(value, 25));
            eventHub.getDisableResolutionList().observe(lifecycleOwner, new C1163704a8(AFLambdaS354S0000000_2.get$arr$(46)));
            if (value.booleanValue()) {
                eventHub.getPlayerMediaError().observe(lifecycleOwner, new Observer() { // from class: X.04Sz
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        String str = (String) obj;
                        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
                        Intrinsics.checkNotNull(str);
                        audienceVideoResolutionManager.getClass();
                        AudienceVideoResolutionManager.LJIJJ(str);
                    }
                });
                eventHub.getPlayComplete().observe(lifecycleOwner, new Observer() { // from class: X.04T0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            AudienceVideoResolutionManager.LIZ.getClass();
                            AudienceVideoResolutionManager.LJIJJ("complete");
                        }
                    }
                });
                eventHub.getSwitchResolutionResult().observe(lifecycleOwner, new Observer() { // from class: X.04Sy
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        if (!((SwitchResolutionResult) obj).isSuccess()) {
                            AudienceVideoResolutionManager.LIZ.getClass();
                            AudienceVideoResolutionManager.LJIJJ("switch_error");
                        }
                    }
                });
            }
        }
    }

    @JvmStatic
    public static final void LJIILL() {
        LiveMode liveMode;
        String log_pb;
        Room room;
        DataCenter dataCenter;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("show_type", "icon");
        WeakReference<DataCenter> weakReference = LJIILLIIL;
        if (weakReference != null && (dataCenter = weakReference.get()) != null) {
            liveMode = (LiveMode) dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        } else {
            liveMode = null;
        }
        map.put("live_type", C0C7G.LIZ(liveMode));
        WeakReference<Room> weakReference2 = LJIILL;
        if (weakReference2 == null || (room = weakReference2.get()) == null || (log_pb = room.getLog_pb()) == null) {
            log_pb = "";
        }
        map.put("log_pb", log_pb);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        iLiveLoggerLIZLLL.sendLog("livesdk_definition_setting_button", map, Room.class, c274780Aj3);
    }

    @JvmStatic
    public static final boolean LJIL() {
        LIZ.getClass();
        if (LJ()) {
            ArrayList<LiveCoreSDKData.Quality> arrayList = LIZJ;
            if (!arrayList.isEmpty()) {
                if (!arrayList.isEmpty()) {
                    Iterator<LiveCoreSDKData.Quality> it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next().enable) {
                            if (LIZJ.size() <= 1) {
                                return false;
                            }
                            return true;
                        }
                    }
                }
                ALogger.d("audience_resolution", "resolution icon can show -> false, no enable resolution");
                return false;
            }
        }
        ALogger.d("audience_resolution", "resolution icon can show -> false, disable or empty resolution list");
        return false;
    }

    static {
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("240p", "流畅 240P"), TuplesKt.to("360p", "标清 360P"), TuplesKt.to("480p", "标清 480P"), TuplesKt.to("540p", "高清 540P"), TuplesKt.to("720p", "高清 720P"), TuplesKt.to("1080p", "蓝光 1080P"), TuplesKt.to("1080p 50fps", "蓝光 1080P"), TuplesKt.to("1080p 60fps", "蓝光 1080P"), TuplesKt.to("1080p 120fps", "蓝光 1080P"), TuplesKt.to("2k", "2K"), TuplesKt.to("4k", "超高清 4K"), TuplesKt.to("2k 50fps", "2K"), TuplesKt.to("4k 50fps", "超高清 4K"), TuplesKt.to("2k 60fps", "2K"), TuplesKt.to("4k 60fps", "4K"), TuplesKt.to("2k 120fps", "2K"), TuplesKt.to("4k 120fps", "4K"), TuplesKt.to("hdr", "音画增强"));
        LJIL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("240p", "流畅 240P"), TuplesKt.to("360p", "标清 360P"), TuplesKt.to("480p", "标清 480P"), TuplesKt.to("540p", "高清 540P"), TuplesKt.to("720p", "高清 720P"), TuplesKt.to("1080p", "蓝光 1080P"), TuplesKt.to("1080p 50fps", "蓝光 1080P 50帧"), TuplesKt.to("1080p 60fps", "蓝光 1080P 60帧"), TuplesKt.to("1080p 120fps", "蓝光 1080P 120帧"), TuplesKt.to("2k", "2K"), TuplesKt.to("4k", "超高清 4K"), TuplesKt.to("2k 50fps", "2K 50帧"), TuplesKt.to("4k 50fps", "超高清 4K 50帧"), TuplesKt.to("2k 60fps", "2K 60帧"), TuplesKt.to("4k 60fps", "4K 60帧"), TuplesKt.to("2k 120fps", "2K 120帧"), TuplesKt.to("4k 120fps", "4K 120帧"), TuplesKt.to("hdr", "音画增强"));
        LJJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("标清", "标清 360P"), TuplesKt.to("高清", "高清 480P"), TuplesKt.to("超清", "超清 720P"), TuplesKt.to("蓝光", "蓝光 1080P"), TuplesKt.to("原画", "原画"), TuplesKt.to("超高清", "超高清 4K"), TuplesKt.to("ld", "标清 360P"), TuplesKt.to("sd", "高清 480P"), TuplesKt.to("hd", "超清 720P"), TuplesKt.to("fhd", "HDR"), TuplesKt.to("uhd", "蓝光 1080P"), TuplesKt.to("origin", "原画"), TuplesKt.to("hdr", "音画增强"));
        LJJI = MapsKt__MapsKt.hashMapOf(TuplesKt.to("标清", "标清 360P"), TuplesKt.to("高清", "高清 480P"), TuplesKt.to("超清", "超清 720P"), TuplesKt.to("蓝光", "蓝光 1080P"), TuplesKt.to("原画", "原画"), TuplesKt.to("fhd", "HDR"), TuplesKt.to("hdr", "音画增强"));
        C907830Zcg c907830Zcg = C907830Zcg.LIZ;
        if (c907830Zcg.getValue().LIZ()) {
            c907830Zcg.getValue().getClass();
        }
        LJJIFFI = -1L;
        LJJII = AFLambdaS320S0000000_22.get$arr$(441);
        LJJIII = AFLambdaS320S0000000_22.get$arr$(442);
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x021d, code lost:
    
        if (r7 == (r8.size() - 1)) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x021f, code lost:
    
        r5.add(r7, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01fd, code lost:
    
        if (r7 != r6) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019d  */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJI() {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJI():java.util.List");
    }

    public static void LJJIIZ(List list) {
        ArrayList<LiveCoreSDKData.Quality> arrayList = LIZJ;
        arrayList.clear();
        arrayList.addAll(CollectionsKt___CollectionsKt.reversed(list));
    }

    @JvmStatic
    public static final String LJFF(String str) {
        if (str == null) {
            return "";
        }
        String str2 = LJJ.get(str);
        if (str2 != null) {
            return str2;
        }
        return str;
    }

    public static void LJJIIJZLJL(Room room) {
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> qualityList;
        if (room != null && (streamUrl = room.getStreamUrl()) != null && (qualityList = streamUrl.getQualityList()) != null) {
            LIZ.getClass();
            LJJIIZ(qualityList);
        }
    }

    public static void LJIJJ(String str) {
        DataCenter dataCenter;
        Boolean bool;
        WeakReference<DataCenter> weakReference = LJIILLIIL;
        if (weakReference != null) {
            dataCenter = weakReference.get();
        } else {
            dataCenter = null;
        }
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("action_switch_live_resolution_flag", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
            if (dataCenter != null) {
                dataCenter.lambda$put$1("action_switch_live_resolution_flag", Boolean.FALSE);
            }
            LJIIIIZZ(str);
        }
    }

    @JvmStatic
    public static final LiveCoreSDKData.Quality LIZJ(List<? extends LiveCoreSDKData.Quality> qualityList) {
        String currentResolution;
        DataCenter dataCenter;
        IPlayerProgressService iPlayerProgressServiceLLILL;
        IQuality iQualitySeekWithForceResolution;
        Intrinsics.checkNotNullParameter(qualityList, "qualityList");
        WeakReference<DataCenter> weakReference = LJIILLIIL;
        Object obj = null;
        if (weakReference != null && (dataCenter = weakReference.get()) != null && (iPlayerProgressServiceLLILL = ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLILL(dataCenter)) != null && (iQualitySeekWithForceResolution = iPlayerProgressServiceLLILL.seekWithForceResolution()) != null) {
            if (!(iQualitySeekWithForceResolution instanceof LiveCoreSDKData.Quality)) {
                return null;
            }
            return (LiveCoreSDKData.Quality) iQualitySeekWithForceResolution;
        }
        AutoResolutionManager autoResolutionManager = LJIJJLI;
        if (autoResolutionManager != null && AutoResolutionManager.LIZJ() > 0) {
            return autoResolutionManager.d;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null || (currentResolution = currentClient.getCurrentResolution()) == null) {
            currentResolution = "origin";
        }
        Iterator<T> it = qualityList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((LiveCoreSDKData.Quality) next).sdkKey, currentResolution)) {
                obj = next;
                break;
            }
        }
        LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) obj;
        if (quality == null) {
            return LIZLLL;
        }
        return quality;
    }

    public static void LJIIIIZZ(String reason) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchResolutionFail!! ");
        sb.append(reason);
        ALogger.d("audience_resolution", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = 0;
        if (LJJIFFI > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - LJJIFFI;
        }
        LJJIFFI = -1L;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        LiveCoreSDKData.Quality quality = LIZLLL;
        if (quality == null || (str = quality.name) == null) {
            str = "自动";
        }
        map.put("definition", str);
        map.put(Scene.SCENE_SERVICE, "live");
        iLiveLoggerLIZLLL.sendLog("livesdk_switch_resolution_fail", map, Room.class, C274780Aj3.class);
        LiveCoreSDKData.Quality quality2 = LIZLLL;
        if (quality2 == null || (str2 = quality2.name) == null) {
            str2 = "";
        }
        LJIJI(0, jCurrentTimeMillis, str2, reason);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static void LJIIIZ(String resolution) {
        LiveCoreSDKData.Quality quality;
        Room room;
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> qualityList;
        Object next;
        String str;
        String currentResolution;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        WeakReference<Room> weakReference = LJIILL;
        String str2 = null;
        if (weakReference != null && (room = weakReference.get()) != null && (streamUrl = room.getStreamUrl()) != null && (qualityList = streamUrl.getQualityList()) != null) {
            Iterator<T> it = qualityList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    LiveCoreSDKData.Quality quality2 = (LiveCoreSDKData.Quality) next;
                    if (quality2 != null) {
                        str = quality2.sdkKey;
                    } else {
                        str = null;
                    }
                    ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                    if (currentClient != null) {
                        currentResolution = currentClient.getCurrentResolution();
                    } else {
                        currentResolution = null;
                    }
                    if (TextUtils.equals(str, currentResolution)) {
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
        LiveCoreSDKData.Quality quality3 = LIZLLL;
        if (quality3 != null) {
            str2 = quality3.name;
        }
        if (Intrinsics.areEqual(str2, resolution)) {
            return;
        }
        if (quality != null) {
            LIZLLL = quality;
            LJJII.invoke();
            LJJIII.invoke();
        }
        if (LJJIFFI < 0) {
            return;
        }
        LJIJI(1, System.currentTimeMillis() - LJJIFFI, resolution, "");
        LJJIFFI = -1L;
    }

    @JvmStatic
    public static final void LJJ(String oldRoomResolution) {
        String currentResolution;
        Intrinsics.checkNotNullParameter(oldRoomResolution, "oldRoomResolution");
        if (!Intrinsics.areEqual(oldRoomResolution, "")) {
            LIZ.getClass();
            Lazy lazy = LJIILIIL;
            if (((Number) lazy.getValue()).intValue() >= 0) {
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient != null) {
                    currentResolution = currentClient.getCurrentResolution();
                } else {
                    currentResolution = null;
                }
                if (!Intrinsics.areEqual(currentResolution, oldRoomResolution)) {
                    if (((Number) lazy.getValue()).intValue() == 0) {
                        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
                        if (currentClient2 != null) {
                            currentClient2.switchResolution(oldRoomResolution, "share_player_resume", null);
                        }
                    } else {
                        ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
                        if (currentClient3 != null) {
                            currentClient3.smoothSwitchResolution(oldRoomResolution, 2, true);
                        }
                    }
                }
                Disposable disposable = LJIILJJIL;
                if (disposable != null) {
                    disposable.dispose();
                }
                LJIILJJIL = Observable.interval(700L, PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS53S1000000_2(oldRoomResolution, 1), 19));
            }
        }
    }

    @JvmStatic
    public static final void LJIIJJI(DataCenter dataCenter) {
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> qualityList;
        ILivePlayerClient currentClient;
        String currentResolution;
        LiveCoreSDKData.Quality next;
        C0ZNJ c0znj;
        NextLiveData<Boolean> nextLiveData;
        C0ZNJ c0znj2;
        NextLiveData<Boolean> nextLiveData2;
        ILivePlayerClient currentClient2;
        IBaseStreamUrl iBaseStreamUrlLJJI;
        StreamUrl streamUrl2;
        List<LiveCoreSDKData.Quality> qualityList2;
        ArrayList<LiveCoreSDKData.Quality> arrayList = LIZJ;
        arrayList.clear();
        Disposable disposable = LJIJI;
        if (disposable != null) {
            disposable.dispose();
        }
        if (dataCenter == null) {
            ALogger.d("audience_resolution", "null datacenter");
            return;
        }
        Room room = (Room) dataCenter.get("data_room", (String) null);
        if (room != null && room.getStreamUrl() != null && room.isMultiPullDataValid() && (streamUrl = room.getStreamUrl()) != null && streamUrl.multiDefaultQuality != null) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(dataCenter)) {
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI2 != null) {
                    iBaseStreamUrlLJJI = interfaceC1876707GoLJIIJJI2.LJJI(dataCenter);
                } else {
                    iBaseStreamUrlLJJI = null;
                }
                if ((iBaseStreamUrlLJJI instanceof StreamUrl) && (streamUrl2 = (StreamUrl) iBaseStreamUrlLJJI) != null && (qualityList2 = streamUrl2.getQualityList()) != null) {
                    LIZ.getClass();
                    LJJIIZ(qualityList2);
                }
            } else {
                StreamUrl streamUrl3 = room.getStreamUrl();
                if (streamUrl3 != null && (qualityList = streamUrl3.getQualityList()) != null) {
                    LIZ.getClass();
                    LJJIIZ(qualityList);
                }
            }
            LJIILL = new WeakReference<>(room);
            LJIILLIIL = new WeakReference<>(dataCenter);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL == null || !roomContextLIZLLL.LLFZ() ? LivePlatformPlayerManager.INSTANCE == null || (currentClient = LivePlatformPlayerManager.getCurrentClient()) == null || (currentResolution = currentClient.getCurrentResolution()) == null : LivePlatformPlayerManager.INSTANCE == null || (currentClient2 = LivePlatformPlayerManager.getCurrentClient()) == null || (currentResolution = currentClient2.getCurrentResolution()) == null) {
                currentResolution = "origin";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("liveInitResolution=");
            sb.append(currentResolution);
            ALogger.d("live_resolution", StringBuilderCache.release(sb));
            Iterator<LiveCoreSDKData.Quality> it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.sdkKey, currentResolution)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LIZLLL = next;
            C277790Anu.LIZIZ().LIZ = new InterfaceC281700AuD() { // from class: X.0Zcd
                @Override // X.InterfaceC281700AuD
                public final String getDefinition() {
                    String str;
                    AudienceVideoResolutionManager.LIZ.getClass();
                    LiveCoreSDKData.Quality quality = AudienceVideoResolutionManager.LIZLLL;
                    if (quality == null || (str = quality.name) == null) {
                        return "";
                    }
                    return str;
                }
            };
            dataCenter.observe("data_switch_resolution_by_resolution", new androidx.lifecycle.Observer() { // from class: X.04Sl
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String str;
                    KVData kVData = (KVData) obj;
                    if (kVData != null) {
                        str = (String) kVData.getData();
                    } else {
                        str = null;
                    }
                    AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    audienceVideoResolutionManager.getClass();
                    AudienceVideoResolutionManager.LJIIIZ(str);
                }
            });
            if (!C0ZLC.LIZ.getValue().booleanValue()) {
                dataCenter.observe("cmd_switch_resolution_fail", new androidx.lifecycle.Observer() { // from class: X.04Sk
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        KVData kVData = (KVData) obj;
                        if (kVData != null) {
                            kVData.getData();
                        }
                        AudienceVideoResolutionManager.LIZ.getClass();
                        AudienceVideoResolutionManager.LJIIIIZZ("");
                    }
                });
            }
            LifecycleOwner lifecycleOwner = dataCenter.lifecycleOwner;
            if (lifecycleOwner != null && (c0znj2 = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) != null && (nextLiveData2 = c0znj2.LJJIJIL) != null) {
                nextLiveData2.observe(lifecycleOwner, new C1163704a8(AFLambdaS380S0000000_22.get$arr$(84)));
            }
            LIZ.getClass();
            LJIIL();
            AutoResolutionManager autoResolutionManager = LJIJJLI;
            if (autoResolutionManager != null) {
                autoResolutionManager.a = new WeakReference<>(dataCenter);
                if (!AutoResolutionManager.LIZLLL()) {
                    ALogger.d("AutoResolutionManager", "init: auto not enable");
                    return;
                }
                LifecycleOwner lifecycleOwner2 = dataCenter.lifecycleOwner;
                if (lifecycleOwner2 != null && (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) != null && (nextLiveData = c0znj.LJJIJIL) != null) {
                    nextLiveData.observe(lifecycleOwner2, new AnonymousClass0760(new ALambdaS906S0100000_22(autoResolutionManager, BalanceExecutionNormalLow.ID)));
                }
                autoResolutionManager.LJI();
                return;
            }
            return;
        }
        ALogger.d("audience_resolution", "init resolution : error stream params");
    }

    @JvmStatic
    public static final void LJIIZILJ(String reason) {
        Object obj;
        String str;
        InterfaceC912590ZkM featureManager;
        int i;
        Room room;
        RoomCart roomCart;
        DataCenter dataCenter;
        DataCenterCommonFields dataCenterCommonFieldsCommon;
        DataCenter dataCenter2;
        String strReplace$default;
        DataCenter dataCenter3;
        Intrinsics.checkNotNullParameter(reason, "reason");
        LiveCoreSDKData.Quality qualityLIZLLL = LIZLLL();
        WeakReference<DataCenter> weakReference = LJIILLIIL;
        LiveMode liveMode = null;
        if (weakReference != null && (dataCenter3 = weakReference.get()) != null) {
            obj = dataCenter3.get("data_live_mode");
        } else {
            obj = null;
        }
        if (obj != LiveMode.AUDIO && LJIILL != null && qualityLIZLLL != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            String str2 = qualityLIZLLL.name;
            if (str2 == null) {
                str2 = "自动";
            }
            map.put("definition", str2);
            String str3 = qualityLIZLLL.sdkKey;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            map.put("sdkKey", str3);
            String string = Integer.valueOf(qualityLIZLLL.level).toString();
            if (string == null) {
                string = "";
            }
            map.put("level", string);
            map.put("definition_reason", reason);
            String str5 = qualityLIZLLL.resolution;
            if (str5 == null) {
                str5 = "";
            }
            map.put("resolution", str5);
            String str6 = qualityLIZLLL.encodeFormat;
            if (str6 != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(str6, "h", "", false, 4, (Object) null)) != null) {
                str4 = strReplace$default;
            }
            map.put("encoding_format", str4);
            WeakReference<DataCenter> weakReference2 = LJIILLIIL;
            if (weakReference2 != null && (dataCenter2 = weakReference2.get()) != null) {
                liveMode = (LiveMode) dataCenter2.get("data_live_mode", (String) LiveMode.VIDEO);
            }
            map.put("live_type", C0C7G.LIZ(liveMode));
            WeakReference<DataCenter> weakReference3 = LJIILLIIL;
            if (weakReference3 != null && (dataCenter = weakReference3.get()) != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter)) != null && dataCenterCommonFieldsCommon.isAnchor()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_anchor", str);
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                WeakReference<Room> weakReference4 = LJIILL;
                if (weakReference4 != null && (room = weakReference4.get()) != null && (roomCart = room.roomCart) != null) {
                    i = roomCart.showCart;
                } else {
                    i = 0;
                }
                map.put("is_shopping", String.valueOf(((Number) featureManager.getFeature("show_cart", Integer.valueOf(i))).intValue()));
            }
            iLiveLoggerLIZLLL.sendLog("livesdk_performance_definition_monitor", map, Room.class, C274780Aj3.class, LiveAdLog.inst());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v39 */
    @JvmStatic
    public static final void LIZ(boolean z) throws NumberFormatException {
        int i;
        String str;
        String str2;
        SubStreamState subStreamState;
        DataCenter dataCenter;
        String string;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LiveData factor$default;
        ?? r0;
        DataCenter dataCenter2;
        DataCenterCommonFields dataCenterCommonFieldsCommon;
        DataCenter dataCenter3;
        ListenLiveStatus listenLiveStatus;
        if (C907770Zca.LIZ.getValue().booleanValue()) {
            return;
        }
        WeakReference<DataCenter> weakReference = LJIILLIIL;
        Object obj = null;
        if (weakReference != null && (dataCenter3 = weakReference.get()) != null && (listenLiveStatus = (ListenLiveStatus) dataCenter3.get("cmd_change_listen_live_status", (String) null)) != null && listenLiveStatus.isOpen()) {
            ALogger.d("listen_live", "jump resolution background ao");
            return;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if ((currentClient != null && currentClient.isPlaying()) || !C0ZLD.LIZ.getValue().booleanValue()) {
            LJ = z;
            WeakReference<DataCenter> weakReference2 = LJIILLIIL;
            if ((weakReference2 != null && (dataCenter2 = weakReference2.get()) != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter2)) != null && dataCenterCommonFieldsCommon.isAnchor()) || !LiveFlavorUtils.isDouyin) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "background_resolution_data", linkedHashMap, false, false, 12, null)) != null && (r0 = (Map) factor$default.getValue()) != 0) {
                linkedHashMap = r0;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object obj2 = linkedHashMap.get("sdkkey");
            ?? r2 = obj2;
            if (obj2 == null) {
                r2 = "default";
            }
            objectRef.element = r2;
            String str3 = (String) linkedHashMap.get("delay");
            if (str3 == null) {
                str3 = "30";
            }
            Object obj3 = linkedHashMap.get("minienable");
            if (obj3 == null) {
                obj3 = "0";
            }
            String strRelease = (String) linkedHashMap.get("livemodes");
            if (strRelease == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LiveRoomMode.Normal.getValue());
                sb.append(',');
                sb.append(LiveRoomMode.ThirdParty.getValue());
                strRelease = StringBuilderCache.release(sb);
            }
            if (StringsKt__StringNumberConversionsKt.toIntOrNull(str3) != null) {
                i = Integer.parseInt(str3);
            } else {
                i = 30;
            }
            if (strRelease != null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (string = Long.valueOf(value.getLiveRoomMode()).toString()) == null) {
                    string = "";
                }
                if (!StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) string, false, 2, (Object) null)) {
                    return;
                }
            }
            if (Intrinsics.areEqual("default", objectRef.element)) {
                return;
            }
            ArrayList<LiveCoreSDKData.Quality> arrayList = LIZJ;
            if (arrayList != null) {
                Iterator<LiveCoreSDKData.Quality> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    LiveCoreSDKData.Quality next = it.next();
                    if (Intrinsics.areEqual(next.sdkKey, objectRef.element)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                if (!Intrinsics.areEqual(objectRef.element, "md") && !Intrinsics.areEqual(objectRef.element, "ao")) {
                    return;
                }
            } else if (!Intrinsics.areEqual(objectRef.element, "md")) {
                return;
            }
            Object obj4 = objectRef.element;
            LiveCoreSDKData.Quality quality = LIZLLL;
            if (quality != null) {
                str = quality.sdkKey;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(obj4, str)) {
                return;
            }
            if (Intrinsics.areEqual(obj3, "0")) {
                boolean z2 = C940140aSn.LIZ;
                if (C940140aSn.LIZJ(C442650HHg.LIZ()) && (z || !LJFF)) {
                    return;
                }
            }
            WeakReference<DataCenter> weakReference3 = LJIILLIIL;
            if (weakReference3 != null && (dataCenter = weakReference3.get()) != null) {
                obj = dataCenter.get("cmd_current_sub_camera_state");
            }
            if ((obj instanceof SubStreamState) && (subStreamState = (SubStreamState) obj) != null && subStreamState.isSubStream()) {
                return;
            }
            Disposable disposable = LJIIIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            if (LJ) {
                Disposable disposable2 = LJIIJ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                if (i == 0) {
                    if (!LJ) {
                        return;
                    }
                    RxBus.LIZJ().LIZ(new LiveBackgroundVideoQualityEvent((String) objectRef.element, "background_no_delay", LJ));
                    LJFF = true;
                    return;
                }
                LJIIIZ = Observable.timer(i, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS906S0100000_22(objectRef, (Ref.ObjectRef<InterfaceC948620agT>) 159), 19));
                return;
            }
            if (!LJFF) {
                return;
            }
            LiveCoreSDKData.Quality quality2 = LIZLLL;
            if (quality2 == null || (str2 = quality2.sdkKey) == null) {
                str2 = "origin";
            }
            RxBus.LIZJ().LIZ(new LiveBackgroundVideoQualityEvent(str2, "foreground_no_delay", LJ));
            LJFF = false;
            Disposable disposable3 = LJIIJ;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            LJIIJ = Observable.interval(700L, PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS380S0000000_22.get$arr$(83), 19));
        }
    }

    public static void LJJIIZI(long j, Room room) {
        StreamUrl streamUrl;
        Map<String, LiveCoreSDKData.PullData> map;
        LiveCoreSDKData.PullData pullData;
        LiveCoreSDKData.Options options;
        List<LiveCoreSDKData.Quality> qualityList;
        if (room != null && (streamUrl = room.getStreamUrl()) != null && (map = streamUrl.pullDatas) != null && (pullData = map.get(String.valueOf(j))) != null && (options = pullData.getOptions()) != null && (qualityList = options.getQualityList()) != null && (!qualityList.isEmpty())) {
            LIZ.getClass();
            LJJIIZ(qualityList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJII(BaseLiveMessage message, Context context) {
        Intrinsics.checkNotNullParameter(message, "message");
        if ((message instanceof PullStreamUpdateMessage) && LJIILL != null) {
            LIZ.getClass();
            if (LJ() && LJIJJ > 0 && (context instanceof LifecycleOwner)) {
                int i = LIZIZ;
                if (i != 0) {
                    PullStreamUpdateMessage pullStreamUpdateMessage = (PullStreamUpdateMessage) message;
                    if (i != pullStreamUpdateMessage.pushStreamLevel) {
                        Disposable disposable = LJIJI;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        int i2 = pullStreamUpdateMessage.recommendSeconds;
                        if (i2 <= 0) {
                            i2 = 60;
                        }
                        LJIJI = ((InterfaceC918970Zue) Observable.timer(new Random().nextInt(i2), TimeUnit.SECONDS).as(C1634230sWI.LJFF((LifecycleOwner) context))).LIZJ(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(context, 97), 19), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(51), 19));
                        return;
                    }
                }
                ALogger.d("audience_resolution", "handlePullStreamUpdate -> don't need change stream level");
            }
        }
    }

    @JvmStatic
    public static final void LJJII(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ.getClass();
        AudienceResolutionPickerDialog audienceResolutionPickerDialog = new AudienceResolutionPickerDialog(context, LJI(), new ALambdaS887S0100000_3(dataCenter, 396));
        audienceResolutionPickerDialog.setToastFunc(AFLambdaS380S0000000_22.get$arr$(85));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(audienceResolutionPickerDialog);
        LJIILLIIL(LIZLLL, "dialog_show");
        LJJII = new ALambdaS834S0100000_3(new WeakReference(audienceResolutionPickerDialog), (WeakReference<AudienceResolutionPickerDialog>) 191);
        Lazy lazy = LJIIZILJ;
        if (((Boolean) ((C289860BHp) lazy.getValue()).LIZ()).booleanValue()) {
            ((C289860BHp) lazy.getValue()).LIZIZ(Boolean.FALSE);
        }
    }

    public static void LJJIIJ(LivePlayerView livePlayerView, C902140ZKn c902140ZKn) {
        ILivePlayerClient client;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && client.isPlaying()) {
            HashMap map = new HashMap();
            WeakReference<Room> weakReference = LJIILL;
            Room room = null;
            if (weakReference != null && weakReference.get() != null) {
                WeakReference<Room> weakReference2 = LJIILL;
                if (weakReference2 != null) {
                    room = weakReference2.get();
                }
                C2359291HGy.LIZLLL().getFilter(Room.class).filter(map, room);
            } else {
                C2359291HGy.LIZLLL().getFilter(Room.class).filter(map);
            }
            C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).filter(map);
            ILivePlayerClient client2 = livePlayerView.getClient();
            if (client2 != null) {
                client2.switchResolution(c902140ZKn.LIZ, c902140ZKn.LIZIZ, map);
            }
        }
    }

    @JvmStatic
    public static final void LJIIJ(DataCenter dataCenter, C06RT c06rt) {
        int i;
        LiveCoreSDKData.PushData pushData;
        ALambdaS940S0100000_3 aLambdaS940S0100000_3 = new ALambdaS940S0100000_3(c06rt, 2);
        if (dataCenter != null) {
            if (!LivePlatformPlayerManager.getPlayerConfig().getFixResolutionInit()) {
                LJIIJJI(dataCenter);
            }
            final Room room = (Room) dataCenter.get("data_room", (String) null);
            if (room != null && room.getStreamUrl() != null) {
                StreamUrl streamUrl = room.getStreamUrl();
                Intrinsics.checkNotNull(streamUrl);
                if (streamUrl.streamControlType > 0) {
                    LIZ.getClass();
                    if (LJ()) {
                        Object obj = dataCenter.get("data_live_mode", (String) null);
                        if (obj != null && obj != LiveMode.AUDIO) {
                            StreamUrl streamUrl2 = room.getStreamUrl();
                            Intrinsics.checkNotNull(streamUrl2);
                            LJIJJ = streamUrl2.streamControlType;
                            StreamUrl streamUrl3 = room.getStreamUrl();
                            Intrinsics.checkNotNull(streamUrl3);
                            LiveCoreSDKData liveCoreSDKData = streamUrl3.getLiveCoreSDKData();
                            if (liveCoreSDKData != null && (pushData = liveCoreSDKData.pushData) != null) {
                                i = pushData.pushStreamLevel;
                            } else {
                                i = 0;
                            }
                            LIZIZ = i;
                            aLambdaS940S0100000_3.invoke("AUDIENCE_RESOLUTION", new C078W(room) { // from class: X.075l
                                public DataCenter a;
                                public boolean b;

                                @Override // X.C078W
                                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                                }

                                @Override // X.C078W
                                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                                }

                                @Override // X.C078W
                                public final /* synthetic */ void onDialogClose() {
                                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                                }

                                @Override // X.C078W
                                public final /* synthetic */ void onHide(boolean z) {
                                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
                                }

                                @Override // X.C078W
                                public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                                    IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                                }

                                @Override // X.C078W
                                public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                                    IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                                }

                                @Override // X.C078W
                                public final /* synthetic */ void setAlpha(float f) {
                                    IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                                }

                                @Override // X.C078W
                                public final RedDot q() {
                                    RedDot redDot = C1770006pj.LIZ;
                                    return C1770006pj.LJIJ;
                                }

                                @Override // X.C078W
                                public final boolean showRedDot() {
                                    AudienceVideoResolutionManager.LIZ.getClass();
                                    if (!AudienceVideoResolutionManager.LJ()) {
                                        return false;
                                    }
                                    Object objLIZ = ((C289860BHp) AudienceVideoResolutionManager.LJIIZILJ.getValue()).LIZ();
                                    Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
                                    return ((Boolean) objLIZ).booleanValue();
                                }

                                {
                                    Intrinsics.checkNotNullParameter(room, "mRoom");
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, C18478075l.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                @Override // X.C078W
                                public final void j0(View view, DataCenter dataCenter2) {
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                                    IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter2);
                                    this.b = false;
                                }

                                public static void LIZ(C18478075l c18478075l, View view) {
                                    String simpleName;
                                    ListenLiveStatus listenLiveStatus;
                                    c18478075l.getClass();
                                    if (view != null) {
                                        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
                                            ToastUtil.centerToast(R.string.__res_0x7f11a072);
                                        } else {
                                            DataCenter dataCenter2 = c18478075l.a;
                                            if (dataCenter2 != null && (listenLiveStatus = (ListenLiveStatus) dataCenter2.get("cmd_change_listen_live_status")) != null && listenLiveStatus.isOpen()) {
                                                ToastUtil.centerToast(R.string.__res_0x7f11a073);
                                            } else {
                                                Context context = view.getContext();
                                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                                AudienceVideoResolutionManager.LJJII(context, c18478075l.a);
                                                AudienceVideoResolutionManager.LJIILL();
                                            }
                                        }
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(c18478075l.toString());
                                            sb.append(',');
                                            if (view == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.res11.ToolbarAudienceVideoResolutionBehavior", "com_bytedance_android_livesdk_chatroom_resolution_ToolbarAudienceVideoResolutionBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
                                /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
                                /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
                                /* JADX WARN: Removed duplicated region for block: B:70:0x00d9  */
                                /* JADX WARN: Removed duplicated region for block: B:72:0x00e0  */
                                /* JADX WARN: Removed duplicated region for block: B:74:0x00e7  */
                                @Override // X.C078W
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LLLLLLIL(android.view.View r7, com.bytedance.ies.sdk.widgets.DataCenter r8) {
                                    /*
                                        Method dump skipped, instructions count: 238
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C18478075l.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
                                }
                            });
                            if (LIZIZ == 0) {
                                ALogger.d("audience_resolution", "init resolution : error level -> 0 ! ");
                                return;
                            }
                            return;
                        }
                        ALogger.d("audience_resolution", "audio room don't show resolution");
                        return;
                    }
                }
            }
            ALogger.d("audience_resolution", "init resolution : disable audience switch resolution function");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILLIIL(com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.ref.WeakReference<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIILL
            if (r0 != 0) goto La
            return
        La:
            com.bytedance.android.livesdk.log.ILiveLogger r4 = X.C2359291HGy.LIZLLL()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "show_type"
            java.lang.String r0 = "icon"
            r3.put(r1, r0)
            java.lang.ref.WeakReference<com.bytedance.ies.sdk.widgets.DataCenter> r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIILLIIL
            if (r0 == 0) goto La4
            java.lang.Object r2 = r0.get()
            com.bytedance.ies.sdk.widgets.DataCenter r2 = (com.bytedance.ies.sdk.widgets.DataCenter) r2
            if (r2 == 0) goto La4
            java.lang.String r1 = "data_live_mode"
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            java.lang.Object r0 = r2.get(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r0
        L30:
            java.lang.String r1 = X.C0C7G.LIZ(r0)
            java.lang.String r0 = "live_type"
            r3.put(r0, r1)
            java.lang.ref.WeakReference<com.bytedance.ies.sdk.widgets.DataCenter> r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIILLIIL
            r5 = 0
            if (r0 == 0) goto La1
            java.lang.Object r2 = r0.get()
            com.bytedance.ies.sdk.widgets.DataCenter r2 = (com.bytedance.ies.sdk.widgets.DataCenter) r2
            if (r2 == 0) goto La1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.String r0 = "data_is_portrait"
            java.lang.Object r0 = r2.get(r0, r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto La1
            java.lang.String r1 = "1"
        L56:
            java.lang.String r0 = "room_orientation"
            r3.put(r0, r1)
            java.lang.ref.WeakReference<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIILL
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r0.get()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L6d
            java.lang.String r1 = r0.getLog_pb()
            if (r1 != 0) goto L6f
        L6d:
            java.lang.String r1 = ""
        L6f:
            java.lang.String r0 = "log_pb"
            r3.put(r0, r1)
            if (r6 == 0) goto L8f
            java.lang.String r1 = "resolution_name"
            java.lang.String r0 = r6.name
            r3.put(r1, r0)
            int r0 = r6.level
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "resolution_level"
            r3.put(r0, r1)
            java.lang.String r1 = "resolution_sdkkey"
            java.lang.String r0 = r6.sdkKey
            r3.put(r1, r0)
        L8f:
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r2[r5] = r0
            r1 = 1
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_definition_setting_button_show"
            r4.sendLog(r0, r3, r2)
            return
        La1:
            java.lang.String r1 = "0"
            goto L56
        La4:
            r0 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIILLIIL(com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality, java.lang.String):void");
    }

    public static void LJIJJLI(String changeType, IRoom iRoom) {
        Room room;
        String strValueOf;
        LiveCoreSDKData.Quality quality;
        String name;
        LiveCoreSDKData.Quality quality2;
        String resolution;
        IBaseStreamUrl streamUrl;
        List<? extends IQuality> qualityList;
        IBaseStreamUrl streamUrl2;
        List<? extends IQuality> qualityList2;
        IQuality iQuality;
        IBaseStreamUrl streamUrl3;
        List<? extends IQuality> qualityList3;
        IBaseStreamUrl streamUrl4;
        List<? extends IQuality> qualityList4;
        IQuality iQuality2;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        String eventLiveType = null;
        if (!(iRoom instanceof Room) || (room = (Room) iRoom) == null) {
            WeakReference<Room> weakReference = LJIILL;
            if (weakReference != null) {
                Intrinsics.checkNotNull(weakReference);
                room = weakReference.get();
                if (room == null) {
                    return;
                }
            } else {
                return;
            }
        }
        String str = "";
        if (LoggerDependHolder.getLoggerDepend() == null) {
            strValueOf = "";
        } else {
            ILoggerDepend loggerDepend = LoggerDependHolder.getLoggerDepend();
            if (loggerDepend != null) {
                LiveMode streamType = room.getStreamType();
                Intrinsics.checkNotNull(streamType);
                eventLiveType = loggerDepend.getEventLiveType(streamType);
            }
            strValueOf = String.valueOf(eventLiveType);
        }
        HashMap map = new HashMap();
        Room room2 = room;
        String ownerUserIdString = room2.getOwnerUserIdString();
        if (ownerUserIdString == null) {
            ownerUserIdString = "";
        }
        map.put("anchor_id", ownerUserIdString);
        map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        map.put("room_id", String.valueOf(room2.getRoomId()));
        map.put("live_type", strValueOf);
        LIZ.getClass();
        if (!Intrinsics.areEqual("anchor_cause", changeType) || iRoom == null || (streamUrl3 = iRoom.getStreamUrl()) == null || (qualityList3 = streamUrl3.getQualityList()) == null || qualityList3.isEmpty() ? (quality = LIZLLL) == null || (name = quality.name) == null : (streamUrl4 = iRoom.getStreamUrl()) == null || (qualityList4 = streamUrl4.getQualityList()) == null || (iQuality2 = qualityList4.get(0)) == null || (name = iQuality2.getName()) == null) {
            name = "";
        }
        map.put("definition", name);
        map.put("change_type", changeType);
        if (!Intrinsics.areEqual("anchor_cause", changeType) || iRoom == null || (streamUrl = iRoom.getStreamUrl()) == null || (qualityList = streamUrl.getQualityList()) == null || qualityList.isEmpty() ? !((quality2 = LIZLLL) == null || (resolution = quality2.resolution) == null) : !((streamUrl2 = iRoom.getStreamUrl()) == null || (qualityList2 = streamUrl2.getQualityList()) == null || (iQuality = qualityList2.get(0)) == null || (resolution = iQuality.getResolution()) == null)) {
            str = resolution;
        }
        map.put("change_resolution", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_performance_user_resolution_change", map, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIFFI(java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJJIFFI(java.lang.String, boolean):void");
    }

    public static void LJJIII(LiveCoreSDKData liveCoreSDKData, String str, String str2) {
        Integer numValueOf;
        LiveCoreSDKData.Quality next;
        Integer numValueOf2;
        LiveCoreSDKData.Quality next2;
        int i;
        Iterator<LiveCoreSDKData.Quality> it = LIZJ.iterator();
        while (true) {
            numValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                LiveCoreSDKData.Quality quality = next;
                if (quality.enable) {
                    int i2 = quality.level;
                    LiveCoreSDKData.Quality qualityLIZIZ = LIZIZ();
                    if (qualityLIZIZ != null) {
                        i = qualityLIZIZ.level;
                    } else {
                        i = -1;
                    }
                    if (i2 == i) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        LiveCoreSDKData.Quality quality2 = next;
        if (quality2 == null) {
            Iterator<LiveCoreSDKData.Quality> it2 = LIZJ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    LiveCoreSDKData.Quality quality3 = next2;
                    LiveCoreSDKData.Quality defaultQuality = liveCoreSDKData.getDefaultQuality();
                    if (defaultQuality != null && quality3.level == defaultQuality.level) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            quality2 = next2;
        }
        LiveCoreSDKData.Quality qualityLIZIZ2 = LIZIZ();
        if (qualityLIZIZ2 != null) {
            numValueOf2 = Integer.valueOf(qualityLIZIZ2.level);
        } else {
            numValueOf2 = null;
        }
        LIZLLL = quality2;
        if (quality2 != null) {
            numValueOf = Integer.valueOf(quality2.level);
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            ALogger.d("audience_resolution", "reset stream data and replay");
            LiveCoreSDKData.Quality qualityLIZIZ3 = LIZIZ();
            if (qualityLIZIZ3 != null) {
                qualityLIZIZ3.enable = true;
                LiveSwitchVideoQualityEvent liveSwitchVideoQualityEvent = new LiveSwitchVideoQualityEvent(qualityLIZIZ3.name, str, "", null, str2);
                liveSwitchVideoQualityEvent.restStreamData = true;
                liveSwitchVideoQualityEvent.defaultResolution = qualityLIZIZ3.sdkKey;
                liveSwitchVideoQualityEvent.showToast = false;
                RxBus.LIZJ().LIZ(liveSwitchVideoQualityEvent);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0169, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8, "md") != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0171, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8, "ao") == false) goto L150;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.Map] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILJJIL(boolean r16, boolean r17, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIILJJIL(boolean, boolean, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView):void");
    }

    public static void LJIJI(int i, long j, String resolution, String failReason) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(j));
        map.put("current_resolution", resolution);
        map.put("switch_status", String.valueOf(i));
        map.put("is_auto", "0");
        map.put("fail_reason", failReason);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchResolutionSuccess: reso = ");
        sb.append(resolution);
        sb.append(" cost = ");
        sb.append(j);
        sb.append("ms; ");
        ALogger.d("audience_resolution", StringBuilderCache.release(sb));
    }

    public static void LJJI(DataCenter dataCenter, String resolution, String reason, boolean z) {
        String sdkParams;
        LiveCoreSDKData.Quality next;
        boolean z2;
        Room roomBuildFakeRoom;
        String strBuildPullUrl;
        Long value;
        InterfaceC1162204Zt<Long> cameraId;
        WeakReference<Room> weakReference;
        Room room;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        Room room2;
        EpisodeExtraInfo episodeExtraInfo2;
        EpisodeMod episodeMod2;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (LJIILL == null) {
            if (dataCenter != null) {
                DataCenterExtensionsKt.common(dataCenter);
            }
            ALogger.d("audience_resolution", "change resolution failed : null room info");
            return;
        }
        Iterator<LiveCoreSDKData.Quality> it = LIZJ.iterator();
        while (true) {
            sdkParams = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.name, resolution)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LiveCoreSDKData.Quality quality = next;
        if (quality == null) {
            ALogger.d("audience_resolution", "change resolution failed : null selectedResolution ");
            return;
        }
        WeakReference<Room> weakReference2 = LJIILL;
        if (weakReference2 != null && (room2 = weakReference2.get()) != null && (episodeExtraInfo2 = room2.episodeExtra) != null && (episodeMod2 = episodeExtraInfo2.mod) != null && episodeMod2.episodeStage == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z2 || ((weakReference = LJIILL) != null && (room = weakReference.get()) != null && (episodeExtraInfo = room.episodeExtra) != null && (episodeMod = episodeExtraInfo.mod) != null && episodeMod.episodeStage == 2)) && dataCenter != null) {
            dataCenter.lambda$put$1("data_target_resolution", quality.name);
        }
        LJJIFFI(resolution, z);
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(dataCenter)) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (cameraId = roomContextLIZLLL.getCameraId()) != null) {
                value = cameraId.getValue();
            } else {
                value = null;
            }
            roomBuildFakeRoom = DataCenterExtensionsKt.buildFakeRoom(dataCenter, null, value);
        } else {
            WeakReference<Room> weakReference3 = LJIILL;
            if (weakReference3 != null) {
                roomBuildFakeRoom = weakReference3.get();
            } else {
                roomBuildFakeRoom = null;
            }
        }
        if (roomBuildFakeRoom != null) {
            strBuildPullUrl = roomBuildFakeRoom.buildPullUrl(resolution);
            sdkParams = roomBuildFakeRoom.getSdkParams(resolution);
        } else {
            strBuildPullUrl = null;
        }
        RxBus.LIZJ().LIZ(new LiveSwitchVideoQualityEvent(resolution, strBuildPullUrl, sdkParams, quality, reason));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(java.lang.String r11, com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIJ(java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
