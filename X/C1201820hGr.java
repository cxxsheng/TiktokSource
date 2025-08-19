package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201820hGr extends C861450Xk4 {
    public final NextLiveData<Boolean> a = new NextLiveData<>();
    public final NextLiveData<Unit> b = new NextLiveData<>();
    public final NextLiveData<Unit> c = new NextLiveData<>();
    public final NextLiveData<VoiceInputEndEvent> d = new NextLiveData<>();
    public final NextLiveData<Unit> e = new NextLiveData<>();
    public final NextLiveData<Unit> f = new NextLiveData<>();
    public final NextLiveData<Unit> g = new NextLiveData<>();
    public final NextLiveData<InputMode> h = new NextLiveData<>(InputMode.MANUAL);

    public final void Yk1(InputMode inputMode, boolean z) {
        Intrinsics.checkNotNullParameter(inputMode, "inputMode");
        this.h.setValue(inputMode);
        if (z) {
            C1202130hHM.LIZIZ().storeInt("input_mode", inputMode.getValue());
        }
    }
}
