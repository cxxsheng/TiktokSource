package X;

import Y.AConsumerS138S0100000_51;
import Y.AConsumerS198S0000000_51;
import Y.AOSubscribeS786S0100000_51;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.initialize.LiveWTO;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.api.LoggerDependHolder;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveLoggerHelper;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.LinkmicSceneData;
import com.bytedance.android.livesdk.log.model.ClickSourceLog;
import com.bytedance.android.livesdk.log.model.CompleteLog;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.GlobalLog;
import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.log.model.SendGiftResultLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1HGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359291HGy implements ILiveLogger {
    public static volatile ILiveLogger LJIIIIZZ;
    public static ExecutorService LJIIJJI;
    public static ExecutorService LJIIL;
    public final Map<Class, ILiveLogFilter> LIZ = new HashMap();
    public final Set<String> LIZIZ;
    public final Map<Object, InterfaceC2359281HGx> LIZJ;
    public Disposable LIZLLL;
    public ObservableEmitter<C1HH0> LJ;
    public boolean LJFF;
    public static final TokenCert LJI = TokenCert.with("bpea-livelogger_get_network_type");
    public static String LJII = "0";
    public static boolean LJIIIZ = false;
    public static boolean LJIIJ = false;
    public static final boolean LJIILIIL = true;

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final Map<Object, InterfaceC2359281HGx> getSendLogFilter() {
        return this.LIZJ;
    }

    public static boolean LIZIZ() {
        if (!LJIIIZ && !LJIIJ) {
            return false;
        }
        return true;
    }

    public static void LIZ() {
        if ((LJIIIZ || LJIIJ) && LJIIJJI == null) {
            LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
    }

    public static ILiveLogger LIZLLL() {
        ILiveLogger iLiveLogger;
        if (LJIIIIZZ == null) {
            synchronized (ILiveLogger.class) {
                if (LJIIIIZZ == null) {
                    if (new SSettingKey<Boolean>() { // from class: X.0sqL
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        LJIIIIZZ = MiddlewareLiveLogger.inst();
                    } else {
                        LJIIIIZZ = new C2359291HGy();
                    }
                }
                iLiveLogger = LJIIIIZZ;
            }
            return iLiveLogger;
        }
        return LJIIIIZZ;
    }

    public static String LIZJ() {
        NetworkUtils.NetworkType networkType;
        Integer networkType2;
        TokenCert tokenCert = LJI;
        int[] iArr = C2177141A2j.LIZ;
        Context contextLJI = C1621630sBy.LJI();
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) contextLJI.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    networkType = NetworkUtils.NetworkType.WIFI;
                } else if (type != 0 || (networkType2 = TelephonyManagerEntry.getNetworkType((TelephonyManager) contextLJI.getSystemService("phone"), tokenCert)) == null) {
                    networkType = NetworkUtils.NetworkType.MOBILE;
                } else {
                    switch (networkType2.intValue()) {
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            networkType = NetworkUtils.NetworkType.MOBILE_3G;
                            break;
                        case 4:
                        case 7:
                        case 11:
                        default:
                            networkType = NetworkUtils.NetworkType.MOBILE;
                            break;
                        case 13:
                            networkType = NetworkUtils.NetworkType.MOBILE_4G;
                            break;
                    }
                }
            } else {
                networkType = NetworkUtils.NetworkType.NONE;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.log.LiveLogger", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            networkType = NetworkUtils.NetworkType.MOBILE;
        }
        int i = iArr[networkType.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            if (i != 5) {
                return "none";
            }
            return "wifi";
        }
        if (C1606010rmm.LIZIZ.config().LLIIJI().LIZIZ()) {
            return "free_card";
        }
        return "limited_data";
    }

    public C2359291HGy() {
        HashSet hashSet = new HashSet();
        this.LIZIZ = hashSet;
        this.LIZJ = new HashMap();
        this.LJFF = false;
        register(Room.class, new C921690Zz2());
        register(IRoom.class, new C921690Zz2());
        register(CompleteLog.class, new C286330B4a());
        register(SendGiftResultLog.class, new C1645670sok());
        register(C1HH6.class, new C21061717Nk());
        register(C1HH5.class, new C21061617Nj());
        register(FollowLog.class, new C21057817Lx());
        register(C913950ZmY.class, new C928230a9a());
        register(LinkCrossRoomLog.class, new C1592030rQE());
        register(C21057317Ls.class, new C21057117Lq());
        register(ILiveChatChannelLogger.class, new C1592020rQD());
        C274770Aj2 c274770Aj2 = new C274770Aj2();
        c274770Aj2.put("event_page", "live_take_detail");
        register(C274780Aj3.class, c274770Aj2);
        register(ClickSourceLog.class, new C957820avJ());
        register(User.class, new C1816606xF());
        register(IBaseUser.class, new C921690Zz2());
        register(C210259179q.class, new C210258179p());
        register(C1HH2.class, new C17NJ());
        register(C1HH3.class, new C1465800o8d());
        register(C1HH4.class, new C17NK());
        register(RemoveStagingFlagLog.class, new C21061517Ni());
        register(RecommendSourceLog.class, new C0B0B());
        register(LiveShareLog.class, new C17NS());
        register(LiveEndPageLog.class, new C940770aTo());
        register(LiveSearchLog.class, new C276340AlZ());
        register(C941020aUD.class, new C941010aUC());
        register(LiveAdLog.class, new C275050AjU());
        register(LiveDrawerLog.class, new C274790Aj4());
        register(C1777606qx.class, new C921700Zz3());
        register(LinkmicSceneData.class, new C0CES());
        register(C278280Aoh.class, new C278270Aog());
        register(C16005068i.class, new C1816506xE());
        register(ReportPkParamLog.class, new C1957007en());
        register(GlobalLog.class, new C281690AuC());
        register(C308880Bwx.class, new C308870Bww());
        addSendLogFilter(C918280ZtX.class, new C918280ZtX());
        hashSet.add("livesdk_draw_room_bottom");
        hashSet.add("livesdk_show_next_room");
        this.LIZLLL = Observable.create(new AOSubscribeS786S0100000_51(this, 2)).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51(this, 23), new AConsumerS198S0000000_51(0));
        LIZ();
        this.LJFF = new SSettingKey<Boolean>() { // from class: X.0OoQ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final InterfaceC2359281HGx removeSendLogFilter(Object obj) {
        InterfaceC2359281HGx interfaceC2359281HGx = (InterfaceC2359281HGx) ((HashMap) this.LIZJ).remove(obj);
        if (interfaceC2359281HGx != null) {
            interfaceC2359281HGx.A1();
        }
        return interfaceC2359281HGx;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLog(String str) {
        sendLog(str, null, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final ILiveLogFilter getFilter(Class cls) {
        if (((HashMap) this.LIZ).containsKey(cls)) {
            return (ILiveLogFilter) ((HashMap) this.LIZ).get(cls);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendFeedClickLog(int i) {
        HashMap map = new HashMap();
        if (i == 1) {
            map.put("action_type", "click");
        } else {
            map.put("action_type", "show");
        }
        LIZLLL().sendLog("livesdk_more_anchor_live_take_button", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final <T> void register(Class<? extends T> cls, ILiveLogFilter<? extends T> iLiveLogFilter) {
        this.LIZ.put(cls, iLiveLogFilter);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLog(String str, Object... objArr) {
        sendLog(str, null, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final boolean addSendLogFilter(Object obj, InterfaceC2359281HGx interfaceC2359281HGx) {
        if (((HashMap) this.LIZJ).containsKey(obj)) {
            return false;
        }
        ((HashMap) this.LIZJ).put(obj, interfaceC2359281HGx);
        interfaceC2359281HGx.LJJJLIIL();
        return true;
    }

    public final void LJ(String str, Map<String, String> map) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        Map<String, String> mapHandleLog = LiveLoggerHelper.INSTANCE.handleLog(str, map);
        IHostLog iHostLog = (IHostLog) ServiceManager.getService(IHostLog.class);
        if (LJIILIIL) {
            C04O2 c04o2LIZLLL = C936980aNh.LIZLLL();
            if (c04o2LIZLLL != null) {
                c04o2LIZLLL.logV3(str, mapHandleLog);
            }
        } else if (iHostLog != null) {
            iHostLog.logV3(str, mapHandleLog);
        }
        if ((LoggerDependHolder.getLoggerDepend() != null && !LoggerDependHolder.getLoggerDepend().isAlogOpt()) || ((IHostContext) ServiceManager.getService(IHostContext.class)).isLocalTest()) {
            Spm spmObtain = Spm.obtain("a100.c100.d400");
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry : mapHandleLog.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
            spmObtain.args(map2);
            spmObtain.businessId(str);
            spmObtain.apply("tea_event");
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLogNoPrefix(String str, Map<String, String> map, Object... objArr) {
        sendLogWithPrefixCheck(str, false, false, map, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLogAsync(String str, Map<String, String> map, Object... objArr) {
        if (this.LJFF) {
            LiveWTO.INSTANCE.commitRepeatableTask(new C1IEK(objArr, str, map));
        } else {
            sendLogWithPrefixCheck(str, true, true, map, objArr);
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLog(String str, Map<String, String> map, Object... objArr) {
        boolean z;
        if (this.LJFF) {
            LiveWTO.INSTANCE.commitRepeatableTask(new C1IEK(objArr, str, map));
            return;
        }
        if (map != null && map.containsKey("escape_prefix_check")) {
            z = true;
            map.remove("escape_prefix_check");
        } else {
            z = false;
        }
        sendLogWithPrefixCheck(str, !z, false, map, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLogTotallyAsync(final String str, final Map<String, String> map, final Object... objArr) {
        if (LJIIL == null) {
            LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        ExecutorService executorService = LJIIL;
        if (executorService != null) {
            executorService.submit(new Runnable() { // from class: X.1Ben
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.LJFF(str, true, false, map, objArr);
                }
            });
        } else {
            LJFF(str, true, false, map, objArr);
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLogWithPrefixCheck(String str, boolean z, Map<String, String> map, Object... objArr) {
        sendLogWithPrefixCheck(str, z, false, map, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendLogWithPrefixCheck(final String str, final boolean z, final boolean z2, final Map<String, String> map, final Object... objArr) {
        if (!this.LJFF) {
            if (LJIIIZ) {
                if (LJIIJJI == null) {
                    LIZ();
                }
                ExecutorService executorService = LJIIJJI;
                if (executorService != null) {
                    executorService.submit(new Runnable() { // from class: X.1Beo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f.LJFF(str, z, z2, map, objArr);
                        }
                    });
                    return;
                } else {
                    LJFF(str, z, z2, map, objArr);
                    return;
                }
            }
            LJFF(str, z, z2, map, objArr);
            return;
        }
        LJFF(str, z, z2, map, objArr);
    }

    public final void LJFF(final String str, boolean z, boolean z2, Map<String, String> map, Object... objArr) {
        String str2;
        final HashMap map2 = new HashMap();
        boolean zEquals = false;
        if (str.startsWith("noLivePrefix")) {
            str = str.split("noLivePrefix")[1];
            z = false;
        }
        if (((HashMap) this.LIZ).containsKey(CompleteLog.class)) {
            ((ILiveLogFilter) ((HashMap) this.LIZ).get(CompleteLog.class)).filter(map2);
        }
        if (((HashMap) this.LIZ).containsKey(GlobalLog.class)) {
            ((ILiveLogFilter) ((HashMap) this.LIZ).get(GlobalLog.class)).filter(map2);
        }
        if (objArr != null) {
            for (Object obj : objArr) {
                if (obj != null) {
                    if (obj instanceof Class) {
                        if (((HashMap) this.LIZ).containsKey(obj)) {
                            ((ILiveLogFilter) ((HashMap) this.LIZ).get(obj)).filter(map2);
                        }
                    } else {
                        if (((HashMap) this.LIZ).containsKey(obj.getClass())) {
                            ((ILiveLogFilter) ((HashMap) this.LIZ).get(obj.getClass())).filter(map2, obj);
                        }
                    }
                }
            }
        }
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        if (z && !str.startsWith("livesdk_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        if (!map2.containsKey("_param_live_platform")) {
            map2.put("_param_live_platform", "live");
        }
        map2.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map2.put("room_orientation", LJII);
        Iterator it = ((HashMap) this.LIZJ).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC2359281HGx) it.next()).f9(str, map2);
        }
        String str3 = "";
        if (str.equals("livesdk_live_show")) {
            if (!map2.containsKey("event_page")) {
                str2 = "";
            } else {
                str2 = (String) map2.get("event_page");
            }
            if (map2.containsKey("event_module")) {
                str3 = (String) map2.get("event_module");
            }
        } else {
            if (!map2.containsKey("enter_from")) {
                str2 = "";
            } else {
                str2 = (String) map2.get("enter_from");
            }
            if (map2.containsKey("source")) {
                str3 = (String) map2.get("source");
            }
        }
        if (map2.containsKey("bypass_mapping")) {
            zEquals = TextUtils.equals("true", (CharSequence) map2.get("bypass_mapping"));
        }
        if (!((HashSet) this.LIZIZ).contains(str) && !zEquals) {
            LogValueMapUtil.dataMapping(str2, str3, map2);
        }
        if (C1433210nI4.LIZ.getValue().booleanValue() || C785710UlC.LIZ.getValue().booleanValue()) {
            String str4 = C1156604Xp.LIZ;
            C1156604Xp.LIZ(str, map2, (ILiveLogFilter) ((HashMap) this.LIZ).get(Room.class));
        }
        if (LJIIJ) {
            if (LJIIJJI == null) {
                LIZ();
            }
            ExecutorService executorService = LJIIJJI;
            if (executorService != null) {
                executorService.submit(new Runnable() { // from class: X.1HH1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.LJ(str, map2);
                    }
                });
                return;
            }
            if (z2) {
                ObservableEmitter<C1HH0> observableEmitter = this.LJ;
                if (observableEmitter != null) {
                    observableEmitter.onNext(new C1HH0(str, map2));
                    return;
                } else {
                    LJ(str, map2);
                    return;
                }
            }
            LJ(str, map2);
            return;
        }
        if (z2) {
            ObservableEmitter<C1HH0> observableEmitter2 = this.LJ;
            if (observableEmitter2 != null) {
                observableEmitter2.onNext(new C1HH0(str, map2));
                return;
            } else {
                LJ(str, map2);
                return;
            }
        }
        LJ(str, map2);
    }
}
