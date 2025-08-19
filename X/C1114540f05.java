package X;

import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaSettingsController;
import com.bytedance.ies.nle.editor_jni.NLEResFillMode;
import com.bytedance.ies.nle.editor_jni.NLEResizeAlgorithm;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114540f05 extends C1097570eYi implements INLEMediaSettings {
    public final int LLF() {
        NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
        if (nLEMediaSettingsControllerLL == null) {
            return -1;
        }
        return nLEMediaSettingsControllerLL.LJII();
    }

    public final void LJZL() {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJ();
            }
        }
    }

    public final NLEMediaSettingsController LL() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEMediaSettingsController) nLEMediaSessionWrapper.LJIILJJIL.getValue();
        }
        return null;
    }

    public final void LLFF() {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJIIIIZZ();
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJJIIJZLJL() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
                if (nLEMediaSettingsControllerLL != null) {
                    nLEMediaSettingsControllerLL.LIZLLL();
                }
            }
            return;
        }
        NLEMediaSettingsController nLEMediaSettingsControllerLL2 = LL();
        if (nLEMediaSettingsControllerLL2 != null) {
            nLEMediaSettingsControllerLL2.LIZLLL();
        }
    }

    public final void LJZI() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
                if (nLEMediaSettingsControllerLL != null) {
                    nLEMediaSettingsControllerLL.LIZJ();
                }
            }
            return;
        }
        NLEMediaSettingsController nLEMediaSettingsControllerLL2 = LL();
        if (nLEMediaSettingsControllerLL2 != null) {
            nLEMediaSettingsControllerLL2.LIZJ();
        }
    }

    public final void LLFII() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
                if (nLEMediaSettingsControllerLL != null) {
                    nLEMediaSettingsControllerLL.LJIILIIL();
                }
            }
            return;
        }
        NLEMediaSettingsController nLEMediaSettingsControllerLL2 = LL();
        if (nLEMediaSettingsControllerLL2 != null) {
            nLEMediaSettingsControllerLL2.LJIILIIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114540f05(NLEMediaSessionWrapper session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJIJJLI(int i) {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJIILLIIL(i);
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJJJJJ(boolean z) {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJIIJJI(z);
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJL(boolean z) {
        int iLJFF;
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                iLJFF = nLEMediaSettingsControllerLL.LJFF(z);
            } else {
                iLJFF = -1;
            }
        }
        return iLJFF;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJLJLLL(boolean z) {
        int iLIZIZ;
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                iLIZIZ = nLEMediaSettingsControllerLL.LIZIZ(z);
            } else {
                iLIZIZ = -1;
            }
        }
        return iLIZIZ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJLLLLLL(boolean z) {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJIIJ(z);
            }
        }
    }

    public final void LLD(boolean z) {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJI(z);
            }
        }
    }

    public final void LLFFF(int i) {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJIIIZ(i);
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJIIL(boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
                if (nLEMediaSettingsControllerLL != null) {
                    nLEMediaSettingsControllerLL.LJIILL(z);
                }
            }
            return;
        }
        NLEMediaSettingsController nLEMediaSettingsControllerLL2 = LL();
        if (nLEMediaSettingsControllerLL2 != null) {
            nLEMediaSettingsControllerLL2.LJIILL(z);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJIILIIL(int i) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        int iLJIJ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
                if (nLEMediaSettingsControllerLL != null) {
                    iLJIJ = nLEMediaSettingsControllerLL.LJIJ(i);
                }
            }
            return iLJIJ;
        }
        NLEMediaSettingsController nLEMediaSettingsControllerLL2 = LL();
        if (nLEMediaSettingsControllerLL2 == null) {
            return -1;
        }
        return nLEMediaSettingsControllerLL2.LJIJ(i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJJLJ(int i) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        int iLJIIZILJ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
                if (nLEMediaSettingsControllerLL != null) {
                    iLJIIZILJ = nLEMediaSettingsControllerLL.LJIIZILJ(i);
                }
            }
            return iLJIIZILJ;
        }
        NLEMediaSettingsController nLEMediaSettingsControllerLL2 = LL();
        if (nLEMediaSettingsControllerLL2 == null) {
            return -1;
        }
        return nLEMediaSettingsControllerLL2.LJIIZILJ(i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJLLL(int i, long j) {
        int iLJIIL;
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                iLJIIL = nLEMediaSettingsControllerLL.LJIIL(i, j);
            } else {
                iLJIIL = -1;
            }
        }
        return iLJIIL;
    }

    public final void LLFZ(int i, int i2, NLEResFillMode nLEResFillMode, NLEResizeAlgorithm nLEResizeAlgorithm) {
        synchronized (this.LIZ) {
            NLEMediaSettingsController nLEMediaSettingsControllerLL = LL();
            if (nLEMediaSettingsControllerLL != null) {
                nLEMediaSettingsControllerLL.LJIILJJIL(i, i2, nLEResFillMode, nLEResizeAlgorithm);
            }
        }
    }
}
