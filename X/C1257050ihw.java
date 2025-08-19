package X;

import com.ss.android.ugc.aweme.network.NetworkInitState;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ihw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257050ihw implements InterfaceC1257060ihx {
    public static final C1257050ihw LIZ = new C1257050ihw();
    public static NetworkInitState LIZIZ = NetworkInitState.NOT_INIT;
    public static final CopyOnWriteArrayList<InterfaceC1257060ihx> LIZJ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC1257060ihx
    public final void onInitStart() {
        LIZIZ = NetworkInitState.INIT_START;
        Iterator<InterfaceC1257060ihx> it = LIZJ.iterator();
        while (it.hasNext()) {
            it.next().onInitStart();
        }
    }

    @Override // X.InterfaceC1257060ihx
    public final void LIZ(C20213713wK config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LIZIZ = NetworkInitState.INIT_TTNET_END;
        Iterator<InterfaceC1257060ihx> it = LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(config);
        }
    }

    @Override // X.InterfaceC1257060ihx
    public final void LIZIZ(C20213713wK config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LIZIZ = NetworkInitState.INIT_SUCCESS;
        Iterator<InterfaceC1257060ihx> it = LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(config);
        }
    }

    @Override // X.InterfaceC1257060ihx
    public final void LIZJ(C20213713wK config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LIZIZ = NetworkInitState.INIT_TTNET_START;
        Iterator<InterfaceC1257060ihx> it = LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(config);
        }
    }

    @Override // X.InterfaceC1257060ihx
    public final void LIZLLL(Set<String> saveCookieHosts) {
        Intrinsics.checkNotNullParameter(saveCookieHosts, "saveCookieHosts");
        Iterator<InterfaceC1257060ihx> it = LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(saveCookieHosts);
        }
    }

    @Override // X.InterfaceC1257060ihx
    public final void LJ(String url, String setCookieLine) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(setCookieLine, "setCookieLine");
        Iterator<InterfaceC1257060ihx> it = LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LJ(url, setCookieLine);
        }
    }
}
