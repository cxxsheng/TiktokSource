package X;

import androidx.paging.PageKeyedDataSource;
import androidx.paging.PageResult;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.1AJB, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AJB<Key, Value> extends AbstractC620810OGm<Key, Value> {
    public final C1AJD<Value> LIZ;
    public final PageKeyedDataSource<Key, Value> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC620810OGm
    public final void LIZ(Object obj, List list) {
        if (!this.LIZ.LIZ()) {
            if (this.LIZ.LIZ == 1) {
                this.LIZIZ.LJIIZILJ(obj);
            } else {
                PageKeyedDataSource<Key, Value> pageKeyedDataSource = this.LIZIZ;
                synchronized (pageKeyedDataSource.LIZJ) {
                    pageKeyedDataSource.LJ = obj;
                }
            }
            this.LIZ.LIZIZ(new PageResult<>(list, 0, 0, 0));
        }
    }

    public C1AJB(PageKeyedDataSource pageKeyedDataSource, int i, Executor executor, C1AJM c1ajm) {
        this.LIZ = new C1AJD<>(pageKeyedDataSource, i, executor, c1ajm);
        this.LIZIZ = pageKeyedDataSource;
    }
}
