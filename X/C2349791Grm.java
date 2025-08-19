package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Grm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349791Grm implements InterfaceC2200561Axf, InterfaceC2349811Gro {
    public final CopyOnWriteArrayList<InterfaceC2349811Gro> a = new CopyOnWriteArrayList<>();

    public final void LIZIZ() {
        this.a.clear();
    }

    @Override // X.InterfaceC2200561Axf
    public final void LJIIIZ(InterfaceC2349811Gro interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.a.remove(interceptor);
    }

    @Override // X.InterfaceC2200561Axf
    public final void LJIJI(InterfaceC2349811Gro interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.a.contains(interceptor)) {
            this.a.add(interceptor);
        }
    }

    @Override // X.InterfaceC2349811Gro
    public final InterfaceC2349761Grj LIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
        Iterator<InterfaceC2349811Gro> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                interfaceC2349761Grj = it.next().LIZ(interfaceC2349761Grj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.qu.AudioQueueOperationInterceptorDispatcher", "processPlaylist", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return interfaceC2349761Grj;
    }

    @Override // X.InterfaceC2349811Gro
    public final PlayMode LJIIIIZZ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        Iterator<InterfaceC2349811Gro> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                playMode = it.next().LJIIIIZZ(playMode);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.qu.AudioQueueOperationInterceptorDispatcher", "processPlayMode", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return playMode;
    }

    @Override // X.InterfaceC2349811Gro
    public final InterfaceC2200501AxZ LJIILL(InterfaceC2200501AxZ interfaceC2200501AxZ, C2200371AxM c2200371AxM) {
        Iterator<InterfaceC2349811Gro> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                interfaceC2200501AxZ = it.next().LJIILL(interfaceC2200501AxZ, c2200371AxM);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.qu.AudioQueueOperationInterceptorDispatcher", "processDataSource", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return interfaceC2200501AxZ;
    }
}
