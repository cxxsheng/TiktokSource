package X;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS;
import com.bytedance.android.livesdk.config.OPEN_PLATFORM_WS_MESSAGE_PUSH_ENABLE;
import com.bytedance.android.livesdk.config.WS_TIMEOUT_DEBUG_ENABLE;
import com.bytedance.android.livesdk.message.config.depend.MessageHttpClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258531DLk implements C1DHL {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<IInterceptor> LIZLLL;
    public final List<OnInterceptListener> LJ;
    public final String LJFF;
    public final HashMap<String, String> LJI;
    public final C1620750sAY LJII;
    public final C1DL6 LJIIIIZZ;
    public final C1408130mdc LJIIIZ;
    public final C937390aOM LJIIJ;
    public final C1DGI LJIIJJI;
    public final C2258551DLm LJIIL;
    public final Set<String> LJIILIIL;
    public final C2258561DLn LJIILJJIL;
    public final C2258591DLq LJIILL;
    public final C19867112hW LJIILLIIL;

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return null;
    }

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJIIL;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJIILJJIL;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJIILL;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJIILLIIL;
    }

    @Override // X.C1DHL
    public final ILogger getLogger() {
        return this.LJIIIZ;
    }

    @Override // X.C1DHL
    public final IMonitor getMonitor() {
        return this.LJIIJ;
    }

    @Override // X.C1DHL
    public final long getRoomId() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        HashMap map = new HashMap(((IHostNetwork) ServiceManager.LJIIJ(INetworkService.class)).getCommonParams());
        map.put("room_id", String.valueOf(this.LIZ));
        map.put("rid", String.valueOf(this.LIZ));
        map.put("aid", String.valueOf(((IHostContext) iServiceLJIIJ).appId()));
        String str = this.LIZIZ;
        str.toString();
        map.put("user_id", str);
        map.put("identity", this.LJFF);
        map.put("live_id", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).liveId()));
        String str2 = this.LIZJ;
        if (str2 != null) {
            map.put("room_tag", str2);
        }
        map.putAll(this.LJI);
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.1DLm] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1DLn] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.1DLq] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.12hW] */
    public C2258531DLk(Context context, long j, String userId, boolean z, List list) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = j;
        this.LIZIZ = userId;
        this.LIZJ = null;
        this.LIZLLL = list;
        this.LJ = null;
        if (z) {
            str = "anchor";
        } else {
            str = "audience";
        }
        this.LJFF = str;
        this.LJI = new HashMap<>();
        this.LJII = new C1620750sAY(z);
        Context applicationContext = context.getApplicationContext();
        this.LJIIIIZZ = new C1DL6();
        this.LJIIIZ = new C1408130mdc("BroadcastGame");
        this.LJIIJ = new C937390aOM();
        WS_TIMEOUT_DEBUG_ENABLE.INSTANCE.getValue().booleanValue();
        InterfaceC1144304Sw interfaceC1144304Sw = new InterfaceC1144304Sw() { // from class: X.076M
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
        this.LJIIJJI = new C1DGI(10009, applicationContext, interfaceC1144304Sw, new InterfaceC1144304Sw() { // from class: X.1DLv
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return Long.valueOf(this.LIZ.LIZ);
            }
        }, new InterfaceC1144304Sw() { // from class: X.1DM2
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                String str2 = this.LIZ.LIZJ;
                if (str2 == null) {
                    return "";
                }
                return str2;
            }
        }, new InterfaceC1144304Sw() { // from class: X.1DM6
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                this.LIZ.getClass();
                return Boolean.FALSE;
            }
        });
        this.LJIIL = new C1DI3() { // from class: X.1DLm
            @Override // X.C1DI3
            public final String LJ() {
                return null;
            }

            @Override // X.C1DI3
            public final boolean LJI() {
                return false;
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
            public final int LIZJ() {
                return C1611380rvR.LJFF();
            }

            @Override // X.C1DI3
            public final IWSClient LIZLLL() {
                return this.LIZ.LJIIJJI;
            }

            @Override // X.C1DI3
            public final C1DGR LJFF() {
                return this.LIZ.LJII;
            }

            @Override // X.C1DI3
            public final C1DH4 LJIIJ() {
                return new C1DH8(this.LIZ.LJIIJJI);
            }

            @Override // X.C1DI3
            public final InterfaceC19868012hf LIZ() {
                final C2258531DLk c2258531DLk = this.LIZ;
                return new MessageHttpClient(new InterfaceC1144304Sw() { // from class: X.1DLu
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c2258531DLk.LIZ);
                    }
                }, new InterfaceC1144304Sw() { // from class: X.1DM1
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        String str2 = c2258531DLk.LIZJ;
                        if (str2 == null) {
                            return "";
                        }
                        return str2;
                    }
                }, new InterfaceC1144304Sw() { // from class: X.05xo
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return new HashMap();
                    }
                });
            }

            @Override // X.C1DI3
            public final boolean LJIIIIZZ() {
                Integer value = OPEN_PLATFORM_WS_MESSAGE_PUSH_ENABLE.INSTANCE.getValue();
                if (value != null && value.intValue() == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C1DI3
            public final String getBaseUrl() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(C1479060oU1.LIZ());
                sb.append("/webcast/im/fetch/");
                return StringBuilderCache.release(sb);
            }
        };
        this.LJIILIIL = CollectionsKt___CollectionsKt.toSet(C1611380rvR.LJIIJ());
        this.LJIILJJIL = new C1DHK() { // from class: X.1DLn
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
                return this.LIZ.LJIILIIL;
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
                final C2258531DLk c2258531DLk = this.LIZ;
                return new C1611450rvY(new InterfaceC1144304Sw() { // from class: X.1DLt
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c2258531DLk.LIZ);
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
        this.LJIILL = new C1DHU() { // from class: X.1DLq
            @Override // X.C1DHU
            public final void onInit() {
                List<IInterceptor> list2 = this.a.LIZLLL;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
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
            public final void onResume() {
                List<IInterceptor> list2 = this.a.LIZLLL;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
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
                List<IInterceptor> list2 = this.a.LIZLLL;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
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
                C1DL6 c1dl6 = this.a.LJIIIIZZ;
                if ((c1dl6 instanceof C1DL6) && c1dl6 != null) {
                    c1dl6.LIZ();
                }
                List<IInterceptor> list2 = this.a.LIZLLL;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (obj instanceof C1DL8) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((C1DL8) it.next()).onRelease();
                    }
                }
                this.a.LJII.LIZJ("open_game_message");
            }

            @Override // X.C1DHU
            public final void LIZ(boolean z2) {
                List<IInterceptor> list2 = this.a.LIZLLL;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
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
        this.LJIILLIIL = new C1DHZ() { // from class: X.12hW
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
                sb.append(C1479060oU1.LIZ());
                sb.append("/webcast/im/gw/uplink/message/");
                return StringBuilderCache.release(sb);
            }
        };
    }
}
