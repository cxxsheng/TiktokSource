package X;

import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.config.LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS;
import com.bytedance.android.livesdk.config.LIVE_ROOM_CHANNEL_WS_MESSAGE_PUSH_ENABLE;
import com.bytedance.android.livesdk.config.WS_TIMEOUT_DEBUG_ENABLE;
import com.bytedance.android.livesdk.message.config.depend.MessageHttpClient;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258511DLi implements C1DHL {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<IInterceptor> LIZLLL;
    public final List<OnInterceptListener> LJ;
    public final ILogger LJFF;
    public final String LJI;
    public final HashMap<String, String> LJII;
    public final C1620750sAY LJIIIIZZ;
    public Disposable LJIIIZ;
    public final C1DL6 LJIIJ;
    public final ILogger LJIIJJI;
    public final C937390aOM LJIIL;
    public final C1DGI LJIILIIL;
    public final C2258521DLj LJIILJJIL;
    public final Set<String> LJIILL;
    public final C2258571DLo LJIILLIIL;
    public final C2258501DLh LJIIZILJ;
    public final C19866612hR LJIJ;

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return null;
    }

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJIILJJIL;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LJIIJ;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJIILLIIL;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJIIZILJ;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJIJ;
    }

    @Override // X.C1DHL
    public final ILogger getLogger() {
        return this.LJIIJJI;
    }

    @Override // X.C1DHL
    public final IMonitor getMonitor() {
        return this.LJIIL;
    }

    @Override // X.C1DHL
    public final long getRoomId() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.1DLj] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1DLo] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.1DLh] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.12hR] */
    public C2258511DLi(Context context, long j, String userId, boolean z, List list, List list2, C1579210r5Y channelLogger) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(channelLogger, "channelLogger");
        this.LIZ = j;
        this.LIZIZ = userId;
        this.LIZJ = null;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = channelLogger;
        if (z) {
            str = "anchor";
        } else {
            str = "audience";
        }
        this.LJI = str;
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new C1620750sAY(z);
        Context applicationContext = context.getApplicationContext();
        this.LJIIJ = new C1DL6();
        this.LJIIJJI = channelLogger;
        this.LJIIL = new C937390aOM();
        WS_TIMEOUT_DEBUG_ENABLE.INSTANCE.getValue().booleanValue();
        InterfaceC1144304Sw interfaceC1144304Sw = new InterfaceC1144304Sw() { // from class: X.076N
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                String value;
                InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class);
                if (interfaceC1429040nBL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
                    Map<String, String> mapM2 = interfaceC1429040nBL.M2(StringBuilderCache.release(sb));
                    if (mapM2 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : mapM2.entrySet()) {
                            String key = entry.getKey();
                            if (key != null && key.length() != 0 && (value = entry.getValue()) != null && value.length() != 0) {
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
        this.LJIILIIL = new C1DGI(10010, applicationContext, interfaceC1144304Sw, new InterfaceC1144304Sw() { // from class: X.1DLy
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return Long.valueOf(this.LIZ.LIZ);
            }
        }, new InterfaceC1144304Sw() { // from class: X.1DM4
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                String str2 = this.LIZ.LIZJ;
                if (str2 == null) {
                    return "";
                }
                return str2;
            }
        }, new InterfaceC1144304Sw() { // from class: X.0rq4
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                this.LIZ.getClass();
                return Boolean.FALSE;
            }
        });
        this.LJIILJJIL = new C1DI3() { // from class: X.1DLj
            @Override // X.C1DI3
            public final void LJII() {
            }

            @Override // X.C1DI3
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.C1DI3
            public final int LIZJ() {
                return C1611380rvR.LJFF();
            }

            @Override // X.C1DI3
            public final IWSClient LIZLLL() {
                return this.LIZ.LJIILIIL;
            }

            @Override // X.C1DI3
            public final C1DGR LJFF() {
                return this.LIZ.LJIIIIZZ;
            }

            @Override // X.C1DI3
            public final boolean LJI() {
                return C1611380rvR.LJ().getChannel();
            }

            @Override // X.C1DI3
            public final C1DH4 LJIIJ() {
                return new C1DH8(this.LIZ.LJIILIIL);
            }

            @Override // X.C1DI3
            public final InterfaceC19868012hf LIZ() {
                final C2258511DLi c2258511DLi = this.LIZ;
                return new MessageHttpClient(new InterfaceC1144304Sw() { // from class: X.1DLx
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c2258511DLi.LIZ);
                    }
                }, new InterfaceC1144304Sw() { // from class: X.1DM3
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        String str2 = c2258511DLi.LIZJ;
                        if (str2 == null) {
                            return "";
                        }
                        return str2;
                    }
                }, new InterfaceC1144304Sw() { // from class: X.05xp
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return new HashMap();
                    }
                });
            }

            @Override // X.C1DI3
            public final String LJ() {
                if (!TextUtils.isEmpty(C1611380rvR.LJ().getChannelDefaultWsUrl())) {
                    return C1611380rvR.LJ().getChannelDefaultWsUrl();
                }
                return "wss://webcast100-ws-c.amemv.com/webcast/im/push/channel/";
            }

            @Override // X.C1DI3
            public final boolean LJIIIIZZ() {
                Boolean value = LIVE_ROOM_CHANNEL_WS_MESSAGE_PUSH_ENABLE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.booleanValue();
            }

            @Override // X.C1DI3
            public final String getBaseUrl() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
                sb.append("/webcast/im/fetch/channel/");
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1DI3
            public final Map<String, String> LIZIZ() {
                C2258511DLi c2258511DLi = this.LIZ;
                c2258511DLi.getClass();
                IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostContext.class);
                Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                HashMap map = new HashMap(((IHostNetwork) ServiceManager.LJIIJ(INetworkService.class)).getCommonParams());
                map.put("room_id", String.valueOf(c2258511DLi.LIZ));
                map.put("rid", String.valueOf(c2258511DLi.LIZ));
                map.put("aid", String.valueOf(((IHostContext) iServiceLJIIJ).hostAppId()));
                map.put("user_id", c2258511DLi.LIZIZ);
                map.put("identity", c2258511DLi.LJI);
                map.put("live_id", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).liveId()));
                String str2 = c2258511DLi.LIZJ;
                if (str2 != null) {
                    map.put("room_tag", str2);
                }
                map.putAll(c2258511DLi.LJII);
                return map;
            }
        };
        this.LJIILL = CollectionsKt___CollectionsKt.toSet(C1611380rvR.LJIIJ());
        this.LJIILLIIL = new C1DHK() { // from class: X.1DLo
            @Override // X.C1DHK
            public final void LIZIZ() {
            }

            @Override // X.C1DHK
            public final long LIZJ() {
                return 1200L;
            }

            @Override // X.C1DHK
            public final int LJI() {
                return 512;
            }

            @Override // X.C1DHK
            public final long LJII() {
                return 200L;
            }

            @Override // X.C1DHK
            public final C1DHO LJIIIIZZ() {
                return null;
            }

            @Override // X.C1DHK
            public final List<C18C7> LIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return this.LIZ.LJIILL;
            }

            @Override // X.C1DHK
            public final List<OnInterceptListener> LJIIIZ() {
                return this.LIZ.LJ;
            }

            @Override // X.C1DHK
            public final List<IInterceptor> getInterceptors() {
                return this.LIZ.LIZLLL;
            }

            @Override // X.C1DHK
            public final OnMessageDuplicateListener LJ() {
                final C2258511DLi c2258511DLi = this.LIZ;
                return new C1611450rvY(new InterfaceC1144304Sw() { // from class: X.1DLw
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c2258511DLi.LIZ);
                    }
                });
            }

            @Override // X.C1DHK
            public final boolean LIZLLL() {
                Boolean value = LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.booleanValue();
            }
        };
        this.LJIIZILJ = new C1DHU() { // from class: X.1DLh
            @Override // X.C1DHU
            public final void onInit() {
                List<IInterceptor> list3 = this.a.LIZLLL;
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
                C2258511DLi c2258511DLi = this.a;
                Disposable disposable = c2258511DLi.LJIIIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c2258511DLi.LJIIIZ = null;
                C1DL6 c1dl6 = this.a.LJIIJ;
                if ((c1dl6 instanceof C1DL6) && c1dl6 != null) {
                    c1dl6.LIZ();
                }
                List<IInterceptor> list3 = this.a.LIZLLL;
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
                this.a.LJIIIIZZ.LIZJ("room_channel_message");
            }

            @Override // X.C1DHU
            public final void onResume() {
                C2258511DLi c2258511DLi = this.a;
                c2258511DLi.getClass();
                c2258511DLi.LJIIIZ = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c2258511DLi, 19), 5));
                List<IInterceptor> list3 = this.a.LIZLLL;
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
                C2258511DLi c2258511DLi = this.a;
                c2258511DLi.getClass();
                c2258511DLi.LJIIIZ = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c2258511DLi, 19), 5));
                List<IInterceptor> list3 = this.a.LIZLLL;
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
            public final void LIZ(boolean z2) {
                C2258511DLi c2258511DLi = this.a;
                Disposable disposable = c2258511DLi.LJIIIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c2258511DLi.LJIIIZ = null;
                List<IInterceptor> list3 = this.a.LIZLLL;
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
        this.LJIJ = new C1DHZ() { // from class: X.12hR
            @Override // X.C1DHZ
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C1DHZ
            public final C1DHX LIZIZ() {
                return null;
            }

            @Override // X.C1DHZ
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.C1DHZ
            public final boolean enable() {
                return true;
            }

            @Override // X.C1DHZ
            public final long LIZJ() {
                return C19866212hN.LIZ();
            }

            @Override // X.C1DHZ
            public final String LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
                sb.append("/webcast/im/gw/uplink/message/");
                return StringBuilderCache.release(sb);
            }
        };
    }
}
