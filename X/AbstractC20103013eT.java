package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20103013eT implements InterfaceC20103613eZ, InterfaceC20104613ej {
    public InterfaceC20104713ek LIZ;
    public InterfaceC20104813el LIZIZ;
    public ISimPlayer LIZJ;
    public Stack<String> LIZLLL = new Stack<>();

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ IPlayListener LIZJ() {
        return null;
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void LIZLLL(InterfaceC20091213cZ interfaceC20091213cZ) {
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void LJ(InterfaceC20091213cZ interfaceC20091213cZ) {
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void LJFF(List list) {
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void LJI(String str, List list) {
    }

    public /* synthetic */ void LJII(OnUIPlayListenerImpl onUIPlayListenerImpl) {
    }

    public InterfaceC20099413dt LJIIJ() {
        return null;
    }

    public abstract boolean LJIIL();

    public void onReceiveEvent(InterfaceC19899312mi interfaceC19899312mi) {
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void pause() {
    }

    @Override // X.InterfaceC20103613eZ
    public /* synthetic */ void resume() {
    }

    @Override // X.InterfaceC20103613eZ
    public final /* synthetic */ void stop() {
    }

    public final String LJIIIZ() {
        try {
            return this.LIZLLL.peek();
        } catch (EmptyStackException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.rul2.BaseStrategy", "getCurrentPageInstanceID", "java/util/EmptyStackException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC20103613eZ
    public void release() {
        C20103913ec c20103913ec = (C20103913ec) this.LIZIZ;
        if (((CopyOnWriteArrayList) c20103913ec.LIZ).contains(this)) {
            ((CopyOnWriteArrayList) c20103913ec.LIZ).remove(this);
        }
    }

    public void LJIIIIZZ(ISimPlayer iSimPlayer) {
        this.LIZJ = iSimPlayer;
    }

    public final void LJIIJJI(InterfaceC19899312mi interfaceC19899312mi) {
        Iterator it = ((CopyOnWriteArrayList) ((C20103913ec) this.LIZIZ).LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20104613ej interfaceC20104613ej = (InterfaceC20104613ej) it.next();
            if (!interfaceC20104613ej.equals(this)) {
                interfaceC20104613ej.onReceiveEvent(interfaceC19899312mi);
            }
        }
    }
}
