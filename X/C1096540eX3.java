package X;

import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.ss.android.vesdk.VEEditor;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096540eX3 extends C1096370eWm implements INLEMediaSettings {
    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJJLJ(int i) {
        return -1;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJLJLLL(boolean z) {
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJJIIJZLJL() {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.LJIJJ = true;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.enableImageEditor(true);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJL(boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJIIL(boolean z) {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.LJIJ = z;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.setLoopPlay(z);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJIILIIL(int i) {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.LJIIZILJ = i;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor == null) {
            return 0;
        }
        return vEEditor.setPreviewFps(i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJIJJLI(int i) {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.LJIJI = i;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.setPageMode(i);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJJJJJ(boolean z) {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.LJIILL = z;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.setDleEnabledPreview(z);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final void LJLLLLLL(boolean z) {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.LJIILLIIL = z;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.setDleEnabled(z);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSettings
    public final int LJLLL(int i, long j) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }
}
