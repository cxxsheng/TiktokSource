package androidx.recyclerview.widget;

import X.C09JX;
import X.ExecutorC1984307jC;
import X.RunnableC851680XMl;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes14.dex */
public class AsyncListDiffer<T> {
    public static final ExecutorC1984307jC LJI = new Executor() { // from class: X.07jC
        public final TransmitHandler a;

        {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AsyncListDiffer$MainThreadExecutor_<init>_mHandler");
            this.a = transmitHandler;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.a.post(runnable);
        }
    };
    public final ListUpdateCallback LIZ;
    public final AsyncDifferConfig<T> LIZIZ;
    public final Executor LIZJ;
    public final List<C09JX<T>> LIZLLL;
    public List<T> LJ;
    public int LJFF;
    public List<T> mReadOnlyList;

    public List<T> getCurrentList() {
        return this.mReadOnlyList;
    }

    public void submitList(List<T> list) {
        submitList(list, null);
    }

    public AsyncListDiffer(ListUpdateCallback listUpdateCallback, AsyncDifferConfig<T> asyncDifferConfig) {
        this.LIZLLL = new CopyOnWriteArrayList();
        this.mReadOnlyList = Collections.emptyList();
        this.LIZ = listUpdateCallback;
        this.LIZIZ = asyncDifferConfig;
        Executor executor = asyncDifferConfig.LIZ;
        if (executor != null) {
            this.LIZJ = executor;
        } else {
            this.LIZJ = LJI;
        }
    }

    public final void LIZIZ(List<T> list, Runnable runnable) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C09JX) it.next()).LIZ(list, this.mReadOnlyList);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public AsyncListDiffer(RecyclerView.Adapter adapter, DiffUtil.ItemCallback<T> itemCallback) {
        this(new AdapterListUpdateCallback(adapter), new AsyncDifferConfig.Builder(itemCallback).build());
    }

    public void submitList(List<T> list, Runnable runnable) {
        int i = this.LJFF + 1;
        this.LJFF = i;
        List<T> list2 = this.LJ;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.mReadOnlyList;
        if (list == null) {
            int size = list2.size();
            this.LJ = null;
            this.mReadOnlyList = Collections.emptyList();
            this.LIZ.onRemoved(0, size);
            LIZIZ(list3, runnable);
            return;
        }
        if (list2 == null) {
            this.LJ = list;
            this.mReadOnlyList = Collections.unmodifiableList(list);
            this.LIZ.onInserted(0, list.size());
            LIZIZ(list3, runnable);
            return;
        }
        this.LIZIZ.getBackgroundThreadExecutor().execute(new RunnableC851680XMl(this, list2, list, i, runnable));
    }

    public final void LIZ(List<T> list, DiffUtil.DiffResult diffResult, Runnable runnable) {
        List<T> list2 = this.mReadOnlyList;
        this.LJ = list;
        this.mReadOnlyList = Collections.unmodifiableList(list);
        diffResult.dispatchUpdatesTo(this.LIZ);
        LIZIZ(list2, runnable);
    }
}
