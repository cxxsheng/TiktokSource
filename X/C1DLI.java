package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.config.LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT;
import com.bytedance.android.livesdk.config.WS_TIMEOUT_DEBUG_ENABLE;
import com.bytedance.android.livesdk.message.config.depend.MessageHttpClient;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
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
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DLI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DLI implements C1DHL {
    public static final AtomicInteger LJIL = new AtomicInteger(20000);
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public final List<? extends IInterceptor> LJ;
    public final List<OnInterceptListener> LJFF;
    public final String LJI;
    public final HashMap<String, String> LJII;
    public final C1620750sAY LJIIIIZZ;
    public Disposable LJIIIZ;
    public final C1DL6 LJIIJ;
    public final C1408130mdc LJIIJJI;
    public final C937390aOM LJIIL;
    public final C1DGI LJIILIIL;
    public final C1DGT LJIILJJIL;
    public final C1DLH LJIILL;
    public final List<C18C7> LJIILLIIL;
    public final Set<String> LJIIZILJ;
    public final C1DLL LJIJ;
    public final C2258331DKq LJIJI;
    public final C19866812hT LJIJJ;
    public final C1DLN LJIJJLI;

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJIILL;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LJIIJ;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJIJ;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJIJJLI;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJIJJ;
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
        return this.LIZIZ;
    }

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.LJIILJJIL);
    }

    public final Map<String, String> LIZIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddleWareHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        HashMap map = new HashMap(((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getCommonParams());
        map.put("room_id", String.valueOf(this.LIZIZ));
        map.put("rid", String.valueOf(this.LIZIZ));
        map.put("aid", String.valueOf(((IMiddleWareHostContext) iServiceLJIIJ).hostAppId()));
        map.put("user_id", this.LIZJ);
        map.put("identity", this.LJI);
        map.put("live_id", String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).liveId()));
        map.putAll(this.LJII);
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1DLH] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.1DLL] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.12hT] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.1DLN] */
    public C1DLI(Context context, String scene, long j, String userId, Map<String, String> extraParams, List<? extends IInterceptor> list, List<? extends OnInterceptListener> list2) {
        List<C18C7> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = scene;
        this.LIZIZ = j;
        this.LIZJ = userId;
        this.LIZLLL = extraParams;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = "audience";
        HashMap<String, String> map = new HashMap<>();
        this.LJII = map;
        C1620750sAY c1620750sAY = new C1620750sAY(false);
        this.LJIIIIZZ = c1620750sAY;
        Context applicationContext = context.getApplicationContext();
        this.LJIIJ = new C1DL6();
        this.LJIIJJI = new C1408130mdc(scene);
        this.LJIIL = new C937390aOM();
        WS_TIMEOUT_DEBUG_ENABLE.INSTANCE.getValue().booleanValue();
        InterfaceC1144304Sw interfaceC1144304Sw = new InterfaceC1144304Sw() { // from class: X.076R
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                String value;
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
        int iIncrementAndGet = LJIL.incrementAndGet();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        C1DGI c1dgi = new C1DGI(iIncrementAndGet, applicationContext, interfaceC1144304Sw, new InterfaceC1144304Sw() { // from class: X.1DLV
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return Long.valueOf(this.LIZ.LIZIZ);
            }
        }, new InterfaceC1144304Sw() { // from class: X.0roB
            @Override // X.InterfaceC1144304Sw
            public final /* bridge */ /* synthetic */ Object get() {
                return "";
            }
        }, new InterfaceC1144304Sw() { // from class: X.1DLe
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                this.LIZ.getClass();
                return Boolean.FALSE;
            }
        });
        this.LJIILIIL = c1dgi;
        this.LJIILJJIL = new C1DGT(c1620750sAY, c1dgi.LJIIIZ);
        this.LJIILL = new C1DI3() { // from class: X.1DLH
            @Override // X.C1DI3
            public final int LIZJ() {
                return 15;
            }

            @Override // X.C1DI3
            public final boolean LJI() {
                return true;
            }

            @Override // X.C1DI3
            public final void LJII() {
            }

            @Override // X.C1DI3
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.C1DI3
            public final Map<String, String> LIZIZ() {
                return this.LIZ.LIZIZ();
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
            public final C1DH4 LJIIJ() {
                return new C1DH8(this.LIZ.LJIILIIL);
            }

            @Override // X.C1DI3
            public final InterfaceC19868012hf LIZ() {
                final C1DLI c1dli = this.LIZ;
                return new MessageHttpClient(new InterfaceC1144304Sw() { // from class: X.1DLU
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c1dli.LIZIZ);
                    }
                }, new InterfaceC1144304Sw() { // from class: X.0roA
                    @Override // X.InterfaceC1144304Sw
                    public final /* bridge */ /* synthetic */ Object get() {
                        return "";
                    }
                }, new InterfaceC1144304Sw() { // from class: X.1DLQ
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        HashMap map2 = new HashMap();
                        Pair<String, String> pairLIZIZ = c1dli.LJIILJJIL.LIZIZ();
                        if (pairLIZIZ != null) {
                            map2.put(pairLIZIZ.getFirst(), pairLIZIZ.getSecond());
                        }
                        return map2;
                    }
                });
            }

            @Override // X.C1DI3
            public final boolean LJIIIIZZ() {
                if (!C1611380rvR.LJIIL() && !Intrinsics.areEqual(this.LIZ.LIZ, "avatar_room")) {
                    return false;
                }
                return true;
            }

            @Override // X.C1DI3
            public final String LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wss://");
                sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                sb.append("/webcast/im/push/");
                sb.append(this.LIZ.LIZ);
                sb.append('/');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1DI3
            public final String getBaseUrl() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                String str = C1DL0.LIZ;
                sb.append(C1DL0.LIZ(this.LIZ.LIZ));
                return StringBuilderCache.release(sb);
            }
        };
        if (LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT.INSTANCE.getValue().booleanValue()) {
            String wsMethod = MessageType.CHAT.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(new C18C7(wsMethod));
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJIILLIIL = listEmptyList;
        this.LJIIZILJ = CollectionsKt___CollectionsKt.toSet(C1611380rvR.LJIIJ());
        this.LJIJ = new C1DHK() { // from class: X.1DLL
            @Override // X.C1DHK
            public final void LIZIZ() {
            }

            @Override // X.C1DHK
            public final int LJI() {
                return 512;
            }

            @Override // X.C1DHK
            public final List<C18C7> LIZ() {
                return this.LIZ.LJIILLIIL;
            }

            @Override // X.C1DHK
            public final long LIZJ() {
                return C1611380rvR.LJIIIIZZ();
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return this.LIZ.LJIIZILJ;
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
                final C1DLI c1dli = this.LIZ;
                return new C1611450rvY(new InterfaceC1144304Sw() { // from class: X.1DLT
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c1dli.LIZIZ);
                    }
                });
            }

            @Override // X.C1DHK
            public final boolean LIZLLL() {
                Boolean value = LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.booleanValue();
            }

            @Override // X.C1DHK
            public final C1DHO LJIIIIZZ() {
                Integer value = LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION.INSTANCE.getValue();
                if (value.intValue() <= 0) {
                    return null;
                }
                C2258331DKq c2258331DKq = this.LIZ.LJIJI;
                Intrinsics.checkNotNull(value);
                c2258331DKq.LIZ = value.intValue();
                return c2258331DKq;
            }
        };
        this.LJIJI = new C2258331DKq();
        this.LJIJJ = new C1DHZ() { // from class: X.12hT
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
                return false;
            }

            @Override // X.C1DHZ
            public final long LIZJ() {
                return C19866212hN.LIZ();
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
        this.LJIJJLI = new C1DHU() { // from class: X.1DLN
            @Override // X.C1DHU
            public final void onInit() {
                List<? extends IInterceptor> list3 = this.a.LJ;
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
                C1DLI c1dli = this.a;
                Disposable disposable = c1dli.LJIIIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1dli.LJIIIZ = null;
                C1DL6 c1dl6 = this.a.LJIIJ;
                if ((c1dl6 instanceof C1DL6) && c1dl6 != null) {
                    c1dl6.LIZ();
                }
                List<? extends IInterceptor> list3 = this.a.LJ;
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
                this.a.LJIIIIZZ.LIZJ("live_message");
            }

            @Override // X.C1DHU
            public final void onResume() {
                C1DLI c1dli = this.a;
                c1dli.getClass();
                c1dli.LJIIIZ = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS932S0100000_48(c1dli, 30), 534));
                List<? extends IInterceptor> list3 = this.a.LJ;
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
                C1DLI c1dli = this.a;
                c1dli.getClass();
                c1dli.LJIIIZ = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS932S0100000_48(c1dli, 30), 534));
                List<? extends IInterceptor> list3 = this.a.LJ;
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
            public final void LIZ(boolean z) {
                C1DLI c1dli = this.a;
                Disposable disposable = c1dli.LJIIIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1dli.LJIIIZ = null;
                List<? extends IInterceptor> list3 = this.a.LJ;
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
        map.putAll(extraParams);
    }
}
