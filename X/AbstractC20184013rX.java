package X;

import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.VideoPlayUIListenerProxy;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui.SimpleVideoView;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20184013rX extends AbstractC20184113rY {
    public final InterfaceC20182913rM LJII;
    public C0YWY LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public IPlayerManager LJIIL;
    public long LJIILIIL;
    public final Lazy LJIILJJIL;

    public abstract C20184913rg LIZJ();

    public abstract String LJ();

    public abstract void LJII();

    public final InterfaceC20182813rL LJFF() {
        InterfaceC20182813rL interfaceC20182813rL;
        String shareId = LJ();
        if (this.LIZLLL != null) {
            Intrinsics.checkNotNullParameter(shareId, "shareId");
            Map<String, InterfaceC20182813rL> map = C0UX5.LIZ;
            if (!map.isEmpty() && (interfaceC20182813rL = (InterfaceC20182813rL) ((LinkedHashMap) map).get(shareId)) != null) {
                return interfaceC20182813rL;
            }
        }
        C20184913rg c20184913rgLIZJ = LIZJ();
        if (c20184913rgLIZJ == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        C0UX5.LIZ.put(shareId, c20184913rgLIZJ);
        return c20184913rgLIZJ;
    }

    public final void LIZLLL() {
        InterfaceC20182813rL interfaceC20182813rLLJFF = LJFF();
        if (this.LJIIL == null) {
            if (interfaceC20182813rLLJFF != null && interfaceC20182813rLLJFF.getPlayer() != null) {
                C105Y.LIZ(this, "getPlayer: take it from shareInfo");
                this.LJIIL = interfaceC20182813rLLJFF.getPlayer();
            } else {
                int i = C0YVD.LIZJ;
                C20073713Zk c20073713ZkLIZ = C0LOC.LIZ.LIZ();
                this.LJIIL = c20073713ZkLIZ;
                if (interfaceC20182813rLLJFF != null) {
                    interfaceC20182813rLLJFF.setPlayer(c20073713ZkLIZ);
                }
            }
        }
        if (interfaceC20182813rLLJFF != null && interfaceC20182813rLLJFF.getPlayer() == null) {
            interfaceC20182813rLLJFF.setPlayer(this.LJIIL);
        }
        C0YWY c0ywy = this.LJIIIIZZ;
        if (c0ywy != null && (true ^ Intrinsics.areEqual(c0ywy.LJI, this.LJIIL))) {
            c0ywy.LJIILJJIL(this.LJIIL);
        }
    }

    public final void LJI(InterfaceC20176413qJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        VideoPlayUIListenerProxy videoPlayUIListenerProxy = (VideoPlayUIListenerProxy) this.LJIILJJIL.getValue();
        videoPlayUIListenerProxy.getClass();
        videoPlayUIListenerProxy.LIZ().remove(listener);
    }

    public final void LJIIIIZZ(int i) {
        InterfaceC20182813rL interfaceC20182813rLLJFF = LJFF();
        if (interfaceC20182813rLLJFF != null) {
            interfaceC20182813rLLJFF.LIZJ(i);
        }
        ((PlayStatusHelper) this.LJIIIZ.getValue()).LIZ = i;
    }

    public AbstractC20184013rX(SimpleVideoView playCore) {
        Intrinsics.checkNotNullParameter(playCore, "playCore");
        this.LJII = playCore;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(1));
        this.LJIIJ = true;
        this.LJIILIIL = -1L;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 45));
    }

    public final void LIZIZ(InterfaceC20176413qJ... listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        for (InterfaceC20176413qJ listener2 : listener) {
            VideoPlayUIListenerProxy videoPlayUIListenerProxy = (VideoPlayUIListenerProxy) this.LJIILJJIL.getValue();
            videoPlayUIListenerProxy.getClass();
            Intrinsics.checkNotNullParameter(listener2, "listener");
            videoPlayUIListenerProxy.LIZ().add(listener2);
        }
    }
}
