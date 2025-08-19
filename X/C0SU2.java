package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.RefreshLevel;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SU2, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SU2 extends C730300Se1 {
    public NLEEditorContext LJIIIIZZ;
    public boolean LJIIIZ = true;
    public final C1IQG LJIIJ = new C1IQG(new C1IQI(((C470960ISd) ThemeStore.LIZLLL.getValue()).LIZIZ.LIZ, RefreshLevel.PREVIEW_PANEL_AND_VE_SEQUENCE, 10223));

    @Override // X.AbstractC730290Se0, X.InterfaceC730350Se6
    public final boolean LJIJJ(NLETrack track, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (!this.LJIIIZ) {
            return true;
        }
        boolean zLJIJJ = super.LJIJJ(track, slot, i);
        int i2 = -((int) slot.LJIIIZ());
        NLEEditorContext nLEEditorContext = this.LJIIIIZZ;
        if (nLEEditorContext != null) {
            C722920SHf.LJIJI(nLEEditorContext, "update_rotate_degree", new C723920SLb(true, String.valueOf(i2)));
        }
        NLEEditorContext nLEEditorContext2 = this.LJIIIIZZ;
        if (nLEEditorContext2 != null) {
            C722920SHf.LJIJI(nLEEditorContext2, "current_rotate_degree", Integer.valueOf(i2));
        }
        return zLJIJJ;
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730200Sdr
    public final void LJIILJJIL(Fragment fragment, FragmentActivity activity, CommonGestureLayout viewParent, PreviewPanelViewModel previewPanelViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        super.LJIILJJIL(fragment, activity, viewParent, previewPanelViewModel);
        this.LJIIIIZZ = C721290SAy.LIZ(activity);
        C1IQG materialEditor = this.LJIIJ;
        Intrinsics.checkNotNullParameter(materialEditor, "materialEditor");
        this.LJFF = materialEditor;
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730350Se6
    public final boolean LJJI(NLETrack track, NLETrackSlot slot, int i, float f, float f2, float f3, float f4) {
        boolean z;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (slot.LJIIL() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && slot.LJIILIIL() == 0.0f) {
            NLEEditorContext nLEEditorContext = this.LJIIIIZZ;
            if (nLEEditorContext != null) {
                C722920SHf.LJIJI(nLEEditorContext, "has_trans", Boolean.FALSE);
            }
        } else {
            NLEEditorContext nLEEditorContext2 = this.LJIIIIZZ;
            if (nLEEditorContext2 != null) {
                C722920SHf.LJIJI(nLEEditorContext2, "has_trans", Boolean.TRUE);
            }
        }
        return super.LJJI(track, slot, i, f, f2, f3, f4);
    }
}
