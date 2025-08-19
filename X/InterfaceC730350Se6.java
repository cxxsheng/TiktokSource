package X;

import android.view.MotionEvent;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;

/* renamed from: X.0Se6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC730350Se6 {
    boolean LJIIJJI(NLETrack nLETrack, NLETrackSlot nLETrackSlot, MotionEvent motionEvent);

    boolean LJIIL(NLETrack nLETrack, NLETrackSlot nLETrackSlot, float f);

    boolean LJIILLIIL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5);

    boolean LJIJI(NLETrack nLETrack, NLETrackSlot nLETrackSlot, MotionEvent motionEvent);

    boolean LJIJJ(NLETrack nLETrack, NLETrackSlot nLETrackSlot, int i);

    boolean LJJI(NLETrack nLETrack, NLETrackSlot nLETrackSlot, int i, float f, float f2, float f3, float f4);

    boolean onInterceptTouchEvent(MotionEvent motionEvent);
}
