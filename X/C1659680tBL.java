package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CompinedCleanModeAnimImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.FeedScrollWidgetOpt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.OriginCleanModeAnimImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659680tBL implements InterfaceC1659700tBN {
    public final ViewGroup LIZ;
    public final InterfaceC1659700tBN LIZIZ;

    @Override // X.InterfaceC1659700tBN
    public final void LIZ() {
        this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZIZ() {
        this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZLLL() {
        this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LJ() {
        this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZJ(C1659690tBM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LIZJ(listener);
    }

    public C1659680tBL(ViewGroup mRootView) {
        InterfaceC1659700tBN originCleanModeAnimImpl;
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.LIZ = mRootView;
        C1659650tBI c1659650tBI = FeedScrollWidgetOpt.LIZ;
        if (((Boolean) FeedScrollWidgetOpt.LJ.getValue()).booleanValue()) {
            originCleanModeAnimImpl = new CompinedCleanModeAnimImpl(mRootView);
        } else {
            originCleanModeAnimImpl = new OriginCleanModeAnimImpl(mRootView);
        }
        this.LIZIZ = originCleanModeAnimImpl;
    }
}
