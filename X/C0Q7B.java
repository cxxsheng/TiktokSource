package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Q7B, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0Q7B {
    public static final /* synthetic */ int LIZ = 0;

    void LIZ(int i, LifecycleOwner lifecycleOwner, Observer observer);

    void LIZJ(IVoiceLiveTheme iVoiceLiveTheme, int i);

    int LJ();

    void LJFF(Observer<IVoiceLiveTheme> observer, int i);

    void LJII(int i);

    void LJIIIIZZ(long j, IVoiceLiveTheme iVoiceLiveTheme, int i);

    IVoiceLiveTheme LJIIIZ(int i);

    String[] LJIIJJI();

    void LJIILIIL(int i, LifecycleOwner lifecycleOwner, Observer observer);

    void LJIILJJIL(int i, Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit> function2);

    void LJIILL(int i);

    String[] LJIILLIIL();

    void LJIIZILJ(int i, Function2 function2);
}
