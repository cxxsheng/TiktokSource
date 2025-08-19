package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.vesdk.VEEditor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0SHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC723030SHq {
    void J0(long j, long j2);

    void K0(long j, NLESeekFlag nLESeekFlag, float f, float f2);

    void LIZ(long j, INLEListenerSeek iNLEListenerSeek);

    void LIZIZ(NLETrackSlot nLETrackSlot, int i);

    void LIZJ(INLEPlayer iNLEPlayer, boolean z);

    void LIZLLL(long j, Boolean bool, Function0<Unit> function0);

    long LJ();

    void LJFF(boolean z);

    void LJI(long j, long j2, boolean z);

    String LJII();

    MutableLiveData LJIIIIZZ();

    void LJIIIZ(long j);

    void LJIIJ(int i);

    List<String> LJIIJJI();

    void LJIIL(NLETrackSlot nLETrackSlot);

    void LJIILIIL();

    void LJIILJJIL();

    long LJIILL();

    VEEditor LJIILLIIL(String str, String str2, C0SHT c0sht);

    void LJIIZILJ(Integer num);

    void destroy();

    boolean isPlaying();

    void pause();

    void play();

    void prepare();

    void seek(long j);

    void setActive(boolean z);
}
