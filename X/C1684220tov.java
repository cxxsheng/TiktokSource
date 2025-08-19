package X;

import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0tov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684220tov implements InterfaceC1684230tow {
    public final QUIManager LIZ;
    public final InterfaceC1684230tow LIZIZ;

    @Override // X.InterfaceC1684230tow
    public final InterfaceC2316108vc LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1684230tow
    public final void LIZIZ(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ.LIZIZ(config);
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC1684120tol LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC2291708rg LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1684230tow
    public final void LJ() {
        this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC1684290tp2 LJFF() {
        return this.LIZIZ.LJFF();
    }

    @Override // X.InterfaceC1684230tow
    public final C0LZ8 LJI() {
        return this.LIZIZ.LJI();
    }

    @Override // X.InterfaceC1684230tow
    public final DClientConfig LJJIII() {
        return this.LIZIZ.LJJIII();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC1684010toa getCover() {
        return this.LIZIZ.getCover();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC2334408yZ getGesture() {
        return this.LIZIZ.getGesture();
    }

    @Override // X.InterfaceC1684230tow
    public final InterfaceC909370ZfA getLive() {
        return this.LIZIZ.getLive();
    }

    @Override // X.InterfaceC1684230tow
    public final C09DR getPlayer() {
        return this.LIZIZ.getPlayer();
    }

    @Override // X.InterfaceC1684230tow
    public final void release() throws JSONException {
        this.LIZ.unbind(DVideoContainerModule.class);
    }

    @Override // X.InterfaceC1684230tow
    public final void LJIILL(C0Y56 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.bind(DVideoContainerModule.class, model);
    }

    public C1684220tov(QUIManager manager, InterfaceC1684230tow client) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = manager;
        this.LIZIZ = client;
    }
}
