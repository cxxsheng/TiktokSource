package X;

import androidx.paging.PageKeyedDataSource;
import androidx.paging.PageResult;
import java.util.List;

/* renamed from: X.1AJA, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AJA<Key, Value> extends PageKeyedDataSource.LoadInitialCallback<Key, Value> {
    public final C1AJD<Value> LIZ;
    public final PageKeyedDataSource<Key, Value> LIZIZ;
    public final boolean LIZJ;

    public C1AJA(PageKeyedDataSource pageKeyedDataSource, boolean z, C1AJM c1ajm) {
        this.LIZ = new C1AJD<>(pageKeyedDataSource, 0, null, c1ajm);
        this.LIZIZ = pageKeyedDataSource;
        this.LIZJ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.paging.PageKeyedDataSource.LoadInitialCallback
    public final void LIZ(Object obj, Object obj2, List list) {
        if (!this.LIZ.LIZ()) {
            PageKeyedDataSource<Key, Value> pageKeyedDataSource = this.LIZIZ;
            synchronized (pageKeyedDataSource.LIZJ) {
                pageKeyedDataSource.LJ = obj;
                pageKeyedDataSource.LIZLLL = obj2;
            }
            this.LIZ.LIZIZ(new PageResult<>(list, 0, 0, 0));
        }
    }

    @Override // androidx.paging.PageKeyedDataSource.LoadInitialCallback
    public final void onResult(List<Value> list, int i, int i2, Key key, Key key2) {
        if (!this.LIZ.LIZ()) {
            C1AJD.LIZJ(i, i2, list);
            PageKeyedDataSource<Key, Value> pageKeyedDataSource = this.LIZIZ;
            synchronized (pageKeyedDataSource.LIZJ) {
                pageKeyedDataSource.LJ = key;
                pageKeyedDataSource.LIZLLL = key2;
            }
            int size = (i2 - i) - list.size();
            if (this.LIZJ) {
                this.LIZ.LIZIZ(new PageResult<>(list, i, size, 0));
            } else {
                this.LIZ.LIZIZ(new PageResult<>(list, i));
            }
        }
    }
}
