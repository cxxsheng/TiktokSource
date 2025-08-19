package X;

import android.hardware.HardwareBuffer;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.Pair;

/* renamed from: X.0ZXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC905580ZXt {
    void LIZ();

    void LIZIZ(Pair<Integer, Integer> pair);

    void LIZJ(HardwareBuffer hardwareBuffer, int[] iArr, int i);

    void LJ();

    void LJFF();

    void LJII();

    void LJIIJ(IRenderView iRenderView);

    void onFirstFrame();

    String onMuteIssueWarning();

    void onPlaying();

    void onPrepare();

    void onRelease();

    void onSei(String str);

    void onStallEvent(int i);

    void onStop();
}
