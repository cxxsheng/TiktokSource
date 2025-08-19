package X;

import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NS4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NS4<V> extends PositionalDataSource.LoadRangeCallback<V> {
    public final PositionalDataSource.LoadRangeCallback<V> LIZ;
    public final QLiveData<WindowLoadStatus> LIZIZ;

    @Override // androidx.paging.PositionalDataSource.LoadRangeCallback
    public final void LIZ(List<V> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LIZ(data);
        if (!data.isEmpty()) {
            this.LIZIZ.postValue(WindowLoadStatus.LoadMoreSuccess);
        } else {
            this.LIZIZ.postValue(WindowLoadStatus.LoadMoreEnd);
        }
    }

    public C0NS4(C1AJI callback, QLiveData loadStatus) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.LIZ = callback;
        this.LIZIZ = loadStatus;
    }
}
