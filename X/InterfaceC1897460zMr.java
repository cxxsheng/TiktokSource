package X;

import android.view.SurfaceView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import java.util.List;

/* renamed from: X.0zMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1897460zMr {
    void LIZ(SurfaceView surfaceView);

    long LIZIZ();

    void LIZJ(InterfaceC1115300f1J interfaceC1115300f1J);

    long LIZLLL();

    void LJ(InterfaceC1115300f1J interfaceC1115300f1J);

    MutableLiveData LJFF();

    NLEMediaSessionPublic LJI();

    void LJII(int i, long j);

    List<NLETrackSlot> LJIIIIZZ();

    int getVideoHeight();

    int getVideoWidth();

    boolean isPlaying();

    void pause();

    void play(boolean z);
}
