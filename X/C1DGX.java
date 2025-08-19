package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.independent.PlatformIndependentMessageConfig$networkConfig$1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGX, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGX implements C1DHL {
    public final String LIZ;
    public final HashMap<String, String> LIZIZ;
    public final C2257201DGh LIZJ;
    public final C2257131DGa LIZLLL;
    public final ILogger LJ;
    public final IMonitor LJFF;
    public final C2256921DFf LJI;
    public final PlatformIndependentMessageConfig$networkConfig$1 LJII;
    public final List<C18C7> LJIIIIZZ;
    public final Set<String> LJIIIZ;
    public final C1DGY LJIIJ;
    public final C1DGW LJIIJJI;
    public final C1DGZ LJIIL;
    public final String LJIILIIL;
    public final long LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final Map<String, String> LJIJ;
    public final List<? extends IInterceptor> LJIJI;
    public final List<OnInterceptListener> LJIJJ;
    public final C1DGR LJIJJLI;
    public final IWRDSDecoder LJIL;

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJII;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJIIJ;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJIIL;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJIIJJI;
    }

    @Override // X.C1DHL
    public final ILogger getLogger() {
        return this.LJ;
    }

    @Override // X.C1DHL
    public final IMonitor getMonitor() {
        return this.LJFF;
    }

    @Override // X.C1DHL
    public final long getRoomId() {
        return this.LJIILJJIL;
    }

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.1DGY] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1DGW] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.1DGZ] */
    public C1DGX(int i, String scene, long j, String str, Map extraParams, List list, List list2, C1DGR c1dgr, IWRDSDecoder iWRDSDecoder) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LJIILIIL = scene;
        this.LJIILJJIL = j;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = str;
        this.LJIJ = extraParams;
        this.LJIJI = list;
        this.LJIJJ = list2;
        this.LJIJJLI = c1dgr;
        this.LJIL = iWRDSDecoder;
        this.LIZ = "audience";
        HashMap<String, String> map = new HashMap<>();
        this.LIZIZ = map;
        this.LIZJ = new C2257201DGh(c1dgr, iWRDSDecoder);
        MessagePlatform.LJIIJ.getClass();
        Context contextLIZIZ = MessagePlatform.LIZLLL().LIZIZ();
        this.LIZLLL = new C2257131DGa();
        this.LJ = MessagePlatform.LIZLLL().LJIIIIZZ();
        this.LJFF = MessagePlatform.LIZLLL().LJIIIZ();
        this.LJI = new C2256921DFf(i, contextLIZIZ);
        this.LJII = new PlatformIndependentMessageConfig$networkConfig$1(this);
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIZ = SetsKt__SetsKt.emptySet();
        this.LJIIJ = new C1DHK() { // from class: X.1DGY
            @Override // X.C1DHK
            public final void LIZIZ() {
            }

            @Override // X.C1DHK
            public final long LIZJ() {
                return 1200L;
            }

            @Override // X.C1DHK
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C1DHK
            public final OnMessageDuplicateListener LJ() {
                return null;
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
                return this.LIZ.LJIIIIZZ;
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return this.LIZ.LJIIIZ;
            }

            @Override // X.C1DHK
            public final List<OnInterceptListener> LJIIIZ() {
                return this.LIZ.LJIJJ;
            }

            @Override // X.C1DHK
            public final List<IInterceptor> getInterceptors() {
                return this.LIZ.LJIJI;
            }
        };
        this.LJIIJJI = new C1DHZ() { // from class: X.1DGW
            @Override // X.C1DHZ
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C1DHZ
            public final C1DHX LIZIZ() {
                return null;
            }

            @Override // X.C1DHZ
            public final long LIZJ() {
                return PageSessionHandleDelay.DEFAULT;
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
            public final String LJ() {
                String str2 = this.LIZ.LJIILL;
                if (str2 != null && str2.length() != 0) {
                    String str3 = this.LIZ.LJIILL;
                    str3.toString();
                    return str3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                MessagePlatform.LJIIJ.getClass();
                MessagePlatform.LIZLLL().LJFF();
                sb.append("webcast.amemv.com");
                sb.append("/webcast/im/gw/uplink/message/");
                return StringBuilderCache.release(sb);
            }
        };
        this.LJIIL = new C1DHU() { // from class: X.1DGZ
            @Override // X.C1DHU
            public final void LIZ(boolean z) {
            }

            @Override // X.C1DHU
            public final void onInit() {
            }

            @Override // X.C1DHU
            public final void onResume() {
            }

            @Override // X.C1DHU
            public final void onStart() {
            }

            @Override // X.C1DHU
            public final void onRelease() {
                C2257131DGa c2257131DGa = this.a.LIZLLL;
                if ((c2257131DGa instanceof C2257131DGa) && c2257131DGa != null) {
                    c2257131DGa.LIZ.shutdownNow();
                }
            }
        };
        map.putAll(extraParams);
    }
}
