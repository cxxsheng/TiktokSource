package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.text.TextUtils;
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
import com.ss.ugc.live.sdk.msg.config.NetworkConfigV2;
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

/* renamed from: X.1DL9, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DL9 implements C1DHL {
    public static final AtomicInteger LJIJJLI = new AtomicInteger(0);
    public static final ArrayList<Integer> LJIL = CollectionsKt__CollectionsKt.arrayListOf(10011, 10012, 10013, 10014, 10015);
    public final long LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final List<IInterceptor> LIZLLL;
    public final List<OnInterceptListener> LJ;
    public final String LJFF;
    public final HashMap<String, String> LJI;
    public final C1620750sAY LJII;
    public Disposable LJIIIIZZ;
    public final C1DL6 LJIIIZ;
    public final C1408130mdc LJIIJ;
    public final C937390aOM LJIIJJI;
    public final C1DGI LJIIL;
    public final C1DGT LJIILIIL;
    public final C1DLA LJIILJJIL;
    public final List<C18C7> LJIILL;
    public final Set<String> LJIILLIIL;
    public final C1DLB LJIIZILJ;
    public final C2258341DKr LJIJ;
    public final C19866912hU LJIJI;
    public final C1DLC LJIJJ;

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJIILJJIL;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LJIIIZ;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJIIZILJ;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJIJJ;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJIJI;
    }

    @Override // X.C1DHL
    public final ILogger getLogger() {
        return this.LJIIJ;
    }

    @Override // X.C1DHL
    public final IMonitor getMonitor() {
        return this.LJIIJJI;
    }

    @Override // X.C1DHL
    public final long getRoomId() {
        return this.LIZ;
    }

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.LJIILIIL);
    }

    public final Map<String, String> LIZIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddleWareHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        HashMap map = new HashMap(((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getCommonParams());
        map.put("room_id", String.valueOf(this.LIZ));
        map.put("rid", String.valueOf(this.LIZ));
        map.put("aid", String.valueOf(((IMiddleWareHostContext) iServiceLJIIJ).hostAppId()));
        map.put("user_id", this.LIZIZ);
        map.put("identity", this.LJFF);
        map.put("live_id", String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).liveId()));
        map.putAll(this.LJI);
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.1DLA] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.1DLB] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.12hU] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.1DLC] */
    public C1DL9(Context context, long j, String userId, Map<String, String> extraParams, List<? extends IInterceptor> list, List<? extends OnInterceptListener> list2) {
        List<C18C7> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = j;
        this.LIZIZ = userId;
        this.LIZJ = extraParams;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = "audience";
        HashMap<String, String> map = new HashMap<>();
        this.LJI = map;
        C1620750sAY c1620750sAY = new C1620750sAY(false);
        this.LJII = c1620750sAY;
        Context applicationContext = context.getApplicationContext();
        this.LJIIIZ = new C1DL6();
        this.LJIIJ = new C1408130mdc("preview");
        this.LJIIJJI = new C937390aOM();
        WS_TIMEOUT_DEBUG_ENABLE.INSTANCE.getValue().booleanValue();
        InterfaceC1144304Sw interfaceC1144304Sw = new InterfaceC1144304Sw() { // from class: X.076S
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
        Integer num = LJIL.get(LJIJJLI.incrementAndGet() % 5);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        int iIntValue = num.intValue();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        C1DGI c1dgi = new C1DGI(iIntValue, applicationContext, interfaceC1144304Sw, new InterfaceC1144304Sw() { // from class: X.1DLY
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return Long.valueOf(this.LIZ.LIZ);
            }
        }, new InterfaceC1144304Sw() { // from class: X.0roD
            @Override // X.InterfaceC1144304Sw
            public final /* bridge */ /* synthetic */ Object get() {
                return "";
            }
        }, new InterfaceC1144304Sw() { // from class: X.1DLf
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                this.LIZ.getClass();
                return Boolean.FALSE;
            }
        });
        this.LJIIL = c1dgi;
        this.LJIILIIL = new C1DGT(c1620750sAY, c1dgi.LJIIIZ);
        this.LJIILJJIL = new NetworkConfigV2() { // from class: X.1DLA
            @Override // X.C1DI3
            public final void LJII() {
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.C1DI3
            public final Map<String, String> LIZIZ() {
                return this.LIZ.LIZIZ();
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final int LIZJ() {
                return C1611380rvR.LJFF();
            }

            @Override // X.C1DI3
            public final IWSClient LIZLLL() {
                return this.LIZ.LJIIL;
            }

            @Override // X.C1DI3
            public final C1DGR LJFF() {
                return this.LIZ.LJII;
            }

            @Override // X.C1DI3
            public final boolean LJIIIIZZ() {
                return C1611380rvR.LJIIL();
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final boolean LJI() {
                return C1611380rvR.LJ().getPreview();
            }

            @Override // X.C1DI3
            public final C1DH4 LJIIJ() {
                return new C1DH8(this.LIZ.LJIIL);
            }

            @Override // X.C1DI3
            public final InterfaceC19868012hf LIZ() {
                final C1DL9 c1dl9 = this.LIZ;
                return new MessageHttpClient(new InterfaceC1144304Sw() { // from class: X.1DLX
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c1dl9.LIZ);
                    }
                }, new InterfaceC1144304Sw() { // from class: X.0roC
                    @Override // X.InterfaceC1144304Sw
                    public final /* bridge */ /* synthetic */ Object get() {
                        return "";
                    }
                }, new InterfaceC1144304Sw() { // from class: X.1DLR
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        HashMap map2 = new HashMap();
                        Pair<String, String> pairLIZIZ = c1dl9.LJIILIIL.LIZIZ();
                        if (pairLIZIZ != null) {
                            map2.put(pairLIZIZ.getFirst(), pairLIZIZ.getSecond());
                        }
                        return map2;
                    }
                });
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2
            public final long LJIIJJI() {
                Long value = C637550Oso.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.longValue();
            }

            @Override // com.ss.ugc.live.sdk.msg.config.NetworkConfigV2, X.C1DI3
            public final String LJ() {
                if (!TextUtils.isEmpty(C1611380rvR.LJ().getPreviewDefaultWsUrl())) {
                    return C1611380rvR.LJ().getPreviewDefaultWsUrl();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wss://");
                sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                String str = C1DL0.LIZ;
                sb.append(C1DL0.LJ);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1DI3
            public final String getBaseUrl() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                String str = C1DL0.LIZ;
                sb.append(C1DL0.LIZLLL);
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
        this.LJIILL = listEmptyList;
        this.LJIILLIIL = CollectionsKt___CollectionsKt.toSet(C1611380rvR.LJIIJ());
        this.LJIIZILJ = new C1DHK() { // from class: X.1DLB
            @Override // X.C1DHK
            public final void LIZIZ() {
            }

            @Override // X.C1DHK
            public final int LJI() {
                return 512;
            }

            @Override // X.C1DHK
            public final List<C18C7> LIZ() {
                return this.LIZ.LJIILL;
            }

            @Override // X.C1DHK
            public final long LIZJ() {
                return C1611380rvR.LJIIIIZZ();
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return this.LIZ.LJIILLIIL;
            }

            @Override // X.C1DHK
            public final long LJII() {
                return C1611380rvR.LJIIIZ();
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
                final C1DL9 c1dl9 = this.LIZ;
                return new C1611450rvY(new InterfaceC1144304Sw() { // from class: X.1DLW
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c1dl9.LIZ);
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
                C2258341DKr c2258341DKr = this.LIZ.LJIJ;
                Intrinsics.checkNotNull(value);
                c2258341DKr.LIZ = value.intValue();
                return c2258341DKr;
            }
        };
        this.LJIJ = new C2258341DKr();
        this.LJIJI = new C1DHZ() { // from class: X.12hU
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
        this.LJIJJ = new C1DHU() { // from class: X.1DLC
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
                C1DL9 c1dl9 = this.a;
                Disposable disposable = c1dl9.LJIIIIZZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1dl9.LJIIIIZZ = null;
                C1DL6 c1dl6 = this.a.LJIIIZ;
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
                this.a.LJII.LIZJ("live_message");
            }

            @Override // X.C1DHU
            public final void onResume() {
                C1DL9 c1dl9 = this.a;
                c1dl9.getClass();
                c1dl9.LJIIIIZZ = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS932S0100000_48(c1dl9, 31), 535));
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
                C1DL9 c1dl9 = this.a;
                c1dl9.getClass();
                c1dl9.LJIIIIZZ = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS932S0100000_48(c1dl9, 31), 535));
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
            public final void LIZ(boolean z) {
                C1DL9 c1dl9 = this.a;
                Disposable disposable = c1dl9.LJIIIIZZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1dl9.LJIIIIZZ = null;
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
        map.putAll(extraParams);
    }
}
