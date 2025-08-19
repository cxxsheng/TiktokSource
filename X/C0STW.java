package X;

import android.graphics.Canvas;
import android.view.View;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.List;

/* renamed from: X.0STW, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0STW {
    public static final C0SU6 U1 = C0SU6.LIZ;

    void LIZ(int i);

    int LIZIZ();

    TrackStyle LIZLLL(TrackStyle trackStyle);

    void LJ(int i);

    List<Long> LJFF();

    int LJI();

    List<Long> LJII(HorizontallyState horizontallyState);

    void LJIIIIZZ(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6);

    void destroy();

    View getView();

    void setClipping(boolean z);

    void setDragging(boolean z);

    void setDrawDivider(boolean z);

    void setItemSelected(boolean z);

    void setSegment(NLETrackSlot nLETrackSlot);

    void setTimelineScale(float f);
}
