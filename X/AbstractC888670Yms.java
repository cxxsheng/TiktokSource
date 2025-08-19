package X;

import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0Yms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC888670Yms extends C0G80<C898510Z6o> {
    public int a = 1;
    public boolean b;
    public C898510Z6o c;

    public abstract void loadMoreList(Object... objArr);

    public abstract void refreshList(Object... objArr);

    public C898510Z6o LJIIJJI() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<FeedStructModel> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return Collections.emptyList();
        }
        return ((FeedModel) t2).getFlatList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedModel) t2).hasMore()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isDataEmpty() {
        T t2 = this.mData;
        if (t2 != 0 && !((FeedModel) t2).getFlatList().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        if (isDataEmpty()) {
            this.a = 1;
        } else {
            this.a = ((Integer) objArr[0]).intValue();
        }
        int i = this.a;
        if (i != 1) {
            if (i == 4) {
                loadMoreList(objArr);
            }
            return true;
        }
        refreshList(objArr);
        return true;
    }
}
