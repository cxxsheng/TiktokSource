package X;

import Y.AObjectS88S0200000_34;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742970vLg<T> {
    public final NextLiveData<List<T>> LIZ;
    public final NextLiveData<Integer> LIZIZ;
    public boolean LIZJ;
    public Throwable LIZLLL;

    public final void LIZJ() {
        this.LIZIZ.setValue(1);
    }

    public final void LIZLLL() {
        this.LIZIZ.setValue(3);
    }

    public final void LIZIZ(Throwable th) {
        this.LIZLLL = th;
        this.LIZIZ.setValue(2);
    }

    public C1742970vLg(NextLiveData<List<T>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        this.LIZIZ = nextLiveData;
        nextLiveData.setValue(0);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, InterfaceC1742980vLh<T> listListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        this.LIZIZ.observe(lifecycleOwner, new AObjectS88S0200000_34(listListener, this, 1));
    }
}
