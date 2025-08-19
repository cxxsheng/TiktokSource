package androidx.paging;

import X.C1AJ9;
import X.C1AJV;
import X.C1AJW;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.ComputableLiveData;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import java.util.concurrent.Executor;

/* loaded from: classes42.dex */
public final class LivePagedListBuilder<Key, Value> {
    public Key LIZ;
    public final C1AJW LIZIZ;
    public final C1AJ9<Key, Value> LIZJ;
    public C1AJV LIZLLL;
    public final Executor LJ = ArchTaskExecutor.getIOThreadExecutor();

    public final LiveData<PagedList<Value>> LIZ() {
        final Key key = this.LIZ;
        final C1AJW c1ajw = this.LIZIZ;
        final C1AJV c1ajv = this.LIZLLL;
        final C1AJ9<Key, Value> c1aj9 = this.LIZJ;
        final Executor mainThreadExecutor = ArchTaskExecutor.getMainThreadExecutor();
        final Executor executor = this.LJ;
        return (LiveData<PagedList<Value>>) new ComputableLiveData<PagedList<Object>>(executor) { // from class: X.1AJJ
            public PagedList<Object> LIZ;
            public C1AJ8<Object, Object> LIZIZ;
            public final C1AJK LIZJ = new InterfaceC2180871AGs() { // from class: X.1AJK
                @Override // X.InterfaceC2180871AGs
                public final void z2() {
                    invalidate();
                }
            };

            @Override // androidx.lifecycle.ComputableLiveData
            public final PagedList<Object> compute() {
                PagedList<Object> pagedListBuild;
                Object objLJIIIIZZ = key;
                PagedList<Object> pagedList = this.LIZ;
                if (pagedList != null) {
                    objLJIIIIZZ = pagedList.LJIIIIZZ();
                }
                do {
                    C1AJ8<Object, Object> c1aj8 = this.LIZIZ;
                    if (c1aj8 != null) {
                        c1aj8.LJIIIIZZ(this.LIZJ);
                    }
                    C1AJ8<Object, Object> c1aj8LIZ = c1aj9.LIZ();
                    this.LIZIZ = c1aj8LIZ;
                    c1aj8LIZ.LJ(this.LIZJ);
                    PagedList.Builder builder = new PagedList.Builder(this.LIZIZ, c1ajw);
                    builder.setNotifyExecutor(mainThreadExecutor);
                    builder.setFetchExecutor(executor);
                    builder.setBoundaryCallback(c1ajv);
                    builder.setInitialKey(objLJIIIIZZ);
                    pagedListBuild = builder.build();
                    this.LIZ = pagedListBuild;
                } while (pagedListBuild.LJIIJ());
                return this.LIZ;
            }
        }.getLiveData();
    }

    public LivePagedListBuilder<Key, Value> setInitialLoadKey(Key key) {
        this.LIZ = key;
        return this;
    }

    public LivePagedListBuilder(C1AJ9<Key, Value> c1aj9, C1AJW c1ajw) {
        if (c1ajw != null) {
            if (c1aj9 != null) {
                this.LIZJ = c1aj9;
                this.LIZIZ = c1ajw;
                return;
            }
            throw new IllegalArgumentException("DataSource.Factory must be provided");
        }
        throw new IllegalArgumentException("PagedList.Config must be provided");
    }
}
