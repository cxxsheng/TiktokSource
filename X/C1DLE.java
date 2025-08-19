package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.config.LIVE_BYTE_SYNC_MESSAGE_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_IM_ALLOW_RECONNECT_COMMAND;
import com.bytedance.android.livesdk.config.LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_START_BEFORE_ROOM_ENTER;
import com.bytedance.android.livesdk.config.LIVE_PUBLIC_SCREEN_HISTORY_FIRST_LOAD_USE_SELF_API;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.WS_TIMEOUT_DEBUG_ENABLE;
import com.bytedance.android.livesdk.message.config.depend.MessageHttpClient;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher;
import com.ss.ugc.live.sdk.msg.config.NetworkConfigV2;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS83S1000000_32;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DLE, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DLE implements C1DHL, InterfaceC2257451DHg {
    public static final C1408370me0 LJJIIZ = new UrlSwitcher() { // from class: X.0me0
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;

        @Override // com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher
        public final String getSwitchHttpUrl() {
            return this.LIZ;
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher
        public final String getSwitchPrivateProtocolWSUrl() {
            return this.LIZJ;
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher
        public final String getSwitchWSUrl() {
            return this.LIZIZ;
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher
        public final boolean canSwitch() {
            Boolean value = LIVE_IM_ALLOW_RECONNECT_COMMAND.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value.booleanValue();
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher
        public final void processHttpSwitchUrl(String str) {
            this.LIZ = str;
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher
        public final void processPrivateProtocolWSSwitchUrl(String str) {
            this.LIZJ = str;
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher
        public final void processWSSwitchUrl(String str) {
            this.LIZIZ = str;
        }
    };
    public long LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final boolean LIZLLL;
    public final List<IInterceptor> LJ;
    public final List<OnInterceptListener> LJFF;
    public final String LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;
    public final C1623540sF3 LJIIJ;
    public final C1620750sAY LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public Disposable LJIILJJIL;
    public final C1DL6 LJIILL;
    public final C1407690mcu LJIILLIIL;
    public final C937390aOM LJIIZILJ;
    public final Integer LJIJ;
    public final boolean LJIJI;
    public final C1DGI LJIJJ;
    public final C1DGT LJIJJLI;
    public final C1DH8 LJIL;
    public final C1DLD LJJ;
    public final List<C18C7> LJJI;
    public final Set<String> LJJIFFI;
    public final C1DLG LJJII;
    public final C2258321DKp LJJIII;
    public final C19866112hM LJJIIJ;
    public final C1DLF LJJIIJZLJL;

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJJ;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LJIILL;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJJII;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJJIIJZLJL;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJJIIJ;
    }

    @Override // X.C1DHL
    public final ILogger getLogger() {
        return this.LJIILLIIL;
    }

    @Override // X.C1DHL
    public final IMonitor getMonitor() {
        return this.LJIIZILJ;
    }

    @Override // X.C1DHL
    public final long getRoomId() {
        return this.LIZ;
    }

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.LJIJJLI);
    }

    @Override // X.InterfaceC2257451DHg
    public final boolean LIZIZ() {
        if (!LIVE_PUBLIC_SCREEN_HISTORY_FIRST_LOAD_USE_SELF_API.INSTANCE.getValue().booleanValue() && !LIVE_MESSAGE_START_BEFORE_ROOM_ENTER.INSTANCE.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0sF3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.1DLD] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.1DLG] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.12hM] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.1DLF] */
    public C1DLE(Context context, long j, String userId, boolean z, String str, boolean z2, boolean z3, List<? extends IInterceptor> list, List<? extends OnInterceptListener> list2) {
        String str2;
        List<C18C7> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = j;
        this.LIZIZ = userId;
        this.LIZJ = str;
        this.LIZLLL = z3;
        this.LJ = list;
        this.LJFF = list2;
        if (z) {
            str2 = "anchor";
        } else {
            str2 = "audience";
        }
        this.LJI = str2;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new InterfaceC1623550sF4() { // from class: X.0sF3
            public final Set<InterfaceC1623550sF4> LIZ;

            {
                HashSet hashSet = new HashSet();
                this.LIZ = hashSet;
                hashSet.add(new InterfaceC1623550sF4() { // from class: X.0sF2
                    @Override // X.InterfaceC1623550sF4
                    public final void LIZ(BusinessType type, String jsonData) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
                        if (type == BusinessType.LIVE_BANNER) {
                            Observable.just(jsonData).flatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS83S1000000_32(jsonData, 2), 11)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(95), 107), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(96), 107));
                        }
                    }
                });
            }

            @Override // X.InterfaceC1623550sF4
            public final void LIZ(BusinessType type, String jsonData) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(jsonData, "jsonData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle byte sync data: ");
                sb.append(jsonData);
                sb.append(", type: ");
                sb.append(type);
                C1DGN.LIZ(StringBuilderCache.release(sb));
                Iterator<InterfaceC1623550sF4> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(type, jsonData);
                }
            }
        };
        C1620750sAY c1620750sAY = new C1620750sAY(z);
        this.LJIIJJI = c1620750sAY;
        Context applicationContext = context.getApplicationContext();
        this.LJIILL = new C1DL6();
        this.LJIILLIIL = new C1407690mcu();
        this.LJIIZILJ = new C937390aOM();
        this.LJIJ = new SettingKey<Integer>() { // from class: X.04TR
        }.getValue();
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OqW
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJIJI = value.booleanValue();
        WS_TIMEOUT_DEBUG_ENABLE.INSTANCE.getValue().booleanValue();
        InterfaceC1144304Sw interfaceC1144304Sw = new InterfaceC1144304Sw() { // from class: X.076Q
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                String value2;
                InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class);
                if (interfaceC1429040nBL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                    Map<String, String> mapM2 = interfaceC1429040nBL.M2(StringBuilderCache.release(sb));
                    if (mapM2 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : mapM2.entrySet()) {
                            String key = entry.getKey();
                            if (key != null && key.length() != 0 && (value2 = entry.getValue()) != null && value2.length() != 0) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap;
                    }
                }
                return new HashMap();
            }
        };
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        C1DGI c1dgi = new C1DGI(10001, applicationContext, interfaceC1144304Sw, new InterfaceC1144304Sw() { // from class: X.0rvU
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return Long.valueOf(this.LIZ.LIZ);
            }
        }, new InterfaceC1144304Sw() { // from class: X.0rvW
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                String str3 = this.LIZ.LIZJ;
                if (str3 == null) {
                    return "";
                }
                return str3;
            }
        }, new InterfaceC1144304Sw() { // from class: X.1DLc
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return Boolean.valueOf(this.LIZ.LJIILIIL);
            }
        });
        c1dgi.LJIIJ = new InterfaceC1144304Sw() { // from class: X.0rvL
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                if (this.LIZ.LJIIIZ.containsKey("PL")) {
                    HashMap map = new HashMap();
                    String str3 = this.LIZ.LJIIIZ.get("PL");
                    if (str3 == null) {
                        str3 = "";
                    }
                    map.put("PL", str3);
                    return map;
                }
                return MapsKt__MapsKt.emptyMap();
            }
        };
        this.LJIJJ = c1dgi;
        this.LJIJJLI = new C1DGT(c1620750sAY, c1dgi.LJIIIZ);
        this.LJIL = new C1DH8(c1dgi);
        this.LJJ = new NetworkConfigV2() { // from class: X.1DLD
            @Override // X.C1DI3
            public final void LJII() {
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final int LIZJ() {
                return C1611380rvR.LJFF();
            }

            @Override // X.C1DI3
            public final IWSClient LIZLLL() {
                return this.LIZ.LJIJJ;
            }

            @Override // X.C1DI3
            public final C1DGR LJFF() {
                return this.LIZ.LJIIJJI;
            }

            @Override // X.C1DI3
            public final boolean LJIIIIZZ() {
                return C1611380rvR.LJIIL();
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final boolean LJIIIZ() {
                return !this.LIZ.LJIJI;
            }

            @Override // X.C1DI3
            public final C1DH4 LJIIJ() {
                return this.LIZ.LJIL;
            }

            @Override // X.C1DI3
            public final InterfaceC19868012hf LIZ() {
                final C1DLE c1dle = this.LIZ;
                return new MessageHttpClient(new InterfaceC1144304Sw() { // from class: X.0rvT
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c1dle.LIZ);
                    }
                }, new InterfaceC1144304Sw() { // from class: X.0rvV
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        String str3 = c1dle.LIZJ;
                        if (str3 == null) {
                            return "";
                        }
                        return str3;
                    }
                }, new InterfaceC1144304Sw() { // from class: X.1DLP
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        HashMap map = new HashMap();
                        Pair<String, String> pairLIZIZ = c1dle.LJIJJLI.LIZIZ();
                        if (pairLIZIZ != null) {
                            map.put(pairLIZIZ.getFirst(), pairLIZIZ.getSecond());
                        }
                        return map;
                    }
                });
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final boolean LJI() {
                if (this.LIZ.LIZLLL) {
                    return C1611380rvR.LJ().getEpisode();
                }
                return C1611380rvR.LJ().getRoom();
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2
            public final long LJIIJJI() {
                Long value2 = C637550Oso.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                return value2.longValue();
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2
            public final UrlSwitcher LJIIL() {
                Boolean value2 = LIVE_IM_ALLOW_RECONNECT_COMMAND.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (value2.booleanValue()) {
                    return C1DLE.LJJIIZ;
                }
                return null;
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final String LJ() {
                String roomDefaultWsUrl;
                if (this.LIZ.LIZLLL) {
                    roomDefaultWsUrl = C1611380rvR.LJ().getEpisodeDefaultWsUrl();
                } else {
                    roomDefaultWsUrl = C1611380rvR.LJ().getRoomDefaultWsUrl();
                }
                if (TextUtils.isEmpty(roomDefaultWsUrl)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wss://");
                    sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                    sb.append("/webcast/im/push/v3/");
                    return StringBuilderCache.release(sb);
                }
                return roomDefaultWsUrl;
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2
            public final String getDefaultWSPrivateProtocolUrl() {
                try {
                    return Uri.parse(LJ()).buildUpon().authority("webcast100-ws-frontier.amemv.com").build().toString();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.mes.con1.LiveMessageConfig$networkConfig$1", "getDefaultWSPrivateProtocolUrl", "java/lang/Throwable", ProfileManager.VERSION);
                    return "wss://webcast100-ws-frontier.amemv.com/webcast/im/push/v3/";
                }
            }

            @Override // X.C1DI3
            public final String getBaseUrl() {
                if (this.LIZ.LJIJI) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                    String str3 = C1DL0.LIZ;
                    sb.append(C1DL0.LIZIZ);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                String str4 = C1DL0.LIZ;
                sb2.append(C1DL0.LIZ);
                return StringBuilderCache.release(sb2);
            }

            @Override // X.C1DI3
            public final Map<String, String> LIZIZ() {
                C1DLE c1dle = this.LIZ;
                c1dle.getClass();
                IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddleWareHostContext.class);
                Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                HashMap map = new HashMap(((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getCommonParams());
                map.put("room_id", String.valueOf(c1dle.LIZ));
                map.put("rid", String.valueOf(c1dle.LIZ));
                map.put("aid", String.valueOf(((IMiddleWareHostContext) iServiceLJIIJ).hostAppId()));
                map.put("user_id", c1dle.LIZIZ);
                map.put("identity", c1dle.LJI);
                map.put("live_id", String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).liveId()));
                if (!c1dle.LJII && c1dle.LJIIIIZZ) {
                    map.put("get_history", ProfileManager.VERSION);
                    c1dle.LJII = true;
                }
                if (c1dle.LJIIL) {
                    map.put("system_type", ProfileManager.VERSION);
                    c1dle.LJIIL = false;
                }
                String str3 = c1dle.LIZJ;
                if (str3 != null) {
                    map.put("room_tag", str3);
                }
                map.putAll(c1dle.LJIIIZ);
                return map;
            }
        };
        if (LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT.INSTANCE.getValue().booleanValue()) {
            String wsMethod = MessageType.CHAT.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(new C18C7(wsMethod));
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJJI = listEmptyList;
        this.LJJIFFI = CollectionsKt___CollectionsKt.toSet(C1611380rvR.LJIIJ());
        this.LJJII = new C1DHK() { // from class: X.1DLG
            @Override // X.C1DHK
            public final void LIZIZ() {
            }

            @Override // X.C1DHK
            public final List<C18C7> LIZ() {
                return this.LIZ.LJJI;
            }

            @Override // X.C1DHK
            public final long LIZJ() {
                return C1611380rvR.LJIIIIZZ();
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return this.LIZ.LJJIFFI;
            }

            @Override // X.C1DHK
            public final long LJII() {
                return C1611380rvR.LJIIIZ();
            }

            @Override // X.C1DHK
            public final List<OnInterceptListener> LJIIIZ() {
                return this.LIZ.LJFF;
            }

            @Override // X.C1DHK
            public final List<IInterceptor> getInterceptors() {
                return this.LIZ.LJ;
            }

            @Override // X.C1DHK
            public final OnMessageDuplicateListener LJ() {
                final C1DLE c1dle = this.LIZ;
                return new C1611450rvY(new InterfaceC1144304Sw() { // from class: X.0rvS
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c1dle.LIZ);
                    }
                });
            }

            @Override // X.C1DHK
            public final int LJI() {
                Integer num = this.LIZ.LJIJ;
                Intrinsics.checkNotNullExpressionValue(num, "access$getBufferSize$p(...)");
                return num.intValue();
            }

            @Override // X.C1DHK
            public final boolean LIZLLL() {
                Boolean value2 = LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                return value2.booleanValue();
            }

            @Override // X.C1DHK
            public final C1DHO LJIIIIZZ() {
                Integer value2 = LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION.INSTANCE.getValue();
                if (value2.intValue() <= 0) {
                    return null;
                }
                C2258321DKp c2258321DKp = this.LIZ.LJJIII;
                Intrinsics.checkNotNull(value2);
                c2258321DKp.LIZ = value2.intValue();
                return c2258321DKp;
            }
        };
        this.LJJIII = new C2258321DKp();
        this.LJJIIJ = new C1DHZ() { // from class: X.12hM
            @Override // X.C1DHZ
            public final C1DHX LIZIZ() {
                return null;
            }

            @Override // X.C1DHZ
            public final boolean LIZ() {
                return C19866212hN.LIZLLL();
            }

            @Override // X.C1DHZ
            public final long LIZJ() {
                return C19866212hN.LIZ();
            }

            @Override // X.C1DHZ
            public final boolean LIZLLL() {
                return C19866212hN.LIZIZ();
            }

            @Override // X.C1DHZ
            public final boolean enable() {
                return !C19866212hN.LJ();
            }

            @Override // X.C1DHZ
            public final String LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                sb.append("/webcast/im/gw/uplink/message/");
                return StringBuilderCache.release(sb);
            }
        };
        this.LJJIIJZLJL = new C1DHU() { // from class: X.1DLF
            @Override // X.C1DHU
            public final void onInit() {
                List<IInterceptor> list3 = this.a.LJ;
                if (list3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list3) {
                        if (obj instanceof C1DL8) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // X.C1DHU
            public final void onRelease() throws JSONException {
                C1DLE c1dle = this.a;
                c1dle.getClass();
                Boolean value2 = LIVE_BYTE_SYNC_MESSAGE_ENABLE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (value2.booleanValue()) {
                    C156Y c156y = C156Y.a;
                    C1623540sF3 c1623540sF3 = c1dle.LJIIJ;
                    c156y.getClass();
                    if (c1623540sF3 != null) {
                        C156Y.b.remove(c1623540sF3);
                    }
                    C1DGN.LIZ("unregister byte sync handler");
                }
                C1DLE c1dle2 = this.a;
                Disposable disposable = c1dle2.LJIILJJIL;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1dle2.LJIILJJIL = null;
                C1DL6 c1dl6 = this.a.LJIILL;
                if ((c1dl6 instanceof C1DL6) && c1dl6 != null) {
                    c1dl6.LIZ();
                }
                List<IInterceptor> list3 = this.a.LJ;
                if (list3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list3) {
                        if (obj instanceof C1DL8) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((C1DL8) it.next()).onRelease();
                    }
                }
                this.a.LJIIJJI.LIZJ("live_message");
            }

            @Override // X.C1DHU
            public final void onResume() {
                C1DLE c1dle = this.a;
                c1dle.getClass();
                Boolean value2 = LIVE_BYTE_SYNC_MESSAGE_ENABLE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (value2.booleanValue()) {
                    C156Y c156y = C156Y.a;
                    C1623540sF3 c1623540sF3 = c1dle.LJIIJ;
                    c156y.getClass();
                    if (c1623540sF3 != null) {
                        C156Y.b.add(c1623540sF3);
                    }
                    C1DGN.LIZ("register byte sync handler");
                }
                C1DLE c1dle2 = this.a;
                c1dle2.getClass();
                c1dle2.LJIILJJIL = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS932S0100000_48(c1dle2, 29), 533));
                List<IInterceptor> list3 = this.a.LJ;
                if (list3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list3) {
                        if (obj instanceof C1DL8) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // X.C1DHU
            public final void onStart() {
                C1DLE c1dle = this.a;
                c1dle.getClass();
                Boolean value2 = LIVE_BYTE_SYNC_MESSAGE_ENABLE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (value2.booleanValue()) {
                    C156Y c156y = C156Y.a;
                    C1623540sF3 c1623540sF3 = c1dle.LJIIJ;
                    c156y.getClass();
                    if (c1623540sF3 != null) {
                        C156Y.b.add(c1623540sF3);
                    }
                    C1DGN.LIZ("register byte sync handler");
                }
                C1DLE c1dle2 = this.a;
                c1dle2.getClass();
                c1dle2.LJIILJJIL = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS932S0100000_48(c1dle2, 29), 533));
                List<IInterceptor> list3 = this.a.LJ;
                if (list3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list3) {
                        if (obj instanceof C1DL8) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // X.C1DHU
            public final void LIZ(boolean z4) {
                C1DLE c1dle = this.a;
                c1dle.getClass();
                Boolean value2 = LIVE_BYTE_SYNC_MESSAGE_ENABLE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (value2.booleanValue()) {
                    C156Y c156y = C156Y.a;
                    C1623540sF3 c1623540sF3 = c1dle.LJIIJ;
                    c156y.getClass();
                    if (c1623540sF3 != null) {
                        C156Y.b.remove(c1623540sF3);
                    }
                    C1DGN.LIZ("unregister byte sync handler");
                }
                C1DLE c1dle2 = this.a;
                Disposable disposable = c1dle2.LJIILJJIL;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1dle2.LJIILJJIL = null;
                List<IInterceptor> list3 = this.a.LJ;
                if (list3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list3) {
                        if (obj instanceof C1DL8) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }
        };
    }
}
