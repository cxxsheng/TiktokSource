package X;

import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NSW<V> extends PositionalDataSource.LoadInitialCallback<V> {
    public final PositionalDataSource.LoadInitialCallback<V> LIZ;
    public final QLiveData<WindowLoadStatus> LIZIZ;

    public C0NSW(C1AJG callback, QLiveData loadStatus) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.LIZ = callback;
        this.LIZIZ = loadStatus;
    }

    @Override // androidx.paging.PositionalDataSource.LoadInitialCallback
    public final void LIZ(int i, List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LIZ(i, data);
        if (!data.isEmpty()) {
            this.LIZIZ.postValue(WindowLoadStatus.InitializeSuccess);
        } else {
            this.LIZIZ.postValue(WindowLoadStatus.InitializeEmpty);
        }
    }

    @Override // androidx.paging.PositionalDataSource.LoadInitialCallback
    public final void onResult(List<V> data, int i, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.onResult(data, i, i2);
        if (!data.isEmpty()) {
            this.LIZIZ.postValue(WindowLoadStatus.InitializeSuccess);
        } else {
            this.LIZIZ.postValue(WindowLoadStatus.InitializeEmpty);
        }
    }
}
