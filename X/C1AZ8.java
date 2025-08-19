package X;

import Y.AObjectS96S0200000_46;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZ8, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AZ8<T> {
    public final NextLiveData<List<T>> LIZ;
    public final NextLiveData<Integer> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Throwable LJ;

    public final void LIZLLL() {
        LIZJ(false);
        this.LIZIZ.setValue(3);
    }

    public final void LIZJ(boolean z) {
        this.LIZLLL = z;
        if (z) {
            this.LIZIZ.setValue(1);
        }
    }

    public C1AZ8(NextLiveData<List<T>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        this.LIZIZ = nextLiveData;
        nextLiveData.setValue(0);
    }

    public final void LIZIZ(Throwable th) {
        this.LJ = th;
        LIZJ(false);
        this.LIZIZ.setValue(2);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, C1AZ9<T> listListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        this.LIZIZ.observe(lifecycleOwner, new AObjectS96S0200000_46(listListener, this, 7));
    }
}
