package X;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateRotateMode;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateXTypeEnum;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateYTypeEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Se0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC730290Se0 implements InterfaceC730200Sdr {
    public FragmentActivity LIZ;
    public Fragment LIZIZ;
    public FrameLayout LIZJ;
    public PreviewPanelViewModel LIZLLL;
    public boolean LJ;
    public InterfaceC730320Se3 LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // X.InterfaceC730360Se7
    public float LJJIFFI() {
        return 2.0f;
    }

    @Override // X.InterfaceC730360Se7
    public CoordinateRotateMode LJIIJ() {
        return CoordinateRotateMode.ANTICLOCKWISE;
    }

    @Override // X.InterfaceC730360Se7
    public CoordinateYTypeEnum LJIILIIL() {
        return CoordinateYTypeEnum.DOWN;
    }

    @Override // X.InterfaceC730360Se7
    public final CoordinateXTypeEnum LJIJJLI() {
        return CoordinateXTypeEnum.RIGHT;
    }

    @Override // X.InterfaceC730200Sdr
    public final void LIZJ() {
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null) {
            interfaceC730320Se3.LIZJ();
        }
    }

    @Override // X.InterfaceC730200Sdr
    public final void LJIJ() {
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null) {
            interfaceC730320Se3.LJJII(this);
        }
        this.LJ = false;
        this.LJII = false;
    }

    @Override // X.InterfaceC730200Sdr
    public final void LJIIIZ() {
        FragmentActivity fragmentActivity = this.LIZ;
        FrameLayout frameLayout = this.LIZJ;
        if (fragmentActivity != null && frameLayout != null) {
            this.LJII = false;
            this.LJ = true;
            InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
            if (interfaceC730320Se3 != null) {
                interfaceC730320Se3.LJ(this.LIZIZ, fragmentActivity, frameLayout, this, this.LIZLLL);
                return;
            }
            return;
        }
        this.LJII = true;
    }

    @Override // X.InterfaceC730200Sdr
    public final void LIZLLL(long j) {
        InterfaceC730320Se3 interfaceC730320Se3;
        if (this.LJ && (interfaceC730320Se3 = this.LJFF) != null) {
            interfaceC730320Se3.LIZLLL(j);
        }
    }

    @Override // X.InterfaceC730200Sdr
    public final void LIZ(Canvas canvas) {
        InterfaceC730320Se3 interfaceC730320Se3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJ && (interfaceC730320Se3 = this.LJFF) != null) {
            interfaceC730320Se3.LIZ(canvas);
        }
    }

    @Override // X.InterfaceC730200Sdr
    public void LIZIZ(NLEModel nleModel) {
        InterfaceC730320Se3 interfaceC730320Se3;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (this.LJ && (interfaceC730320Se3 = this.LJFF) != null) {
            interfaceC730320Se3.LIZIZ(nleModel);
        }
    }

    @Override // X.InterfaceC730350Se6
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null && this.LJ) {
            return interfaceC730320Se3.onInterceptTouchEvent(event);
        }
        return true;
    }

    @Override // X.InterfaceC730350Se6
    public boolean LJIIJJI(NLETrack track, NLETrackSlot slot, MotionEvent e) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null && this.LJ) {
            return interfaceC730320Se3.LJIIJJI(track, slot, e);
        }
        return false;
    }

    @Override // X.InterfaceC730350Se6
    public boolean LJIJI(NLETrack track, NLETrackSlot slot, MotionEvent e) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null && this.LJ) {
            return interfaceC730320Se3.LJIJI(track, slot, e);
        }
        return false;
    }

    public boolean LJIJJ(NLETrack track, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null && this.LJ) {
            return interfaceC730320Se3.LJIJJ(track, slot, i);
        }
        return false;
    }

    @Override // X.InterfaceC730200Sdr
    public void LJJ(NLETrack track, NLETrackSlot slot, int i) {
        C730210Sds c730210SdsDl1;
        InterfaceC730320Se3 interfaceC730320Se3;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        PreviewPanelViewModel previewPanelViewModel = this.LIZLLL;
        if (previewPanelViewModel != null && (c730210SdsDl1 = previewPanelViewModel.dl1(this, this.LIZJ, slot)) != null && (interfaceC730320Se3 = this.LJFF) != null) {
            interfaceC730320Se3.LJIL(track, slot, c730210SdsDl1, i);
        }
    }

    @Override // X.InterfaceC730350Se6
    public boolean LJIIL(NLETrack track, NLETrackSlot slot, float f) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null && this.LJ) {
            if (!this.LJI) {
                slot.LJIIJ();
                this.LJI = true;
            }
            boolean zLJIIL = interfaceC730320Se3.LJIIL(track, slot, f);
            if (zLJIIL) {
                slot.LJIIJ();
            }
            return zLJIIL;
        }
        return false;
    }

    @Override // X.InterfaceC730200Sdr
    public void LJIILJJIL(Fragment fragment, FragmentActivity activity, CommonGestureLayout viewParent, PreviewPanelViewModel previewPanelViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        this.LIZIZ = fragment;
        this.LIZ = activity;
        this.LIZJ = viewParent;
        if (previewPanelViewModel == null) {
            if (fragment != null) {
                previewPanelViewModel = (PreviewPanelViewModel) ViewModelProviders.of(fragment).get(PreviewPanelViewModel.class);
            } else {
                previewPanelViewModel = (PreviewPanelViewModel) ViewModelProviders.of(activity).get(PreviewPanelViewModel.class);
            }
        }
        this.LIZLLL = previewPanelViewModel;
        if (this.LJII) {
            LJIIIZ();
        }
    }

    @Override // X.InterfaceC730350Se6
    public final boolean LJIILLIIL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LJI = false;
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 == null || !this.LJ) {
            return false;
        }
        return interfaceC730320Se3.LJIILLIIL(z, z2, z3, z4, z5);
    }

    public boolean LJJI(NLETrack track, NLETrackSlot slot, int i, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        InterfaceC730320Se3 interfaceC730320Se3 = this.LJFF;
        if (interfaceC730320Se3 != null && this.LJ) {
            return interfaceC730320Se3.LJJI(track, slot, i, f, f2, f3, f4);
        }
        return false;
    }
}
