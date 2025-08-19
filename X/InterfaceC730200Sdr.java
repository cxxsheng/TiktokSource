package X;

import android.graphics.Canvas;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import kotlin.Pair;

/* renamed from: X.0Sdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC730200Sdr extends InterfaceC730360Se7, InterfaceC730350Se6 {
    void LIZ(Canvas canvas);

    void LIZIZ(NLEModel nLEModel);

    void LIZJ();

    void LIZLLL(long j);

    Pair<Float, Float> LJII(NLETrackSlot nLETrackSlot);

    boolean LJIIIIZZ(NLETrack nLETrack, NLETrackSlot nLETrackSlot);

    void LJIIIZ();

    void LJIILJJIL(Fragment fragment, FragmentActivity fragmentActivity, CommonGestureLayout commonGestureLayout, PreviewPanelViewModel previewPanelViewModel);

    void LJIJ();

    void LJJ(NLETrack nLETrack, NLETrackSlot nLETrackSlot, int i);
}
