package X;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.config.LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS;
import com.bytedance.android.livesdk.interactivity.seek.v2.SeekMessageHttpClient;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2258541DLl implements InterfaceC1601410rfM {
    public final DataCenter LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final int LJI;
    public final long LJII;
    public final List<IInterceptor> LJIIIIZZ;
    public final List<OnInterceptListener> LJIIIZ;
    public final String LJIIJ;
    public final HashMap<String, String> LJIIJJI;
    public final C1620750sAY LJIIL;
    public final C1DL6 LJIILIIL;
    public final C1408130mdc LJIILJJIL;
    public final C937390aOM LJIILL;
    public boolean LJIILLIIL;
    public final VideoContext LJIIZILJ;
    public String LJIJ;
    public final C1603190riE LJIJI;
    public final C2258611DLs LJIJJ;
    public final List<C18C7> LJIJJLI;
    public final Set<String> LJIL;
    public final C2258581DLp LJJ;
    public final C19866312hO LJJI;
    public final C2258601DLr LJJIFFI;
    public final Lazy LJJII;

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJIJJ;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LJIILIIL;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJJ;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJJIFFI;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJJI;
    }

    @Override // X.C1DHL
    public final ILogger getLogger() {
        return this.LJIILJJIL;
    }

    @Override // X.C1DHL
    public final IMonitor getMonitor() {
        return this.LJIILL;
    }

    @Override // X.C1DHL
    public final long getRoomId() {
        return this.LIZIZ;
    }

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public String LIZIZ() {
        if (((Boolean) this.LJJII.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
            sb.append("/webcast/im/fetch/traceable/");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
        sb2.append("/webcast/im/fetch/");
        return StringBuilderCache.release(sb2);
    }

    public HashMap<String, String> LJIIIIZZ() {
        VideoContext videoContext;
        String string;
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        HashMap<String, String> map = new HashMap<>(((IHostNetwork) ServiceManager.LJIIJ(INetworkService.class)).getCommonParams());
        map.put("room_id", String.valueOf(this.LIZIZ));
        map.put("rid", String.valueOf(this.LIZIZ));
        map.put("aid", String.valueOf(((IHostContext) iServiceLJIIJ).hostAppId()));
        map.put("user_id", this.LIZJ);
        map.put("identity", this.LJIIJ);
        map.put("live_id", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).liveId()));
        String str = this.LIZLLL;
        if (str != null) {
            map.put("room_tag", str);
        }
        map.put("episode_id", String.valueOf(this.LJFF));
        map.put("episode_stage", String.valueOf(this.LJI));
        map.put("season_id", String.valueOf(this.LJII));
        map.put("get_history", "2");
        if (this.LJI == 4) {
            EpisodeBasicInfo episodeBasicInfo = DataCenterExtensionsKt.episode(this.LIZ).episodeBasicInfo;
            if (episodeBasicInfo == null || (string = Long.valueOf(episodeBasicInfo.getReplayCameraId()).toString()) == null) {
                string = "0";
            }
            map.put("camera_id", string);
        }
        VSDataContext.f6253m.getClass();
        VSDataContext vSDataContextLIZ = C1566805y3.LIZ();
        if (vSDataContextLIZ != null && vSDataContextLIZ.cl1().getValue().booleanValue() && (this.LJIILLIIL || ((videoContext = this.LJIIZILJ) != null && videoContext.getCurrentPosition() == 0))) {
            map.put("system_type", "3");
            if (this.LJIILLIIL) {
                this.LJIILLIIL = false;
            }
        }
        map.putAll(this.LJIIJJI);
        return map;
    }

    @Override // X.InterfaceC1601410rfM
    public final void LIZLLL(String cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.LJIJ = cursor;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0riE] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1DLs] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.1DLp] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.12hO] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.1DLr] */
    public C2258541DLl(DataCenter dataCenter, Context context, long j, String userId, boolean z, long j2, int i, long j3, List list) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = dataCenter;
        this.LIZIZ = j;
        this.LIZJ = userId;
        this.LIZLLL = "format";
        this.LJ = z;
        this.LJFF = j2;
        this.LJI = i;
        this.LJII = j3;
        this.LJIIIIZZ = list;
        this.LJIIIZ = null;
        this.LJIIJ = "audience";
        this.LJIIJJI = new HashMap<>();
        this.LJIIL = new C1620750sAY(false);
        this.LJIILIIL = new C1DL6();
        this.LJIILJJIL = new C1408130mdc("Seek");
        this.LJIILL = new C937390aOM();
        this.LJIILLIIL = true;
        this.LJIIZILJ = VideoContext.getVideoContext(context);
        this.LJIJ = "0";
        this.LJIJI = new InterfaceC1144304Sw() { // from class: X.0riE
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                C2258541DLl c2258541DLl = this.LIZ;
                if (c2258541DLl.LJ) {
                    long j4 = 1000;
                    long jLIZIZ = (C902570ZMe.LIZIZ(c2258541DLl.LIZ) / j4) * j4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(jLIZIZ);
                    sb.append('_');
                    sb.append(jLIZIZ + j4);
                    return StringBuilderCache.release(sb);
                }
                return c2258541DLl.LJIJ;
            }
        };
        this.LJIJJ = new C1DI3() { // from class: X.1DLs
            @Override // X.C1DI3
            public final IWSClient LIZLLL() {
                return null;
            }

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
            public final boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.C1DI3
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.C1DI3
            public final C1DH4 LJIIJ() {
                return null;
            }

            @Override // X.C1DI3
            public final Map<String, String> LIZIZ() {
                return this.LIZ.LJIIIIZZ();
            }

            @Override // X.C1DI3
            public final int LIZJ() {
                return C1611380rvR.LJFF();
            }

            @Override // X.C1DI3
            public final C1DGR LJFF() {
                return this.LIZ.LJIIL;
            }

            @Override // X.C1DI3
            public final String getBaseUrl() {
                return this.LIZ.LIZIZ();
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.1DM5] */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.1DM0] */
            @Override // X.C1DI3
            public final InterfaceC19868012hf LIZ() {
                final C2258541DLl c2258541DLl = this.LIZ;
                return new SeekMessageHttpClient(new InterfaceC1144304Sw() { // from class: X.1DM0
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c2258541DLl.LIZIZ);
                    }
                }, new InterfaceC1144304Sw() { // from class: X.1DM5
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        String str = c2258541DLl.LIZLLL;
                        if (str == null) {
                            return "";
                        }
                        return str;
                    }
                }, c2258541DLl.LJIJI);
            }
        };
        this.LJIJJLI = CollectionsKt__CollectionsKt.emptyList();
        this.LJIL = CollectionsKt___CollectionsKt.toSet(C1611380rvR.LJIIJ());
        this.LJJ = new C1DHK() { // from class: X.1DLp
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
                return this.LIZ.LJIJJLI;
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return this.LIZ.LJIL;
            }

            @Override // X.C1DHK
            public final List<OnInterceptListener> LJIIIZ() {
                return this.LIZ.LJIIIZ;
            }

            @Override // X.C1DHK
            public final List<IInterceptor> getInterceptors() {
                return this.LIZ.LJIIIIZZ;
            }

            @Override // X.C1DHK
            public final OnMessageDuplicateListener LJ() {
                final C2258541DLl c2258541DLl = this.LIZ;
                return new C1611450rvY(new InterfaceC1144304Sw() { // from class: X.1DLz
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return Long.valueOf(c2258541DLl.LIZIZ);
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
        this.LJJI = new C1DHZ() { // from class: X.12hO
            @Override // X.C1DHZ
            public final C1DHX LIZIZ() {
                return null;
            }

            @Override // X.C1DHZ
            public final boolean enable() {
                return true;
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
            public final String LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain());
                sb.append("/webcast/im/gw/uplink/message/");
                return StringBuilderCache.release(sb);
            }
        };
        this.LJJIFFI = new C1DHU() { // from class: X.1DLr
            @Override // X.C1DHU
            public final void onInit() {
                List<IInterceptor> list2 = this.a.LJIIIIZZ;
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
                List<IInterceptor> list2 = this.a.LJIIIIZZ;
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
                List<IInterceptor> list2 = this.a.LJIIIIZZ;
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
                C1DL6 c1dl6 = this.a.LJIILIIL;
                if ((c1dl6 instanceof C1DL6) && c1dl6 != null) {
                    c1dl6.LIZ();
                }
                List<IInterceptor> list2 = this.a.LJIIIIZZ;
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
                this.a.LJIIL.LIZJ("seek_message");
            }

            @Override // X.C1DHU
            public final void LIZ(boolean z2) {
                List<IInterceptor> list2 = this.a.LJIIIIZZ;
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
        this.LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(142));
    }
}
