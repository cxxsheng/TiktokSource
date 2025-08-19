package X;

import androidx.paging.PageResult;
import androidx.paging.PositionalDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.1AJG, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AJG<T> extends PositionalDataSource.LoadInitialCallback<T> {
    public final C1AJD<T> LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    @Override // androidx.paging.PositionalDataSource.LoadInitialCallback
    public final void LIZ(int i, List list) {
        if (!this.LIZ.LIZ()) {
            if (i >= 0) {
                if (list.isEmpty() && i != 0) {
                    throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
                }
                if (!this.LIZIZ) {
                    this.LIZ.LIZIZ(new PageResult<>(list, i));
                    return;
                }
                throw new IllegalStateException("Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config");
            }
            throw new IllegalArgumentException("Position must be non-negative");
        }
    }

    @Override // androidx.paging.PositionalDataSource.LoadInitialCallback
    public final void onResult(List<T> list, int i, int i2) {
        if (!this.LIZ.LIZ()) {
            C1AJD.LIZJ(i, i2, list);
            if (list.size() + i != i2 && list.size() % this.LIZJ != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize ");
                sb.append(list.size());
                sb.append(", position ");
                sb.append(i);
                sb.append(", totalCount ");
                sb.append(i2);
                sb.append(", pageSize ");
                sb.append(this.LIZJ);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            if (this.LIZIZ) {
                this.LIZ.LIZIZ(new PageResult<>(list, i, (i2 - i) - list.size(), 0));
            } else {
                this.LIZ.LIZIZ(new PageResult<>(list, i));
            }
        }
    }

    public C1AJG(PositionalDataSource positionalDataSource, boolean z, int i, C1AJF<T> c1ajf) {
        this.LIZ = new C1AJD<>(positionalDataSource, 0, null, c1ajf);
        this.LIZIZ = z;
        this.LIZJ = i;
        if (i >= 1) {
        } else {
            throw new IllegalArgumentException("Page size must be non-negative");
        }
    }
}
