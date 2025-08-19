package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierType;
import java.util.List;

/* renamed from: X.0QQ5, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0QQ5<T> {
    void LIZ(BarrierType barrierType);

    boolean LIZIZ(int i, TarotProcessorScene tarotProcessorScene);

    void LIZJ(InterfaceC1880400yvL<T> interfaceC1880400yvL);

    boolean LIZLLL();

    boolean LJ(List<? extends TarotProcessorScene> list);

    void LJFF(LifecycleOwner lifecycleOwner, InterfaceC1880400yvL<T> interfaceC1880400yvL);

    void close();

    Throwable getFailureCause();

    float getProgress();

    T getResult();

    int getStatus();

    boolean hasResult();
}
