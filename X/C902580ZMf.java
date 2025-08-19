package X;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902580ZMf {
    public final DataCenter LIZ;
    public final ArrayList<InterfaceC902620ZMj> LIZIZ;
    public IVSPlayerService LIZJ;
    public RoomContext LIZLLL;
    public Disposable LJ;
    public final C902600ZMh LJFF;
    public final long LJI;
    public boolean LJII;

    public final long LIZIZ() {
        return C902570ZMe.LIZIZ(this.LIZ) / 1000;
    }

    public final boolean LIZ() {
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService == null || (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(this.LIZ)) == null || (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(this.LIZ)) == null || (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) == null || !interfaceC1162204ZtQl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZMh] */
    public C902580ZMf(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new ArrayList<>();
        this.LJFF = new InterfaceC1716506h6() { // from class: X.0ZMh
            public long LIZ = -1;

            @Override // X.InterfaceC1716506h6
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1716506h6
            public final void LLIILZL() {
            }

            @Override // X.InterfaceC1716506h6
            public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
            }

            @Override // X.InterfaceC1716506h6
            public final void X() {
            }

            @Override // X.InterfaceC1716506h6
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC1716506h6
            public final void U() {
                C902580ZMf c902580ZMf = this.LIZIZ;
                Iterator<InterfaceC902620ZMj> it = c902580ZMf.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJFF(c902580ZMf.LIZIZ());
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void W() {
                C902580ZMf c902580ZMf = this.LIZIZ;
                Iterator<InterfaceC902620ZMj> it = c902580ZMf.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJI(c902580ZMf.LIZIZ());
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void LJJIJL() {
                C902580ZMf c902580ZMf = this.LIZIZ;
                if (c902580ZMf.LIZLLL != null && c902580ZMf.LIZ()) {
                    C902580ZMf c902580ZMf2 = this.LIZIZ;
                    Iterator<InterfaceC902620ZMj> it = c902580ZMf2.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(c902580ZMf2.LIZIZ());
                    }
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void S() {
                C902580ZMf c902580ZMf = this.LIZIZ;
                if (c902580ZMf.LIZLLL != null && c902580ZMf.LIZ()) {
                    C902580ZMf c902580ZMf2 = this.LIZIZ;
                    Iterator<InterfaceC902620ZMj> it = c902580ZMf2.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LJ(c902580ZMf2.LIZIZ());
                    }
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void onPlayPause() {
                C902580ZMf c902580ZMf = this.LIZIZ;
                if (c902580ZMf.LIZLLL != null && c902580ZMf.LIZ()) {
                    C902580ZMf c902580ZMf2 = this.LIZIZ;
                    Iterator<InterfaceC902620ZMj> it = c902580ZMf2.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(c902580ZMf2.LIZIZ());
                    }
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void onSeekStart() {
                C902580ZMf c902580ZMf = this.LIZIZ;
                if (c902580ZMf.LIZLLL != null && c902580ZMf.LIZ()) {
                    C902580ZMf c902580ZMf2 = this.LIZIZ;
                    Iterator<InterfaceC902620ZMj> it = c902580ZMf2.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZLLL(c902580ZMf2.LIZIZ());
                    }
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void Y(boolean z) {
                if (z) {
                    return;
                }
                C902580ZMf c902580ZMf = this.LIZIZ;
                if (c902580ZMf.LIZLLL == null) {
                    return;
                }
                long jLIZIZ = c902580ZMf.LIZIZ();
                if (this.LIZ != jLIZIZ && this.LIZIZ.LIZ()) {
                    C902580ZMf c902580ZMf2 = this.LIZIZ;
                    Iterator<InterfaceC902620ZMj> it = c902580ZMf2.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ(c902580ZMf2.LIZIZ());
                    }
                }
                this.LIZ = jLIZIZ;
            }

            @Override // X.InterfaceC1716506h6
            public final void T(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
                C1664706Xa.LIZ(episodeHighLight, pair);
            }

            @Override // X.InterfaceC1716506h6
            public final void V(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
                C1664706Xa.LIZIZ(episodeHighLight, pair);
            }
        };
        this.LJI = C902560ZMd.LIZ.getValue().intValue() * 1000;
    }
}
