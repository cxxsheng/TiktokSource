package X;

import Y.AObjectS97S0200000_48;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DCH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DCH<T> {
    public final NextLiveData<List<T>> LIZ;
    public final NextLiveData<Integer> LIZIZ;
    public boolean LIZJ;
    public Throwable LIZLLL;

    public C1DCH(NextLiveData<List<T>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        this.LIZIZ = nextLiveData;
        nextLiveData.setValue(0);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, C1DCO<T> listListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        this.LIZIZ.observe(lifecycleOwner, new AObjectS97S0200000_48(this, listListener, 1));
    }
}
