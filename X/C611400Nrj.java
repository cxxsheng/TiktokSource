package X;

import android.graphics.Rect;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.window.shop.innerflow.holder.module.ECWindowInnerFlowVideoNotHangingItemModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Nrj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611400Nrj extends AbstractC608080NmN<C613000NuJ> implements InterfaceC611420Nrl {
    public final /* synthetic */ C611380Nrh b;

    @Override // X.InterfaceC611420Nrl
    public final void LIZLLL() {
        this.b.LIZLLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        this.b.LJJIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        return this.b.LJJJJIZL(visibleArea);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        this.b.LJJJLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        this.b.getClass();
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        this.b.LJJLIIIJILLIZJL();
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.b.LJLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        return this.b.LLF();
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.b.g0(c611450Nro);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        return this.b.isPlaying();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return this.b.s();
    }

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        this.b.stopPlay();
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        this.b.getClass();
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611380Nrh c611380Nrh = this.b;
        c611380Nrh.getClass();
        C611440Nrn.LIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611380Nrh c611380Nrh = this.b;
        c611380Nrh.getClass();
        C611440Nrn.LIZLLL(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611380Nrh c611380Nrh = this.b;
        c611380Nrh.getClass();
        C611440Nrn.LIZIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611380Nrh c611380Nrh = this.b;
        c611380Nrh.getClass();
        C611440Nrn.LIZJ(c611380Nrh);
    }

    @Override // X.AbstractC608080NmN
    public final void i2() throws JSONException {
        QUIManager qUIManager = this.a;
        if (qUIManager != null) {
            qUIManager.unbind(ECWindowInnerFlowVideoNotHangingItemModule.class);
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        C611380Nrh c611380Nrh = this.b;
        c611380Nrh.getClass();
        C611440Nrn.LJ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        C611380Nrh c611380Nrh = this.b;
        c611380Nrh.getClass();
        return C611440Nrn.LJFF(c611380Nrh);
    }

    @Override // X.AbstractC608080NmN
    public final void h2(AbstractC608220Nmb vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        QUIManager qUIManager = this.a;
        if (qUIManager != null) {
            qUIManager.bind(ECWindowInnerFlowVideoNotHangingItemModule.class, vo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C611400Nrj(QUIManager uiManager, C611380Nrh playProxy) {
        super(uiManager.rootView(), uiManager);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(playProxy, "playProxy");
        this.b = playProxy;
    }
}
