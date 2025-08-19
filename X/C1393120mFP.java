package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393120mFP {
    public final InterfaceC1393240mFb LIZ;
    public InterfaceC1393520mG3 LIZIZ;
    public InterfaceC1393770mGS LIZJ;
    public final C1394050mGu LIZLLL;
    public final C1393650mGG LJ;

    public final void LIZJ() {
        InterfaceC1393150mFS interfaceC1393150mFS = (InterfaceC1393150mFS) this.LJ.LIZ(InterfaceC1393150mFS.class);
        if (interfaceC1393150mFS != null) {
            interfaceC1393150mFS.LIZLLL();
        }
    }

    public final void LIZLLL(boolean z) {
        InterfaceC1393990mGo interfaceC1393990mGo = (InterfaceC1393990mGo) this.LJ.LIZ(InterfaceC1393990mGo.class);
        if (interfaceC1393990mGo != null) {
            interfaceC1393990mGo.LIZIZ(z);
        }
    }

    public final void LIZ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        C1394050mGu c1394050mGu = this.LIZLLL;
        if (c1394050mGu != null) {
            String selectedCategoryName = this.LIZ.LJJIJL();
            Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
            InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LJIIL(composerBeauty, selectedCategoryName);
            }
        }
    }

    public final int[] LIZIZ(String nodePath, String nodeKey) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        InterfaceC1393770mGS interfaceC1393770mGS = this.LIZJ;
        if (interfaceC1393770mGS != null) {
            return interfaceC1393770mGS.checkComposerNodeExclusion(nodePath, nodeKey);
        }
        return null;
    }

    public final void LJ(ComposerBeauty beautyBean, boolean z) {
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        InterfaceC1393990mGo interfaceC1393990mGo = (InterfaceC1393990mGo) this.LJ.LIZ(InterfaceC1393990mGo.class);
        if (interfaceC1393990mGo != null) {
            interfaceC1393990mGo.LIZ(beautyBean, z, true, false);
        }
    }

    public C1393120mFP(C1394050mGu c1394050mGu, C1393650mGG beautyViewApiManager, InterfaceC1393240mFb source, InterfaceC1393770mGS interfaceC1393770mGS, InterfaceC1393520mG3 interfaceC1393520mG3) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(beautyViewApiManager, "beautyViewApiManager");
        this.LIZ = source;
        this.LIZIZ = interfaceC1393520mG3;
        this.LIZJ = interfaceC1393770mGS;
        this.LIZLLL = c1394050mGu;
        this.LJ = beautyViewApiManager;
    }
}
