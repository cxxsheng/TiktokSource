package X;

import android.graphics.Canvas;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import kotlin.Pair;

/* renamed from: X.0STa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC725990STa {
    void LIZ(NLETrackSlot nLETrackSlot);

    void LIZIZ(NLETrackSlot nLETrackSlot, long j, long j2, long j3, boolean z, HorizontallyState horizontallyState);

    int LIZJ(int i);

    void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot nLETrackSlot, boolean z);

    boolean LJ();

    int LJFF();

    boolean LJI();

    void LJII();

    C0STW LJIIIIZZ(TrackGroup trackGroup, NLETrackSlot nLETrackSlot, int i);

    void LJIIIZ(boolean z, Pair pair);

    long LJIIJ();

    void LJIIJJI(Canvas canvas);

    void LJIIL();

    int LJIILIIL();

    int getItemHeight();

    void onScrollChanged();
}
